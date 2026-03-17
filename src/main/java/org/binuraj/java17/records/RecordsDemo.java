package org.binuraj.java17.records;

import java.util.Objects;

/**
 * Java 16 - Records (JEP 395, finalized)
 * Compact, immutable data carriers. Auto-generates constructor,
 * accessors, equals(), hashCode(), toString().
 */
public class RecordsDemo {

    // 1. Basic record
    record Point(int x, int y) {}

    // 2. Record with custom compact constructor (validation)
    record Range(int min, int max) {
        Range {
            if (min > max) throw new IllegalArgumentException("min > max: " + min + " > " + max);
        }
    }

    // 3. Record with custom methods
    record Circle(double radius) {
        double area()        { return Math.PI * radius * radius; }
        double circumference() { return 2 * Math.PI * radius; }
    }

    // 4. Record implementing an interface
    interface Describable { String describe(); }

    record Person(String name, int age) implements Describable {
        // Custom accessor override
        @Override public String name() { return name.trim(); }

        @Override public String describe() {
            return name() + " (age " + age + ")";
        }
    }

    // 5. Generic record
    record Pair<A, B>(A first, B second) {
        static <A, B> Pair<A, B> of(A a, B b) { return new Pair<>(a, b); }
    }

    // 6. Nested record
    record Address(String street, String city) {}
    record Employee(String name, Address address) {}

    public static void main(String[] args) {

        // Basic usage
        Point p = new Point(3, 4);
        System.out.println("Point: " + p);
        System.out.println("x=" + p.x() + ", y=" + p.y());

        // equals and hashCode auto-generated
        System.out.println("Equal: " + new Point(3, 4).equals(new Point(3, 4)));

        // Compact constructor validation
        try {
            new Range(10, 5);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        Range r = new Range(1, 10);
        System.out.println("Range: " + r);

        // Custom methods
        Circle c = new Circle(5.0);
        System.out.printf("Circle area=%.2f, circumference=%.2f%n", c.area(), c.circumference());

        // Interface implementation
        Person person = new Person("  Alice  ", 30);
        System.out.println(person.describe());

        // Generic record
        Pair<String, Integer> pair = Pair.of("Java", 25);
        System.out.println("Pair: " + pair);

        // Nested records
        Employee emp = new Employee("Bob", new Address("123 Main St", "Springfield"));
        System.out.println("Employee: " + emp);

        // Records are implicitly final - cannot be extended
        System.out.println("Is record: " + Point.class.isRecord());
        System.out.println("Record components: " + Point.class.getRecordComponents().length);
    }
}
