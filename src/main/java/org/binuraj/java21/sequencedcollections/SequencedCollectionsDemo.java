package org.binuraj.java21.sequencedcollections;

import java.util.*;

/**
 * Java 21 - Sequenced Collections (JEP 431, Finalized)
 * New interfaces: SequencedCollection, SequencedSet, SequencedMap
 * Uniform first/last element access and reversed views across collection types.
 */
public class SequencedCollectionsDemo {

    public static void main(String[] args) {

        // 1. SequencedCollection - List
        SequencedCollection<String> list = new ArrayList<>(List.of("B", "C", "D"));
        list.addFirst("A");
        list.addLast("E");
        System.out.println("List:     " + list);
        System.out.println("First:    " + list.getFirst());
        System.out.println("Last:     " + list.getLast());
        System.out.println("Reversed: " + list.reversed());
        list.removeFirst();
        list.removeLast();
        System.out.println("After remove first/last: " + list);

        // 2. SequencedSet - LinkedHashSet preserves insertion order
        SequencedSet<Integer> set = new LinkedHashSet<>(List.of(10, 20, 30, 40, 50));
        System.out.println("\nSet:      " + set);
        System.out.println("First:    " + set.getFirst());
        System.out.println("Last:     " + set.getLast());
        System.out.println("Reversed: " + set.reversed());

        // 3. SequencedMap - LinkedHashMap
        SequencedMap<String, Integer> map = new LinkedHashMap<>();
        map.put("b", 2); map.put("c", 3); map.put("d", 4);
        map.putFirst("a", 1);
        map.putLast("e", 5);
        System.out.println("\nMap:           " + map);
        System.out.println("firstEntry:    " + map.firstEntry());
        System.out.println("lastEntry:     " + map.lastEntry());
        System.out.println("Reversed map:  " + map.reversed());
        System.out.println("sequencedKeys: " + map.sequencedKeySet());
        System.out.println("sequencedVals: " + map.sequencedValues());

        // 4. Deque as SequencedCollection
        SequencedCollection<String> deque = new ArrayDeque<>(List.of("X", "Y", "Z"));
        System.out.println("\nDeque first: " + deque.getFirst());
        System.out.println("Deque last:  " + deque.getLast());

        // 5. SortedSet is also a SequencedSet
        SequencedSet<Integer> sorted = new TreeSet<>(Set.of(5, 3, 1, 4, 2));
        System.out.println("\nTreeSet:  " + sorted);
        System.out.println("First:    " + sorted.getFirst());
        System.out.println("Last:     " + sorted.getLast());
    }
}
