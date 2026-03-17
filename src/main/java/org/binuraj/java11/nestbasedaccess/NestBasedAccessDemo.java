package org.binuraj.java11.nestbasedaccess;

import java.lang.reflect.Field;

/**
 * Java 11 - Nest-Based Access Control (JEP 181)
 * Nested classes can access each other's private members directly
 * without synthetic bridge methods. Introduces getNestHost() / getNestMembers().
 */
public class NestBasedAccessDemo {

    // private field accessed by inner class - no bridge method needed in Java 11
    private String secret = "TopSecret";

    class Inner {
        private int code = 42;

        void revealSecret() {
            // Direct access to outer private field (no synthetic accessor in Java 11)
            System.out.println("Outer secret: " + secret);
        }
    }

    static class StaticNested {
        private String data = "NestedData";

        void show(NestBasedAccessDemo outer) {
            // Access outer private field directly
            System.out.println("Outer secret from static nested: " + outer.secret);
        }
    }

    public static void main(String[] args) {
        NestBasedAccessDemo outer = new NestBasedAccessDemo();

        // 1. Inner class accesses outer private field
        Inner inner = outer.new Inner();
        inner.revealSecret();

        // 2. Static nested accesses outer private field
        StaticNested nested = new StaticNested();
        nested.show(outer);

        // 3. Nest host / nest members via reflection (Java 11 API)
        Class<?> nestHost = Inner.class.getNestHost();
        System.out.println("Nest host of Inner: " + nestHost.getSimpleName());

        Class<?>[] nestMembers = NestBasedAccessDemo.class.getNestMembers();
        System.out.println("Nest members of NestBasedAccessDemo:");
        for (Class<?> member : nestMembers) {
            System.out.println("  " + member.getSimpleName());
        }

        // 4. isNestmateOf
        System.out.println("Inner isNestmateOf StaticNested: " +
            Inner.class.isNestmateOf(StaticNested.class));
        System.out.println("Inner isNestmateOf String: " +
            Inner.class.isNestmateOf(String.class));
    }
}
