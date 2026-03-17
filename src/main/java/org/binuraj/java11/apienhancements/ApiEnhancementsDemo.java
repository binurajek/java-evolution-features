package org.binuraj.java11.apienhancements;

import java.io.IOException;
import java.nio.file.*;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/**
 * Java 11 - API Enhancements
 * Files.readString/writeString, Predicate.not, Optional.isEmpty,
 * Collection.toArray(IntFunction), Pattern.asMatchPredicate
 */
public class ApiEnhancementsDemo {

    public static void main(String[] args) throws IOException {

        // 1. Files.writeString / readString (Java 11)
        Path tempFile = Files.createTempFile("java11-", ".txt");
        Files.writeString(tempFile, "Hello from Java 11!\nLine 2\nLine 3");
        String content = Files.readString(tempFile);
        System.out.println("File content:\n" + content);
        Files.deleteIfExists(tempFile);

        // 2. Predicate.not() - negate a method reference predicate
        List<String> lines = List.of("hello", "  ", "", "world", "\t", "java");
        List<String> nonBlank = lines.stream()
            .filter(Predicate.not(String::isBlank))
            .collect(Collectors.toList());
        System.out.println("Non-blank: " + nonBlank);

        // 3. Optional.isEmpty() - complement of isPresent()
        Optional<String> empty   = Optional.empty();
        Optional<String> present = Optional.of("value");
        System.out.println("empty.isEmpty():   " + empty.isEmpty());
        System.out.println("present.isEmpty(): " + present.isEmpty());

        // 4. Collection.toArray(IntFunction) - type-safe array conversion
        List<String> names = List.of("Alice", "Bob", "Charlie");
        String[] arr = names.toArray(String[]::new);
        System.out.println("Array: " + java.util.Arrays.toString(arr));

        // 5. Pattern.asMatchPredicate() - matches entire string (Java 11)
        var pattern = java.util.regex.Pattern.compile("\\d+");
        Predicate<String> isNumber = pattern.asMatchPredicate();
        System.out.println("\"123\" is number: " + isNumber.test("123"));
        System.out.println("\"12a\" is number: " + isNumber.test("12a"));

        // 6. TimeUnit.convert(Duration) - Java 11
        long seconds = java.util.concurrent.TimeUnit.SECONDS
            .convert(java.time.Duration.ofMinutes(5));
        System.out.println("5 minutes in seconds: " + seconds);
    }
}
