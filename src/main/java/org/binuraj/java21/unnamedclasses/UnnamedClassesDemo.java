package org.binuraj.java21.unnamedclasses;

/**
 * Java 21 - Unnamed Classes and Instance Main Methods (JEP 445, Preview)
 * Simplifies entry point for small programs. Evolved into JEP 495 in Java 25.
 *
 * Key changes (preview in Java 21, evolved through Java 23/24/25):
 *  - main() can be an instance method (no static required)
 *  - main() can omit String[] args
 *  - Unnamed class: top-level code without a class declaration
 *
 * Evolution across versions:
 *  Java 21 (JEP 445) - First preview: instance main, unnamed classes
 *  Java 22 (JEP 463) - Second preview: refinements
 *  Java 23 (JEP 477) - Third preview: implicit imports added
 *  Java 24 (JEP 495) - Fourth preview: further refinements
 *  Java 25 (JEP 495) - Still preview
 *
 * True unnamed class (no class wrapper, saved as Hello.java):
 * ─────────────────────────────────────────────────────────────
 *   void main() {
 *       System.out.println("Hello from unnamed class!");
 *   }
 * ─────────────────────────────────────────────────────────────
 *
 * All valid main() signatures (most to least specific, JVM picks best):
 *   1. public static void main(String[] args)  ← classic, highest priority
 *   2. static void main(String[] args)
 *   3. public static void main()
 *   4. static void main()
 *   5. public void main(String[] args)
 *   6. void main(String[] args)
 *   7. public void main()
 *   8. void main()                             ← simplest, lowest priority
 */
public class UnnamedClassesDemo {

    // Instance main - no static, no public, no args
    void main() {
        System.out.println("Instance main() called!");
        greet("Java 21");
        showThreadInfo();
    }

    void greet(String name) {
        System.out.println("Hello, " + name + "!");
    }

    void showThreadInfo() {
        System.out.println("Running on: " + Thread.currentThread());
    }

    // Standard entry point to run this demo in a regular class context
    public static void main(String[] args) {
        new UnnamedClassesDemo().main();

        System.out.println("\n--- main() signature priority ---");
        System.out.println("1. public static void main(String[] args)  [classic]");
        System.out.println("2. static void main()");
        System.out.println("3. public void main(String[] args)");
        System.out.println("4. void main()                             [simplest]");
    }
}
