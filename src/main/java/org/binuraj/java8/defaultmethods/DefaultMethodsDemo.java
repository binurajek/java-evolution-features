package org.binuraj.java8.defaultmethods;

import java.util.List;

/**
 * Java 8 - Default and Static Interface Methods
 * Interfaces can now have concrete method implementations.
 * Enables backward-compatible API evolution.
 */
public class DefaultMethodsDemo {

    interface Vehicle {
        String getName();

        // Default method - concrete implementation in interface
        default String describe() {
            return "Vehicle: " + getName();
        }

        default void printInfo() {
            System.out.println(describe());
        }

        // Static method in interface
        static Vehicle of(String name) {
            return () -> name;
        }
    }

    interface Electric {
        default String powerSource() { return "Electric"; }
    }

    interface Hybrid extends Vehicle, Electric {
        // Override default from both parents
        @Override
        default String describe() {
            return Vehicle.super.describe() + " [" + powerSource() + "]";
        }
    }

    static class Car implements Vehicle {
        private final String name;
        Car(String name) { this.name = name; }

        @Override public String getName() { return name; }

        // Override default method
        @Override
        public String describe() { return "Car: " + name; }
    }

    static class ElectricCar implements Hybrid {
        private final String name;
        ElectricCar(String name) { this.name = name; }
        @Override public String getName() { return name; }
    }

    public static void main(String[] args) {
        // 1. Default method used as-is
        Vehicle bike = Vehicle.of("Bicycle");
        bike.printInfo();

        // 2. Default method overridden
        Car car = new Car("Tesla");
        car.printInfo();

        // 3. Multiple interface default methods
        ElectricCar ev = new ElectricCar("Rivian");
        ev.printInfo();

        // 4. Iterable.forEach (default method added in Java 8)
        List<String> items = List.of("a", "b", "c");
        items.forEach(System.out::println);

        // 5. Comparator default methods (Java 8 additions)
        List<String> names = List.of("Charlie", "Alice", "Bob");
        names.stream()
             .sorted(java.util.Comparator.<String>naturalOrder()
                 .thenComparing(String::length))
             .forEach(System.out::println);
    }
}
