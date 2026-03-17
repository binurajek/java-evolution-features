package org.binuraj.java21.patternswitch;

import java.util.List;

/**
 * Java 21 - Pattern Matching for switch (JEP 441, Finalized)
 * Type patterns, guarded patterns, null handling, and exhaustive sealed switches.
 */
public class PatternSwitchDemo {

    sealed interface Notification permits Email, SMS, Push {}
    record Email(String to, String subject) implements Notification {}
    record SMS(String phone, String text)   implements Notification {}
    record Push(String deviceId, String msg) implements Notification {}

    public static void main(String[] args) {

        // 1. Type pattern switch
        List<Object> values = List.of(42, 3.14, "hello", true, List.of(1, 2, 3));
        for (Object v : values) {
            String desc = switch (v) {
                case Integer i  -> "int: " + i;
                case Double d   -> "double: " + d;
                case String s   -> "string[" + s.length() + "]: " + s;
                case Boolean b  -> "bool: " + b;
                case List<?> l  -> "list of " + l.size();
                default         -> "other: " + v;
            };
            System.out.println(desc);
        }

        // 2. Guarded patterns (when clause)
        List<Integer> numbers = List.of(-5, 0, 3, 15, 100);
        for (int n : numbers) {
            String category = switch (n) {
                case int i when i < 0   -> "negative";
                case int i when i == 0  -> "zero";
                case int i when i < 10  -> "small positive";
                case int i when i < 100 -> "medium positive";
                default                 -> "large positive";
            };
            System.out.println(n + " -> " + category);
        }

        // 3. Null handling in switch
        String s = null;
        String result = switch (s) {
            case null    -> "null value";
            case "hello" -> "greeting";
            default      -> "other: " + s;
        };
        System.out.println("Null switch: " + result);

        // 4. Exhaustive switch over sealed type (no default needed)
        List<Notification> notifications = List.of(
            new Email("alice@example.com", "Hello"),
            new SMS("+1234567890", "Hi there"),
            new Push("device-abc", "New message")
        );
        for (Notification n : notifications) {
            String action = switch (n) {
                case Email(String to, String subject) -> "Send email to " + to + ": " + subject;
                case SMS(String phone, String text)   -> "Send SMS to " + phone + ": " + text;
                case Push(String id, String msg)      -> "Push to " + id + ": " + msg;
            };
            System.out.println(action);
        }

        // 5. Dominance - more specific patterns first
        Object obj = "Hello World";
        switch (obj) {
            case String s2 when s2.length() > 5 -> System.out.println("Long string: " + s2);
            case String s2                       -> System.out.println("Short string: " + s2);
            default                              -> System.out.println("Not a string");
        }
    }
}
