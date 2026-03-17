package org.binuraj.java8.stringjoiner;

import java.util.List;
import java.util.StringJoiner;
import java.util.stream.Collectors;

/**
 * Java 8 - StringJoiner
 * Constructs a sequence of characters separated by a delimiter,
 * optionally with a prefix and suffix.
 */
public class StringJoinerDemo {

    public static void main(String[] args) {

        // 1. Basic delimiter
        StringJoiner sj = new StringJoiner(", ");
        sj.add("Alice").add("Bob").add("Charlie");
        System.out.println("Basic: " + sj);

        // 2. With prefix and suffix
        StringJoiner sjBracket = new StringJoiner(", ", "[", "]");
        sjBracket.add("one").add("two").add("three");
        System.out.println("With brackets: " + sjBracket);

        // 3. Empty value when nothing added
        StringJoiner empty = new StringJoiner(", ", "{", "}");
        empty.setEmptyValue("EMPTY");
        System.out.println("Empty: " + empty);

        // 4. merge two StringJoiners
        StringJoiner first  = new StringJoiner(", ");
        StringJoiner second = new StringJoiner(", ");
        first.add("A").add("B");
        second.add("C").add("D");
        first.merge(second);
        System.out.println("Merged: " + first);

        // 5. String.join shorthand (uses StringJoiner internally)
        String joined = String.join(" | ", "Java", "8", "Features");
        System.out.println("String.join: " + joined);

        // 6. Collectors.joining in streams
        List<String> names = List.of("Alice", "Bob", "Charlie");
        String csv = names.stream().collect(Collectors.joining(", ", "(", ")"));
        System.out.println("Collectors.joining: " + csv);
    }
}
