package org.binuraj.java21.virtualthreads;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Java 21 - Virtual Threads (JEP 444, Finalized)
 * Lightweight JVM-managed threads. Ideal for high-throughput I/O-bound workloads.
 * Platform threads are OS threads (expensive). Virtual threads are cheap - millions possible.
 */
public class VirtualThreadsDemo {

    public static void main(String[] args) throws InterruptedException {

        // 1. Create and start a virtual thread
        Thread vt = Thread.ofVirtual().name("vt-1").start(() ->
            System.out.println("Hello from: " + Thread.currentThread())
        );
        vt.join();

        // 2. Thread.ofVirtual().unstarted() - create without starting
        Thread unstarted = Thread.ofVirtual().name("vt-unstarted").unstarted(() ->
            System.out.println("Started later: " + Thread.currentThread().isVirtual())
        );
        unstarted.start();
        unstarted.join();

        // 3. Virtual thread executor - one virtual thread per task
        AtomicInteger counter = new AtomicInteger();
        try (ExecutorService exec = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < 10; i++) {
                exec.submit(() -> {
                    simulateIO();
                    counter.incrementAndGet();
                });
            }
        } // auto-shutdown
        System.out.println("Completed tasks: " + counter.get());

        // 4. Platform thread vs Virtual thread comparison
        System.out.println("\n--- Thread comparison ---");
        Thread platform = Thread.ofPlatform().name("platform-1").unstarted(() -> {});
        Thread virtual  = Thread.ofVirtual().name("virtual-1").unstarted(() -> {});
        System.out.println("Platform isVirtual: " + platform.isVirtual());
        System.out.println("Virtual  isVirtual: " + virtual.isVirtual());

        // 5. Spawn 100,000 virtual threads (impossible with platform threads)
        int count = 100_000;
        Thread[] threads = new Thread[count];
        AtomicInteger done = new AtomicInteger();
        for (int i = 0; i < count; i++) {
            threads[i] = Thread.ofVirtual().start(() -> {
                simulateIO();
                done.incrementAndGet();
            });
        }
        for (Thread t : threads) t.join();
        System.out.println("Completed " + done.get() + " virtual threads");
    }

    static void simulateIO() {
        try { Thread.sleep(1); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}
