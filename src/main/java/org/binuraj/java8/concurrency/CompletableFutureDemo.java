package org.binuraj.java8.concurrency;

import java.util.concurrent.*;

/**
 * Java 8 - CompletableFuture
 * Asynchronous, non-blocking computation with chaining and composition.
 */
public class CompletableFutureDemo {

    static String fetchUser(int id) {
        sleep(50); return "User-" + id;
    }

    static String fetchEmail(String user) {
        sleep(30); return user.toLowerCase() + "@example.com";
    }

    static void sleep(long ms) {
        try { Thread.sleep(ms); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }

    public static void main(String[] args) throws Exception {

        // 1. supplyAsync - run in ForkJoinPool
        CompletableFuture<String> cf = CompletableFuture.supplyAsync(() -> fetchUser(1));
        System.out.println("User: " + cf.get());

        // 2. thenApply - transform result (sync)
        String email = CompletableFuture.supplyAsync(() -> fetchUser(2))
            .thenApply(MethodReferencesDemo::toEmail)
            .get();
        System.out.println("Email: " + email);

        // 3. thenCompose - chain dependent futures (flatMap)
        String result = CompletableFuture.supplyAsync(() -> fetchUser(3))
            .thenCompose(user -> CompletableFuture.supplyAsync(() -> fetchEmail(user)))
            .get();
        System.out.println("Composed: " + result);

        // 4. thenCombine - combine two independent futures
        CompletableFuture<String> userFuture  = CompletableFuture.supplyAsync(() -> fetchUser(4));
        CompletableFuture<Integer> scoreFuture = CompletableFuture.supplyAsync(() -> 95);
        String combined = userFuture.thenCombine(scoreFuture, (u, s) -> u + " scored " + s).get();
        System.out.println("Combined: " + combined);

        // 5. allOf - wait for all
        CompletableFuture<Void> all = CompletableFuture.allOf(
            CompletableFuture.runAsync(() -> System.out.println("Task1")),
            CompletableFuture.runAsync(() -> System.out.println("Task2")),
            CompletableFuture.runAsync(() -> System.out.println("Task3"))
        );
        all.get();

        // 6. anyOf - first to complete
        CompletableFuture<Object> any = CompletableFuture.anyOf(
            CompletableFuture.supplyAsync(() -> { sleep(100); return "slow"; }),
            CompletableFuture.supplyAsync(() -> { sleep(10);  return "fast"; })
        );
        System.out.println("anyOf winner: " + any.get());

        // 7. exceptionally - handle errors
        String safe = CompletableFuture.<String>supplyAsync(() -> { throw new RuntimeException("oops"); })
            .exceptionally(ex -> "fallback: " + ex.getMessage())
            .get();
        System.out.println("exceptionally: " + safe);

        // 8. thenAccept - consume result without returning
        CompletableFuture.supplyAsync(() -> fetchUser(5))
            .thenAccept(u -> System.out.println("Consumed: " + u))
            .get();
    }

    // helper used in thenApply example
    static class MethodReferencesDemo {
        static String toEmail(String user) { return user.toLowerCase() + "@example.com"; }
    }
}
