package org.binuraj.java17.hiddenclasses;

import java.lang.classfile.ClassFile;
import java.lang.classfile.ClassBuilder;
import java.lang.constant.ClassDesc;
import java.lang.constant.MethodTypeDesc;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;

/**
 * Java 15 - Hidden Classes (JEP 371)
 * Classes that cannot be used directly by bytecode of other classes.
 * Designed for frameworks that generate classes at runtime (e.g., lambda proxies).
 * Not discoverable by name, eligible for GC when no longer referenced.
 *
 * This demo uses the Java 24 ClassFile API (JEP 484) to generate bytecode at runtime,
 * then loads it as a hidden class — showcasing two features together.
 */
public class HiddenClassesDemo {

    public static void main(String[] args) throws Throwable {

        // 1. Generate bytecode for a simple class with a static greet() method
        //    using the ClassFile API (finalized in Java 24, available in Java 25)
        ClassDesc thisClass = ClassDesc.of("org.binuraj.java17.hiddenclasses.GeneratedGreeter");
        ClassDesc stringDesc = ClassDesc.of("java.lang.String");

        byte[] bytecode = ClassFile.of().build(thisClass, classBuilder -> {
            classBuilder.withMethod("greet",
                MethodTypeDesc.of(stringDesc),
                ClassFile.ACC_PUBLIC | ClassFile.ACC_STATIC,
                methodBuilder -> methodBuilder.withCode(codeBuilder -> {
                    codeBuilder.ldc("Hello from Hidden Class!");
                    codeBuilder.areturn();
                })
            );
        });

        // 2. Define as a hidden class
        MethodHandles.Lookup lookup = MethodHandles.lookup();
        MethodHandles.Lookup hiddenLookup = lookup.defineHiddenClass(
            bytecode,
            true,
            MethodHandles.Lookup.ClassOption.NESTMATE
        );

        Class<?> hiddenClass = hiddenLookup.lookupClass();

        // 3. Hidden class properties
        System.out.println("Hidden class name: " + hiddenClass.getName());
        System.out.println("isHidden():        " + hiddenClass.isHidden());

        // 4. Invoke greet() via MethodHandle
        var greetHandle = hiddenLookup.findStatic(
            hiddenClass, "greet", MethodType.methodType(String.class)
        );
        String result = (String) greetHandle.invoke();
        System.out.println("Result: " + result);

        // 5. Hidden class is NOT accessible via Class.forName
        try {
            Class.forName(hiddenClass.getName());
        } catch (ClassNotFoundException e) {
            System.out.println("Class.forName failed (expected): class is hidden");
        }

        // 6. Nest membership
        System.out.println("Nest host: " + hiddenClass.getNestHost().getSimpleName());
    }
}
