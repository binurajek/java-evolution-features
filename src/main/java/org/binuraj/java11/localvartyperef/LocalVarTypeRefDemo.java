package org.binuraj.java11.localvartyperef;

import java.util.List;
import java.util.function.Function;

/**
 * Java 11 - Local Variable Type Inference for Lambda Parameters (JEP 323)
 * Allows 'var' in lambda parameter lists, enabling annotations on lambda params.
 * Java 10 introduced 'var' for local variables; Java 11 extends it to lambdas.
 */
public class LocalVarTypeRefDemo {

    @interface NonNull {}
    @interface Logged {}

    public static void main(String[] args) {

        // Java 10: var for local variables
        var list    = List.of("Alice", "Bob", "Charlie");
        var message = "Hello from var";
        System.out.println(message + ": " + list);

        // Java 11: var in lambda parameters
        // Equivalent to: (String s) -> s.toUpperCase()
        Function<String, String> upper = (var s) -> s.toUpperCase();
        System.out.println(upper.apply("java 11"));

        // Key benefit: allows annotations on lambda parameters
        // (annotations cannot be used without explicit type or var)
        Function<String, String> logged = (@Logged var s) -> {
            System.out.println("Processing: " + s);
            return s.trim();
        };
        System.out.println(logged.apply("  hello  "));

        // var in multi-param lambda
        java.util.function.BiFunction<String, Integer, String> repeat =
            (var str, var times) -> str.repeat(times);
        System.out.println(repeat.apply("Java! ", 3));

        // Stream pipeline with var
        list.stream()
            .filter((var s) -> s.length() > 3)
            .map((var s) -> s.toUpperCase())
            .forEach(System.out::println);

        // NOTE: var cannot be mixed with explicit types in same lambda
        // (var a, String b) -> ... is NOT allowed
        // All params must be var or all must be explicit
    }
}
