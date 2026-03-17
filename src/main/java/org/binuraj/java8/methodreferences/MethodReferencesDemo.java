package org.binuraj.java8.methodreferences;

import java.util.*;
import java.util.function.*;
import java.util.stream.Collectors;

/**
 * Java 8 - Method References
 * Shorthand for lambdas that simply call an existing method.
 * Four kinds: static, instance (bound), instance (unbound), constructor.
 */
public class MethodReferencesDemo {

    static String shout(String s) { return s.toUpperCase(); }

    record Person(String name, int age) {
        static Person create(String name) { return new Person(name, 0); }
    }

    public static void main(String[] args) {
        List<String> names = List.of("alice", "bob", "charlie");

        // 1. Static method reference  Class::staticMethod
        List<String> shouted = names.stream().map(MethodReferencesDemo::shout).toList();
        System.out.println("Static ref: " + shouted);

        // 2. Unbound instance method reference  Class::instanceMethod
        List<String> upper = names.stream().map(String::toUpperCase).toList();
        System.out.println("Unbound ref: " + upper);

        // 3. Bound instance method reference  instance::instanceMethod
        String prefix = "Hello, ";
        Function<String, String> greet = prefix::concat;
        System.out.println("Bound ref: " + greet.apply("World"));

        // 4. Constructor reference  Class::new
        List<Person> people = names.stream().map(Person::create).toList();
        System.out.println("Constructor ref: " + people);

        // 5. Comparator with method reference
        List<String> sorted = new ArrayList<>(names);
        sorted.sort(String::compareTo);
        System.out.println("Sorted: " + sorted);

        // 6. forEach with method reference
        System.out.print("forEach: ");
        names.forEach(System.out::println);
    }
}
