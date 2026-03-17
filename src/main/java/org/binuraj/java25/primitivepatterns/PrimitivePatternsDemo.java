package org.binuraj.java25.primitivepatterns;

/**
 * JEP 488 - Primitive Types in Patterns, instanceof, and switch (2nd Preview in Java 25)
 * Allows primitive types in all pattern contexts, removing the restriction
 * that patterns only work with reference types.
 */
public class PrimitivePatternsDemo {

    public static void main(String[] args) {

        // 1. Primitive type pattern in instanceof
        long bigNumber = 42L;
        if (bigNumber instanceof int i) {
            System.out.println("Fits in int: " + i);
        } else {
            System.out.println("Does not fit in int");
        }

        double pi = 3.14;
        if (pi instanceof int i) {
            System.out.println("Exact int: " + i);
        } else {
            System.out.println("Not an exact int: " + pi);
        }

        // 2. Primitive patterns in switch
        Object obj = 127;
        String result = switch (obj) {
            case int i when i < 0   -> "negative int: " + i;
            case int i when i == 0  -> "zero";
            case int i              -> "positive int: " + i;
            case long l             -> "long: " + l;
            case double d           -> "double: " + d;
            case String s           -> "string: " + s;
            default                 -> "other";
        };
        System.out.println(result);

        // 3. Switch over primitive directly (no boxing needed)
        float sensor = 98.6f;
        String status = switch (sensor) {
            case float f when f < 36.0f  -> "Hypothermia";
            case float f when f <= 37.5f -> "Normal";
            case float f when f <= 39.0f -> "Fever";
            default                      -> "High Fever";
        };
        System.out.println("Status: " + status);

        // 4. byte/short patterns
        byte b = 100;
        if (b instanceof byte val) {
            System.out.println("Byte value: " + val);
        }
    }
}
