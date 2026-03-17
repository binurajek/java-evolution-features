package org.binuraj.java25.scopedvalues;

import java.util.concurrent.StructuredTaskScope;
import java.util.concurrent.StructuredTaskScope.Joiner;

/**
 * JEP 500 - Scoped Values (4th Preview in Java 25)
 * Immutable, thread-local-like values scoped to a dynamic call tree.
 * Safer and more efficient than ThreadLocal for virtual threads.
 */
public class ScopedValuesDemo {

    static final ScopedValue<String> CURRENT_USER = ScopedValue.newInstance();
    static final ScopedValue<String> REQUEST_ID   = ScopedValue.newInstance();

    static void processRequest() {
        System.out.println("User: "       + CURRENT_USER.get());
        System.out.println("Request ID: " + REQUEST_ID.get());
        auditLog();
    }

    // Deeply nested method reads scoped value without it being passed as a parameter
    static void auditLog() {
        System.out.println("[AUDIT] Action by: " + CURRENT_USER.get() + " req=" + REQUEST_ID.get());
    }

    // 2. Rebinding - inner scope shadows outer scope value
    static void rebindingDemo() {
        ScopedValue.where(CURRENT_USER, "admin").run(() -> {
            System.out.println("Outer user: " + CURRENT_USER.get());
            ScopedValue.where(CURRENT_USER, "guest").run(() ->
                System.out.println("Inner user (shadowed): " + CURRENT_USER.get())
            );
            System.out.println("Back to outer user: " + CURRENT_USER.get());
        });
    }

    // 3. Scoped values inherited by child virtual threads via structured concurrency
    static void concurrentDemo() throws Exception {
        ScopedValue.where(CURRENT_USER, "concurrent-user")
                   .where(REQUEST_ID, "req-999")
                   .call(() -> {
                       try (var scope = StructuredTaskScope.open(Joiner.awaitAll())) {
                           scope.fork(() -> {
                               System.out.println("[Thread1] User: " + CURRENT_USER.get());
                               return null;
                           });
                           scope.fork(() -> {
                               System.out.println("[Thread2] ReqId: " + REQUEST_ID.get());
                               return null;
                           });
                           scope.join();
                       }
                       return null;
                   });
    }

    public static void main(String[] args) throws Exception {
        // 1. Basic binding
        ScopedValue.where(CURRENT_USER, "alice")
                   .where(REQUEST_ID, "req-123")
                   .run(ScopedValuesDemo::processRequest);

        System.out.println("Is bound outside scope: " + CURRENT_USER.isBound());

        // 2. Rebinding
        rebindingDemo();

        // 3. Inherited by virtual threads
        concurrentDemo();
    }
}
