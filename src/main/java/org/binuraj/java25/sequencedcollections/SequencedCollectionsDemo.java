package org.binuraj.java25.sequencedcollections;

import java.util.*;

/**
 * JEP 431 - Sequenced Collections (Finalized in Java 21, core in Java 25)
 * Introduces SequencedCollection, SequencedSet, and SequencedMap interfaces
 * providing uniform access to first/last elements and reversed views.
 */
public class SequencedCollectionsDemo {

    public static void main(String[] args) {

        // 1. SequencedCollection - List
        SequencedCollection<String> list = new ArrayList<>(List.of("A", "B", "C", "D"));
        System.out.println("First: " + list.getFirst());
        System.out.println("Last:  " + list.getLast());
        list.addFirst("Z");
        list.addLast("X");
        System.out.println("After addFirst/addLast: " + list);
        System.out.println("Reversed: " + list.reversed());

        // 2. SequencedSet - LinkedHashSet
        SequencedSet<Integer> set = new LinkedHashSet<>(List.of(10, 20, 30, 40));
        System.out.println("\nSet first: " + set.getFirst());
        System.out.println("Set last:  " + set.getLast());
        System.out.println("Set reversed: " + set.reversed());

        // 3. SequencedMap - LinkedHashMap
        SequencedMap<String, Integer> map = new LinkedHashMap<>();
        map.put("one", 1);
        map.put("two", 2);
        map.put("three", 3);
        System.out.println("\nMap firstEntry: " + map.firstEntry());
        System.out.println("Map lastEntry:  " + map.lastEntry());
        map.putFirst("zero", 0);
        map.putLast("four", 4);
        System.out.println("Map after putFirst/putLast: " + map);
        System.out.println("Map reversed: " + map.reversed());

        // 4. removeFirst / removeLast
        SequencedCollection<String> deque = new ArrayDeque<>(List.of("X", "Y", "Z"));
        deque.removeFirst();
        deque.removeLast();
        System.out.println("\nAfter removeFirst/removeLast: " + deque);
    }
}
