package org.binuraj.java21.recordpatterns;

import java.util.List;

/**
 * Java 21 - Record Patterns (JEP 440, Finalized)
 * Deconstruct record values directly in instanceof and switch patterns.
 */
public class RecordPatternsDemo {

    sealed interface Shape permits Circle, Rectangle, Triangle {}
    record Circle(double radius)                  implements Shape {}
    record Rectangle(double width, double height) implements Shape {}
    record Triangle(double base, double height)   implements Shape {}

    record Point(double x, double y) {}
    record Line(Point start, Point end) {}
    record ColoredShape(Shape shape, String color) {}

    public static void main(String[] args) {

        // 1. Basic record pattern in instanceof
        Object obj = new Circle(5.0);
        if (obj instanceof Circle(double r)) {
            System.out.printf("Circle with radius %.1f, area=%.2f%n", r, Math.PI * r * r);
        }

        // 2. Nested record patterns
        Object line = new Line(new Point(0, 0), new Point(3, 4));
        if (line instanceof Line(Point(double x1, double y1), Point(double x2, double y2))) {
            double dist = Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
            System.out.printf("Line length: %.2f%n", dist);
        }

        // 3. Record pattern in switch - exhaustive over sealed type
        List<Shape> shapes = List.of(new Circle(3), new Rectangle(4, 5), new Triangle(6, 8));
        for (Shape s : shapes) {
            double area = switch (s) {
                case Circle(double r)           -> Math.PI * r * r;
                case Rectangle(double w, double h) -> w * h;
                case Triangle(double b, double h)  -> 0.5 * b * h;
            };
            System.out.printf("%-30s area=%.2f%n", s, area);
        }

        // 4. Nested record pattern in switch
        Object cs = new ColoredShape(new Rectangle(3, 4), "RED");
        switch (cs) {
            case ColoredShape(Rectangle(double w, double h), String color) ->
                System.out.println(color + " rectangle: " + w + "x" + h);
            case ColoredShape(Circle(double r), String color) ->
                System.out.println(color + " circle: r=" + r);
            default -> System.out.println("Other: " + cs);
        }

        // 5. Record pattern with guard
        Object p = new Point(10, 20);
        if (p instanceof Point(double x, double y) && x > 5 && y > 5) {
            System.out.println("Point in positive quadrant: (" + x + ", " + y + ")");
        }
    }
}
