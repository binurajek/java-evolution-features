package org.binuraj.java17.sealedclasses;

/**
 * Java 17 - Sealed Classes (JEP 409, finalized)
 * Restricts which classes/interfaces can extend or implement a type.
 * Enables exhaustive pattern matching and better domain modeling.
 */
public class SealedClassesDemo {

    // 1. Sealed interface - only these three can implement it
    sealed interface Shape permits Circle, Rectangle, Triangle {}

    record Circle(double radius)                    implements Shape {}
    record Rectangle(double width, double height)   implements Shape {}
    record Triangle(double base, double height)     implements Shape {}

    // 2. Sealed interface hierarchy (records cannot extend classes, only implement interfaces)
    sealed interface Expr permits Num, Add, Mul {}
    record Num(double value)          implements Expr {}
    record Add(Expr left, Expr right) implements Expr {}
    record Mul(Expr left, Expr right) implements Expr {}

    // Evaluate expression - exhaustive switch (no default needed)
    double eval(Expr expr) {
        return switch (expr) {
            case Num(double v)        -> v;
            case Add(Expr l, Expr r)  -> eval(l) + eval(r);
            case Mul(Expr l, Expr r)  -> eval(l) * eval(r);
        };
    }

    // 3. Sealed with non-sealed subclass (opens the hierarchy again)
    sealed interface Animal permits Dog, Cat, WildAnimal {}
    record Dog(String name) implements Animal {}
    record Cat(String name) implements Animal {}
    non-sealed interface WildAnimal extends Animal {}  // can be extended freely

    static class Lion implements WildAnimal {}

    // 4. Area calculation using exhaustive switch
    static double area(Shape shape) {
        return switch (shape) {
            case Circle(double r)           -> Math.PI * r * r;
            case Rectangle(double w, double h) -> w * h;
            case Triangle(double b, double h)  -> 0.5 * b * h;
        };
    }

    public static void main(String[] args) {
        // Shape hierarchy
        Shape[] shapes = { new Circle(5), new Rectangle(4, 6), new Triangle(3, 8) };
        for (Shape s : shapes) {
            System.out.printf("%-30s area = %.2f%n", s, area(s));
        }

        // Expression tree: (2 + 3) * 4
        SealedClassesDemo demo = new SealedClassesDemo();
        Expr expr = new Mul(new Add(new Num(2), new Num(3)), new Num(4));
        System.out.println("(2 + 3) * 4 = " + demo.eval(expr));

        // Sealed class metadata
        System.out.println("Shape is sealed: " + Shape.class.isSealed());
        System.out.println("Permitted subclasses:");
        for (Class<?> c : Shape.class.getPermittedSubclasses()) {
            System.out.println("  " + c.getSimpleName());
        }

        // non-sealed subclass
        WildAnimal lion = new Lion();
        System.out.println("Lion is WildAnimal: " + (lion instanceof WildAnimal));
    }
}
