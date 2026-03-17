package org.binuraj.java11.collectionfactories;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Java 9 - Collection Factory Methods (List.of, Set.of, Map.of, Map.entry)
 * Introduced in Java 9, core feature used throughout Java 11+.
 * Creates compact, immutable collections.
 */
public class CollectionFactoriesDemo {

    public static void main(String[] args) {

        // 1. List.of - immutable list
        List<String> names = List.of("Alice", "Bob", "Charlie");
        System.out.println("List.of: " + names);
        // names.add("Dave"); // throws UnsupportedOperationException

        // 2. Set.of - immutable set (no duplicates, no guaranteed order)
        Set<Integer> primes = Set.of(2, 3, 5, 7, 11);
        System.out.println("Set.of contains 5: " + primes.contains(5));

        // 3. Map.of - immutable map (up to 10 key-value pairs)
        Map<String, Integer> scores = Map.of(
            "Alice", 95,
            "Bob",   87,
            "Carol", 92
        );
        System.out.println("Map.of: " + scores);

        // 4. Map.ofEntries - for more than 10 entries
        Map<String, String> capitals = Map.ofEntries(
            Map.entry("India",  "New Delhi"),
            Map.entry("USA",    "Washington D.C."),
            Map.entry("France", "Paris"),
            Map.entry("Japan",  "Tokyo")
        );
        System.out.println("Map.ofEntries: " + capitals);

        // 5. Map.copyOf, List.copyOf, Set.copyOf - defensive copies
        List<String> mutable = new ArrayList<>(List.of("x", "y", "z"));
        List<String> immutableCopy = List.copyOf(mutable);
        mutable.add("w");
        System.out.println("Original mutated: " + mutable);
        System.out.println("Immutable copy unchanged: " + immutableCopy);

        // 6. Collectors.toUnmodifiableList/Set/Map (Java 10+)
        List<String> unmodifiable = names.stream()
            .filter(n -> n.length() > 3)
            .collect(Collectors.toUnmodifiableList());
        System.out.println("toUnmodifiableList: " + unmodifiable);
    }
}
