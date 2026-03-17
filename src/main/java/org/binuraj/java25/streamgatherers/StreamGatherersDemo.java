package org.binuraj.java25.streamgatherers;

import java.util.List;
import java.util.stream.Gatherers;

/**
 * JEP 485 - Stream Gatherers (Finalized in Java 25)
 * Allows custom intermediate stream operations via Gatherer interface.
 * Built-in gatherers: windowFixed, windowSliding, fold, scan, mapConcurrent.
 */
public class StreamGatherersDemo {

    public static void main(String[] args) {

        // 1. windowFixed - non-overlapping fixed-size windows
        List<List<Integer>> fixed = List.of(1, 2, 3, 4, 5, 6, 7)
                .stream()
                .gather(Gatherers.windowFixed(3))
                .toList();
        System.out.println("windowFixed(3): " + fixed);

        // 2. windowSliding - overlapping sliding windows
        List<List<Integer>> sliding = List.of(1, 2, 3, 4, 5)
                .stream()
                .gather(Gatherers.windowSliding(3))
                .toList();
        System.out.println("windowSliding(3): " + sliding);

        // 3. fold - reduce to a single accumulated result emitted at end
        List<String> folded = List.of("a", "b", "c", "d")
                .stream()
                .gather(Gatherers.fold(() -> "", (acc, s) -> acc + s))
                .toList();
        System.out.println("fold (concat): " + folded);

        // 4. scan - running accumulation, emits each intermediate result
        List<Integer> scanned = List.of(1, 2, 3, 4, 5)
                .stream()
                .gather(Gatherers.scan(() -> 0, Integer::sum))
                .toList();
        System.out.println("scan (running sum): " + scanned);

        // 5. mapConcurrent - parallel mapping preserving encounter order
        List<String> concurrent = List.of("alpha", "beta", "gamma", "delta")
                .stream()
                .gather(Gatherers.mapConcurrent(2, s -> s.toUpperCase()))
                .toList();
        System.out.println("mapConcurrent: " + concurrent);
    }
}
