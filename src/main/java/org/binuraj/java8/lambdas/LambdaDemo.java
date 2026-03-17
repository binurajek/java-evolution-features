package org.binuraj.java8.lambdas;

import java.util.*;
import java.util.function.*;

/**
 * Java 8 - Lambda Expressions
 * Enables treating functionality as method arguments / code as data.
 */
public class LambdaDemo {

    @FunctionalInterface
    interface Greeting { String greet(String name); }

    public static void main(String[] args) {

        // 1. Basic lambda
        Greeting hello = name -> "Hello, " + name + "!";
        System.out.println(hello.greet("Java 8"));

        // 2. Lambda with block body
        Comparator<String> byLength = (a, b) -> {
            int cmp = Integer.compare(a.length(), b.length());
            return cmp != 0 ? cmp : a.compareTo(b);
        };
        List<String> words = new ArrayList<>(List.of("banana", "apple", "kiwi", "cherry"));
        words.sort(byLength);
        System.out.println("Sorted by length: " + words);

        // 3. Runnable as lambda
        Runnable r = () -> System.out.println("Running in lambda");
        r.run();

        // 4. Predicate composition
        Predicate<Integer> isEven    = n -> n % 2 == 0;
        Predicate<Integer> isPositive = n -> n > 0;
        Predicate<Integer> isEvenAndPositive = isEven.and(isPositive);
        System.out.println("4 is even & positive: " + isEvenAndPositive.test(4));
        System.out.println("-2 is even & positive: " + isEvenAndPositive.test(-2));

        // 5. Function composition
        Function<Integer, Integer> doubleIt = x -> x * 2;
        Function<Integer, Integer> addTen   = x -> x + 10;
        Function<Integer, Integer> doubleThenAdd = doubleIt.andThen(addTen);
        System.out.println("doubleThenAdd(5) = " + doubleThenAdd.apply(5)); // 20

        // 6. BiFunction
        BiFunction<String, Integer, String> repeat = (s, n) -> s.repeat(n);
        System.out.println(repeat.apply("Java! ", 3));
    }
}
