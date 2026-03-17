package org.binuraj.java25.structuredconcurrency;

import java.util.concurrent.StructuredTaskScope;
import java.util.concurrent.StructuredTaskScope.Joiner;
import java.util.concurrent.StructuredTaskScope.Subtask;
import java.util.stream.Stream;

/**
 * JEP 499 - Structured Concurrency (4th Preview in Java 25)
 *
 * API redesigned in Java 25: ShutdownOnFailure / ShutdownOnSuccess are REMOVED.
 * New model: StructuredTaskScope.open(Joiner) with built-in Joiner factory methods:
 *
 *   Joiner.allSuccessfulOrThrow()      - collect all results; throw if any fails  (was ShutdownOnFailure)
 *   Joiner.anySuccessfulResultOrThrow()- return first success; cancel rest         (was ShutdownOnSuccess)
 *   Joiner.awaitAllSuccessfulOrThrow() - wait for all; throw on first failure
 *   Joiner.awaitAll()                  - wait for all regardless of outcome
 */
public class StructuredConcurrencyDemo {

    record UserProfile(String name) {}
    record UserOrders(int count) {}
    record UserDashboard(UserProfile profile, UserOrders orders) {}

    static UserProfile fetchProfile(long userId) throws InterruptedException {
        Thread.sleep(50);
        return new UserProfile("User-" + userId);
    }

    static UserOrders fetchOrders(long userId) throws InterruptedException {
        Thread.sleep(30);
        return new UserOrders(5);
    }

    // 1. allSuccessfulOrThrow - replaces ShutdownOnFailure
    //    Cancels all subtasks if any one fails; collects results as a Stream<Subtask>
    static UserDashboard loadDashboard(long userId) throws Exception {
        try (var scope = StructuredTaskScope.open(Joiner.<Object>allSuccessfulOrThrow())) {

            Subtask<UserProfile> profileTask = scope.fork(() -> fetchProfile(userId));
            Subtask<UserOrders>  ordersTask  = scope.fork(() -> fetchOrders(userId));

            scope.join(); // waits; throws FailedException if any subtask failed

            return new UserDashboard(profileTask.get(), ordersTask.get());
        }
    }

    // 2. anySuccessfulResultOrThrow - replaces ShutdownOnSuccess
    //    Returns the first successful result; cancels remaining subtasks
    static String firstAvailableService() throws Exception {
        try (var scope = StructuredTaskScope.open(Joiner.<String>anySuccessfulResultOrThrow())) {

            scope.fork(() -> { Thread.sleep(100); return "ServiceA response"; });
            scope.fork(() -> { Thread.sleep(20);  return "ServiceB response"; });

            return scope.join(); // returns first successful result directly
        }
    }

    // 3. awaitAll - wait for all subtasks regardless of success/failure
    static void awaitAllDemo() throws Exception {
        try (var scope = StructuredTaskScope.open(Joiner.awaitAll())) {

            Subtask<String> t1 = scope.fork(() -> { Thread.sleep(10); return "Task1 done"; });
            Subtask<String> t2 = scope.fork(() -> { Thread.sleep(20); return "Task2 done"; });

            scope.join();

            // Check each subtask state individually
            System.out.println("t1 state: " + t1.state() + " -> " + t1.get());
            System.out.println("t2 state: " + t2.state() + " -> " + t2.get());
        }
    }

    // 4. allSuccessfulOrThrow collecting stream of results
    static void collectAllResults() throws Exception {
        try (var scope = StructuredTaskScope.open(Joiner.<Integer>allSuccessfulOrThrow())) {

            for (int i = 1; i <= 4; i++) {
                int val = i;
                scope.fork(() -> val * val);
            }

            Stream<Subtask<Integer>> results = scope.join();
            System.out.print("Squares: ");
            results.map(Subtask::get).forEach(v -> System.out.print(v + " "));
            System.out.println();
        }
    }

    public static void main(String[] args) throws Exception {
        // 1. Parallel fetch - cancel all if any fails
        UserDashboard dashboard = loadDashboard(42L);
        System.out.println("Dashboard: " + dashboard.profile().name()
                + ", orders=" + dashboard.orders().count());

        // 2. First-wins - cancel rest once one succeeds
        String fastest = firstAvailableService();
        System.out.println("Fastest service: " + fastest);

        // 3. Await all regardless of outcome
        awaitAllDemo();

        // 4. Collect all results
        collectAllResults();
    }
}
