package org.binuraj.java25.patternswitch;

/**
 * JEP 441 - Pattern Matching for switch (Finalized in Java 21, core in Java 25)
 * Extends switch to work with type patterns, guarded patterns, and null handling.
 */
public class PatternSwitchDemo {

    sealed interface Shape permits Circle, Rectangle, Triangle {}
    record Circle(double radius) implements Shape {}
    record Rectangle(double width, double height) implements Shape {}
    record Triangle(double base, double height) implements Shape {}

    public static void main(String[] args) {

        // 1. Type pattern matching in switch
        Object obj = 42L;
        String result = switch (obj) {
            case Integer i -> "Integer: " + i;
            case Long l    -> "Long: " + l;
            case String s  -> "String: " + s;
            case null      -> "null value";
            default        -> "Other: " + obj;
        };
        System.out.println(result);

        // 2. Guarded patterns (when clause)
        Object value = 95;
        String grade = switch (value) {
            case Integer i when i >= 90 -> "A";
            case Integer i when i >= 80 -> "B";
            case Integer i when i >= 70 -> "C";
            case Integer i              -> "F";
            default                     -> "N/A";
        };
        System.out.println("Grade: " + grade);

        // 3. Sealed class exhaustive switch (no default needed)
        Shape shape = new Circle(5.0);
        double area = switch (shape) {
            case Circle(double r)           -> Math.PI * r * r;
            case Rectangle(double w, double h) -> w * h;
            case Triangle(double b, double h)  -> 0.5 * b * h;
        };
        System.out.printf("Area: %.2f%n", area);

        // 4. Null handling in switch
        String s = null;
        switch (s) {
            case null   -> System.out.println("Got null");
            case "hi"   -> System.out.println("Got hi");
            default     -> System.out.println("Got: " + s);
        }
    }
}
