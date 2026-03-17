package org.binuraj.java25.implicitclasses;

/**
 * JEP 495 - Simple Source Files & Instance Main Methods (4th Preview in Java 25)
 * Also known as "Unnamed Classes and Instance Main Methods".
 *
 * Key changes:
 *  1. Instance main method - main() no longer needs to be static
 *  2. No args required   - main() can omit the String[] args parameter
 *  3. Implicit class     - top-level code without a class declaration (unnamed class)
 *
 * NOTE: Unnamed/implicit classes live in a file without a class wrapper.
 *       The example below shows the EQUIVALENT in a regular class for compilation.
 *       A true implicit class file would just contain the method body directly.
 *
 * True implicit class (HelloWorld.java - no class declaration needed):
 * -----------------------------------------------------------------------
 *   void main() {
 *       System.out.println("Hello, Java 25!");
 *   }
 * -----------------------------------------------------------------------
 *
 * Instance main method variants (all valid in Java 25 preview):
 * -----------------------------------------------------------------------
 *   // 1. Instance, no args
 *   void main() { ... }
 *
 *   // 2. Instance, with args
 *   void main(String[] args) { ... }
 *
 *   // 3. Static, no args (new)
 *   static void main() { ... }
 *
 *   // 4. Classic static with args (still works)
 *   public static void main(String[] args) { ... }
 * -----------------------------------------------------------------------
 */
public class ImplicitClassesDemo {

    // Instance main - no 'static', no 'public', no 'String[] args' required
    void main() {
        System.out.println("Instance main() - no static, no args!");
        greet("Java 25");
    }

    void greet(String name) {
        System.out.println("Hello, " + name + "!");
    }

    // For running in a standard class context, we bridge via static entry point
    public static void main(String[] args) {
        new ImplicitClassesDemo().main();

        System.out.println("\n--- Comparison of main() styles ---");
        System.out.println("Classic:  public static void main(String[] args)");
        System.out.println("Java 25:  void main()  <-- instance, no args, no public");
        System.out.println("Java 25:  static void main()  <-- static, no args");
    }
}
