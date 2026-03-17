package org.binuraj.java25.flexibleconstructors;

/**
 * JEP 492 - Flexible Constructor Bodies (3rd Preview in Java 25)
 * Allows statements to appear before the explicit constructor invocation (super()/this()).
 * Enables validation, computation, and field initialization before calling super().
 */
public class FlexibleConstructorsDemo {

    // Base class
    static class Shape {
        final String color;
        Shape(String color) {
            this.color = color;
        }
    }

    // 1. Validate argument BEFORE calling super()
    static class Circle extends Shape {
        final double radius;

        Circle(double radius, String color) {
            // Statements before super() are now allowed (Java 25 preview)
            if (radius <= 0) throw new IllegalArgumentException("Radius must be positive, got: " + radius);
            super(color);
            this.radius = radius;
        }
    }

    // 2. Compute a value before passing to super()
    static class Rectangle extends Shape {
        final int width, height;

        Rectangle(int width, int height, String color) {
            // Local variable computed before super()
            int w = Math.abs(width);
            int h = Math.abs(height);
            super(color);
            this.width  = w;
            this.height = h;
        }

        int area() { return width * height; }
    }

    // 3. this() delegation with pre-super statements
    static class NamedCircle extends Circle {
        final String name;

        NamedCircle(String name, double radius) {
            // Validate name before delegating
            if (name == null || name.isBlank()) throw new IllegalArgumentException("Name required");
            super(radius, "blue");
            this.name = name;
        }
    }

    public static void main(String[] args) {
        Circle c = new Circle(5.0, "red");
        System.out.println("Circle: radius=" + c.radius + ", color=" + c.color);

        Rectangle r = new Rectangle(-4, 3, "green");
        System.out.println("Rectangle: " + r.width + "x" + r.height + ", area=" + r.area());

        NamedCircle nc = new NamedCircle("Sun", 10.0);
        System.out.println("NamedCircle: " + nc.name + ", radius=" + nc.radius);

        // Validation fires before super()
        try {
            new Circle(-1, "blue");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }
}
