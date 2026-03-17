package org.binuraj.java25.recordpatterns;

/**
 * JEP 440 - Record Patterns (Finalized in Java 21, enhanced in Java 25)
 * Allows deconstruction of record values in pattern matching contexts.
 */
public class RecordPatternsDemo {

    record Point(int x, int y) {}
    record Line(Point start, Point end) {}
    record ColoredPoint(Point point, String color) {}

    public static void main(String[] args) {

        // 1. Basic record pattern deconstruction
        Object obj = new Point(3, 4);
        if (obj instanceof Point(int x, int y)) {
            System.out.println("Point at x=" + x + ", y=" + y);
        }

        // 2. Nested record patterns
        Object line = new Line(new Point(0, 0), new Point(5, 5));
        if (line instanceof Line(Point(int x1, int y1), Point(int x2, int y2))) {
            System.out.println("Line from (" + x1 + "," + y1 + ") to (" + x2 + "," + y2 + ")");
        }

        // 3. Record pattern in switch
        Object shape = new ColoredPoint(new Point(1, 2), "RED");
        String description = switch (shape) {
            case ColoredPoint(Point(int x, int y), String color) -> color + " point at (" + x + "," + y + ")";
            case Point(int x, int y) -> "Plain point at (" + x + "," + y + ")";
            default -> "Unknown shape";
        };
        System.out.println(description);

        // 4. Record pattern with guard
        Object p = new Point(10, 20);
        if (p instanceof Point(int x, int y) && x > 5) {
            System.out.println("Point with x > 5: x=" + x);
        }
    }
}
