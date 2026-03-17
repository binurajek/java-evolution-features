package org.binuraj.java25.foreignmemory;

import java.lang.foreign.*;
import java.lang.invoke.MethodHandle;
import java.nio.charset.StandardCharsets;

/**
 * JEP 454 / JEP 472 - Foreign Function & Memory API (Finalized in Java 22, stable in Java 25)
 * Provides safe, efficient access to native memory and native functions
 * without JNI. Replaces sun.misc.Unsafe for off-heap memory use cases.
 */
public class ForeignMemoryDemo {

    public static void main(String[] args) throws Throwable {

        // 1. Allocate off-heap memory in a confined arena (auto-freed on close)
        try (Arena arena = Arena.ofConfined()) {

            // Allocate a single int off-heap
            MemorySegment intSeg = arena.allocate(ValueLayout.JAVA_INT);
            intSeg.set(ValueLayout.JAVA_INT, 0, 42);
            int value = intSeg.get(ValueLayout.JAVA_INT, 0);
            System.out.println("Off-heap int: " + value);

            // Allocate an array of longs off-heap
            int count = 5;
            MemorySegment longArray = arena.allocate(ValueLayout.JAVA_LONG, count);
            for (int i = 0; i < count; i++) {
                longArray.setAtIndex(ValueLayout.JAVA_LONG, i, (long) (i + 1) * 10);
            }
            System.out.print("Off-heap long array: ");
            for (int i = 0; i < count; i++) {
                System.out.print(longArray.getAtIndex(ValueLayout.JAVA_LONG, i) + " ");
            }
            System.out.println();

            // Allocate a C-style string off-heap
            MemorySegment strSeg = arena.allocateFrom("Hello from native memory!");
            String nativeStr = strSeg.getString(0, StandardCharsets.UTF_8);
            System.out.println("Off-heap string: " + nativeStr);
        }
        // Memory is automatically freed here - no manual free() needed

        // 2. Call a native function via FFI (strlen from libc)
        callNativeStrlen();
    }

    static void callNativeStrlen() throws Throwable {
        // Look up 'strlen' in the C standard library
        Linker linker = Linker.nativeLinker();
        SymbolLookup stdlib = linker.defaultLookup();

        MemorySegment strlenAddr = stdlib.find("strlen")
                .orElseThrow(() -> new RuntimeException("strlen not found"));

        // Describe the function signature: (pointer) -> long
        FunctionDescriptor descriptor = FunctionDescriptor.of(
                ValueLayout.JAVA_LONG,
                ValueLayout.ADDRESS
        );

        MethodHandle strlen = linker.downcallHandle(strlenAddr, descriptor);

        try (Arena arena = Arena.ofConfined()) {
            MemorySegment cStr = arena.allocateFrom("Hello, FFI!");
            long len = (long) strlen.invoke(cStr);
            System.out.println("strlen(\"Hello, FFI!\") = " + len);
        }
    }
}
