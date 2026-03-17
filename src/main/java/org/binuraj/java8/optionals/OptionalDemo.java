package org.binuraj.java8.optionals;

import java.util.Optional;

/**
 * Java 8 - Optional<T>
 * A container that may or may not hold a non-null value.
 * Avoids NullPointerException and makes null-handling explicit.
 */
public class OptionalDemo {

    record User(String name, String email) {}

    static Optional<User> findUser(String name) {
        if ("alice".equalsIgnoreCase(name)) return Optional.of(new User("Alice", "alice@example.com"));
        return Optional.empty();
    }

    static Optional<String> getEmail(User user) {
        return Optional.ofNullable(user.email());
    }

    public static void main(String[] args) {

        // 1. isPresent / get
        Optional<User> user = findUser("alice");
        if (user.isPresent()) System.out.println("Found: " + user.get().name());

        // 2. ifPresent
        findUser("alice").ifPresent(u -> System.out.println("Email: " + u.email()));

        // 3. orElse / orElseGet
        User found    = findUser("bob").orElse(new User("Guest", null));
        User computed = findUser("bob").orElseGet(() -> new User("Default", "default@example.com"));
        System.out.println("orElse: "    + found.name());
        System.out.println("orElseGet: " + computed.name());

        // 4. orElseThrow
        try {
            findUser("unknown").orElseThrow(() -> new RuntimeException("User not found"));
        } catch (RuntimeException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        // 5. map + flatMap chaining
        String email = findUser("alice")
            .map(User::email)
            .map(String::toUpperCase)
            .orElse("NO EMAIL");
        System.out.println("Mapped email: " + email);

        // flatMap - when mapper returns Optional
        String flatEmail = findUser("alice")
            .flatMap(OptionalDemo::getEmail)
            .orElse("NO EMAIL");
        System.out.println("FlatMapped email: " + flatEmail);

        // 6. filter
        Optional<User> adminUser = findUser("alice")
            .filter(u -> u.name().startsWith("A"));
        System.out.println("Filter match: " + adminUser.isPresent());

        // 7. Optional.ofNullable
        String nullableValue = null;
        String result = Optional.ofNullable(nullableValue).orElse("default");
        System.out.println("ofNullable: " + result);

        // 8. isEmpty (Java 11+, works in JDK 25)
        System.out.println("isEmpty: " + findUser("nobody").isEmpty());
    }
}
