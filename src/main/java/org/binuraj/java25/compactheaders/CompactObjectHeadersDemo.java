package org.binuraj.java25.compactheaders;

import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.util.ArrayList;
import java.util.List;

/**
 * JEP 450 - Compact Object Headers (Experimental in Java 25)
 *
 * Reduces object header size from 96-128 bits down to 64 bits on 64-bit JVMs.
 * This is a JVM-level optimization — no API changes required in application code.
 *
 * Enable with JVM flag: -XX:+UnlockExperimentalVMOptions -XX:+UseCompactObjectHeaders
 *
 * Benefits:
 *  - Reduces heap usage by 10-20% for object-heavy workloads
 *  - Improves CPU cache utilization
 *  - Better throughput for GC-intensive applications
 *
 * Standard object header layout (without compact headers):
 *   - Mark word:  64 bits (hash code, GC info, lock state)
 *   - Klass word: 32 bits (compressed) or 64 bits (uncompressed) -> class pointer
 *   Total: 96 or 128 bits per object
 *
 * Compact object header layout (with JEP 450):
 *   - Single word: 64 bits (mark + klass combined)
 *   Total: 64 bits per object
 */
public class CompactObjectHeadersDemo {

    record Point(int x, int y) {}
    record Person(String name, int age) {}

    public static void main(String[] args) {
        MemoryMXBean memBean = ManagementFactory.getMemoryMXBean();

        // Force GC to get a clean baseline
        System.gc();
        long before = memBean.getHeapMemoryUsage().getUsed();

        // Allocate many small objects to observe header overhead
        int count = 1_000_000;
        List<Point> points = new ArrayList<>(count);
        for (int i = 0; i < count; i++) {
            points.add(new Point(i, i * 2));
        }

        long after = memBean.getHeapMemoryUsage().getUsed();
        long usedMB = (after - before) / (1024 * 1024);

        System.out.println("Allocated " + count + " Point records");
        System.out.println("Approximate heap used: ~" + usedMB + " MB");
        System.out.println();
        System.out.println("To enable compact headers, run with:");
        System.out.println("  -XX:+UnlockExperimentalVMOptions -XX:+UseCompactObjectHeaders");
        System.out.println();
        System.out.println("Expected savings with compact headers:");
        System.out.println("  Normal header:  12-16 bytes per object");
        System.out.println("  Compact header:  8 bytes per object");
        System.out.println("  Saving:          4-8 bytes per object = ~4-8 MB for 1M objects");

        // Check if compact headers are enabled via system property
        String compactHeaders = System.getProperty("jdk.useCompactObjectHeaders", "not set");
        System.out.println("\njdk.useCompactObjectHeaders = " + compactHeaders);

        // Keep reference alive
        System.out.println("Sample: " + points.get(0));
    }
}
