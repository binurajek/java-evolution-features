package org.binuraj.java25.virtualthreads;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * JEP 444 - Virtual Threads (Finalized in Java 21, core platform feature in Java 25)
 * Virtual threads are lightweight threads managed by the JVM, not the OS.
 * They enable high-throughput concurrent applications without complex async code.
 */
public class VirtualThreadsDemo {

    public static void main(String[] args) throws InterruptedException {

        // 1. Create a virtual thread directly
        Thread vThread = Thread.ofVirtual().name("my-virtual-thread").start(() ->
                System.out.println("Running in: " + Thread.currentThread())
        );
        vThread.join();

        // 2. Virtual thread executor - ideal for I/O-bound tasks
        try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 1; i <= 5; i++) {
                int taskId = i;
                executor.submit(() -> {
                    System.out.println("Task " + taskId + " on " + Thread.currentThread());
                    simulateIO();
                });
            }
        } // auto-shutdown and await termination

        // 3. Check if current thread is virtual
        Thread.ofVirtual().start(() -> {
            System.out.println("Is virtual: " + Thread.currentThread().isVirtual());
        }).join();
    }

    static void simulateIO() {
        try { Thread.sleep(10); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}
