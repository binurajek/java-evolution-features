package org.binuraj.java21.unnamedpatterns;

import java.util.List;

/**
 * Java 21 - Unnamed Patterns and Variables (JEP 443, Preview → Finalized Java 22)
 * Use _ (underscore) for unused pattern variables and catch/loop variables.
 * Improves readability by making intent explicit.
 */
public class UnnamedPatternsDemo {

    sealed interface Shape permits Circle, Rectangle, Triangle {}
    record Circle(double radius)                  implements Shape {}
    record Rectangle(double width, double height) implements Shape {}
    record Triangle(double base, double height)   implements Shape {}

    record Point(double x, double y) {}
    record Wrapper<T>(T value, String label) {}

    public static void main(String[] args) {

        // 1. Unnamed variable in catch - exception not used
        try {
            int result = Integer.parseInt("not-a-number");
        } catch (NumberFormatException _) {
            System.out.println("Parse failed (exception details not needed)");
        }

        // 2. Unnamed variable in enhanced for - index tracking without using element
        List<String> items = List.of("a", "b", "c", "d", "e");
        int count = 0;
        for (String _ : items) count++;
        System.out.println("Count: " + count);

        // 3. Unnamed pattern in instanceof - check type without binding
        Object obj = new Circle(5.0);
        if (obj instanceof Circle _) {
            System.out.println("It's a circle (radius not needed here)");
        }

        // 4. Unnamed pattern in switch - match type, ignore components
        List<Shape> shapes = List.of(new Circle(3), new Rectangle(4, 5), new Triangle(6, 8));
        for (Shape s : shapes) {
            String name = switch (s) {
                case Circle _    -> "Circle";
                case Rectangle _ -> "Rectangle";
                case Triangle _  -> "Triangle";
            };
            System.out.println("Shape type: " + name);
        }

        // 5. Unnamed nested pattern - only care about outer record
        Object w = new Wrapper<>(new Point(1, 2), "origin");
        if (w instanceof Wrapper(Point _, String label)) {
            System.out.println("Wrapper label: " + label);
        }

        // 6. Multiple unnamed variables in same scope
        try {
            String s = null;
            s.length();
        } catch (NullPointerException _) {
            System.out.println("NPE caught");
        } catch (Exception _) {
            System.out.println("Other exception");
        }
    }
}
