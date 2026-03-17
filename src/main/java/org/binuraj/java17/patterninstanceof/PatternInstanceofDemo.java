package org.binuraj.java17.patterninstanceof;

import java.util.List;

/**
 * Java 16 - Pattern Matching for instanceof (JEP 394, finalized)
 * Eliminates explicit casting after instanceof checks.
 */
public class PatternInstanceofDemo {

    sealed interface Shape permits Circle, Rectangle, Triangle {}
    record Circle(double radius)                  implements Shape {}
    record Rectangle(double width, double height) implements Shape {}
    record Triangle(double base, double height)   implements Shape {}

    public static void main(String[] args) {

        // 1. Old way (pre Java 16)
        Object obj = "Hello, Java!";
        if (obj instanceof String) {
            String s = (String) obj; // explicit cast
            System.out.println("Old way: length = " + s.length());
        }

        // 2. Pattern matching instanceof - binding variable in scope
        if (obj instanceof String s) {
            System.out.println("Pattern matching: length = " + s.length());
        }

        // 3. Binding variable usable in same condition (short-circuit)
        Object value = "  hello  ";
        if (value instanceof String s && !s.isBlank()) {
            System.out.println("Non-blank string: '" + s.strip() + "'");
        }

        // 4. Negation pattern
        if (!(obj instanceof Integer i)) {
            System.out.println("Not an integer, obj = " + obj);
        }

        // 5. Polymorphic describe without casting
        List<Object> items = List.of(42, 3.14, "text", true, List.of(1, 2));
        for (Object item : items) {
            String desc = describe(item);
            System.out.println(desc);
        }

        // 6. With sealed types
        List<Shape> shapes = List.of(new Circle(5), new Rectangle(3, 4), new Triangle(6, 8));
        for (Shape shape : shapes) {
            System.out.printf("Area of %-30s = %.2f%n", shape, computeArea(shape));
        }
    }

    static String describe(Object obj) {
        if (obj instanceof Integer i)    return "Integer: " + i;
        if (obj instanceof Double d)     return "Double: " + d;
        if (obj instanceof String s)     return "String of length " + s.length();
        if (obj instanceof Boolean b)    return "Boolean: " + b;
        if (obj instanceof List<?> list) return "List of size " + list.size();
        return "Unknown: " + obj;
    }

    static double computeArea(Shape shape) {
        if (shape instanceof Circle c)      return Math.PI * c.radius() * c.radius();
        if (shape instanceof Rectangle r)   return r.width() * r.height();
        if (shape instanceof Triangle t)    return 0.5 * t.base() * t.height();
        return 0;
    }
}
