package org.binuraj.java17.randomgenerators;

import java.util.random.RandomGenerator;
import java.util.random.RandomGeneratorFactory;
import java.util.stream.Collectors;

/**
 * Java 17 - Enhanced Pseudo-Random Number Generators (JEP 356)
 * New RandomGenerator interface and factory. Multiple algorithm implementations.
 */
public class RandomGeneratorsDemo {

    public static void main(String[] args) {

        // 1. RandomGenerator interface - algorithm-agnostic
        RandomGenerator rng = RandomGenerator.of("L64X128MixRandom");
        System.out.println("Random int:    " + rng.nextInt(100));
        System.out.println("Random double: " + rng.nextDouble());
        System.out.println("Random long:   " + rng.nextLong(1000));

        // 2. Xoshiro256PlusPlus - fast, high quality
        RandomGenerator xoshiro = RandomGenerator.of("Xoshiro256PlusPlus");
        System.out.println("\nXoshiro256PlusPlus:");
        xoshiro.ints(5, 1, 101).forEach(n -> System.out.print(n + " "));
        System.out.println();

        // 3. SplittableRandom equivalent - SplittableGenerator
        RandomGenerator.SplittableGenerator splittable =
            RandomGeneratorFactory.<RandomGenerator.SplittableGenerator>of("L64X128MixRandom")
                .create();
        System.out.println("\nSplittable splits:");
        splittable.splits(3)
            .map(g -> g.nextInt(100))
            .forEach(n -> System.out.print(n + " "));
        System.out.println();

        // 4. JumpableGenerator - jump ahead in sequence
        RandomGenerator.JumpableGenerator jumpable =
            RandomGeneratorFactory.<RandomGenerator.JumpableGenerator>of("Xoroshiro128PlusPlus")
                .create();
        System.out.println("\nBefore jump: " + jumpable.nextInt(100));
        jumpable.jump();
        System.out.println("After jump:  " + jumpable.nextInt(100));

        // 5. List all available algorithms
        System.out.println("\nAvailable RNG algorithms:");
        RandomGeneratorFactory.all()
            .map(f -> f.name() + " (group=" + f.group() + ")")
            .sorted()
            .forEach(s -> System.out.println("  " + s));

        // 6. Stream of random values
        System.out.println("\n5 random doubles [0,1):");
        rng.doubles(5).forEach(d -> System.out.printf("  %.4f%n", d));
    }
}
