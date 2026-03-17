package org.binuraj.java8.functionalinterfaces;

import java.util.function.*;

/**
 * Java 8 - Functional Interfaces (java.util.function package)
 * Core built-in functional interfaces for lambda expressions.
 */
public class FunctionalInterfacesDemo {

    public static void main(String[] args) {

        // 1. Predicate<T> - boolean test(T t)
        Predicate<String> isLong = s -> s.length() > 5;
        System.out.println("isLong(\"Hello\"): "     + isLong.test("Hello"));
        System.out.println("isLong(\"Hello World\"): " + isLong.test("Hello World"));
        System.out.println("negate: " + isLong.negate().test("Hi"));

        // 2. Function<T,R> - R apply(T t)
        Function<String, Integer> strLen = String::length;
        Function<Integer, String> intToStr = i -> "Number: " + i;
        Function<String, String> composed = strLen.andThen(intToStr);
        System.out.println(composed.apply("Java"));

        // 3. Consumer<T> - void accept(T t)
        Consumer<String> printer  = System.out::println;
        Consumer<String> shouter  = s -> System.out.println(s.toUpperCase());
        Consumer<String> both     = printer.andThen(shouter);
        both.accept("hello");

        // 4. Supplier<T> - T get()
        Supplier<Double> random = Math::random;
        System.out.println("Random: " + random.get());

        // 5. BiFunction<T,U,R>
        BiFunction<Integer, Integer, Integer> add = Integer::sum;
        System.out.println("3 + 4 = " + add.apply(3, 4));

        // 6. BiPredicate<T,U>
        BiPredicate<String, Integer> longerThan = (s, n) -> s.length() > n;
        System.out.println("longerThan(\"Java\", 3): " + longerThan.test("Java", 3));

        // 7. UnaryOperator<T> - extends Function<T,T>
        UnaryOperator<String> trim = String::trim;
        UnaryOperator<String> upper = String::toUpperCase;
        UnaryOperator<String> trimAndUpper = trim.andThen(upper)::apply;
        System.out.println(trimAndUpper.apply("  java  "));

        // 8. BinaryOperator<T> - extends BiFunction<T,T,T>
        BinaryOperator<Integer> max = Integer::max;
        System.out.println("max(10, 20): " + max.apply(10, 20));

        // 9. Primitive specializations (avoid boxing)
        IntPredicate isEven   = n -> n % 2 == 0;
        IntFunction<String>  intStr = i -> "val=" + i;
        IntUnaryOperator square = n -> n * n;
        System.out.println("isEven(4): " + isEven.test(4));
        System.out.println("square(7): " + square.applyAsInt(7));
        System.out.println(intStr.apply(42));

        // 10. Custom @FunctionalInterface
        @FunctionalInterface
        interface TriFunction<A, B, C, R> { R apply(A a, B b, C c); }
        TriFunction<Integer, Integer, Integer, Integer> sumThree = (a, b, c) -> a + b + c;
        System.out.println("sumThree(1,2,3): " + sumThree.apply(1, 2, 3));
    }
}
