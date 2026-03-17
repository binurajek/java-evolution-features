package org.binuraj;

/**
 * Java Features Showcase - JDK 8 through JDK 25
 * All examples run on JDK 25 with --enable-preview.
 *
 * Package structure:
 *
 * org.binuraj
 * ├── java8/
 * │   ├── lambdas/              LambdaDemo               - Lambda expressions
 * │   ├── methodreferences/     MethodReferencesDemo     - 4 kinds of method references
 * │   ├── streams/              StreamsDemo              - Stream API (filter/map/collect/reduce)
 * │   ├── optionals/            OptionalDemo             - Optional<T> null-safe container
 * │   ├── defaultmethods/       DefaultMethodsDemo       - Default & static interface methods
 * │   ├── functionalinterfaces/ FunctionalInterfacesDemo - Predicate, Function, Consumer, Supplier
 * │   ├── datetime/             DateTimeDemo             - java.time API (LocalDate, ZonedDateTime)
 * │   ├── base64/               Base64Demo               - Base64 encoding/decoding
 * │   ├── stringjoiner/         StringJoinerDemo         - StringJoiner & String.join
 * │   ├── concurrency/          CompletableFutureDemo    - CompletableFuture async pipelines
 * │   └── repeatingannotations/ RepeatingAnnotationsDemo - @Repeatable & type annotations
 * │
 * ├── java11/
 * │   ├── stringmethods/        StringMethodsDemo        - isBlank, strip, lines, repeat
 * │   ├── httpclient/           HttpClientDemo           - HTTP Client API (sync/async, HTTP/2)
 * │   ├── localvartyperef/      LocalVarTypeRefDemo      - var in lambda parameters (JEP 323)
 * │   ├── apienhancements/      ApiEnhancementsDemo      - Files.readString, Predicate.not, Optional.isEmpty
 * │   ├── collectionfactories/  CollectionFactoriesDemo  - List.of, Set.of, Map.of, Map.entry
 * │   └── nestbasedaccess/      NestBasedAccessDemo      - Nest-based access control (JEP 181)
 * │
 * ├── java17/
 * │   ├── records/              RecordsDemo              - Records (JEP 395)
 * │   ├── sealedclasses/        SealedClassesDemo        - Sealed classes/interfaces (JEP 409)
 * │   ├── patterninstanceof/    PatternInstanceofDemo    - Pattern matching instanceof (JEP 394)
 * │   ├── textblocks/           TextBlocksDemo           - Text blocks (JEP 378)
 * │   ├── switchexpressions/    SwitchExpressionsDemo    - Switch expressions (JEP 361)
 * │   ├── randomgenerators/     RandomGeneratorsDemo     - Enhanced PRNG (JEP 356)
 * │   └── hiddenclasses/        HiddenClassesDemo        - Hidden classes (JEP 371)
 * │
 * ├── java21/
 * │   ├── virtualthreads/       VirtualThreadsDemo       - Virtual Threads (JEP 444)
 * │   ├── recordpatterns/       RecordPatternsDemo       - Record Patterns (JEP 440)
 * │   ├── patternswitch/        PatternSwitchDemo        - Pattern Matching for switch (JEP 441)
 * │   ├── sequencedcollections/ SequencedCollectionsDemo - Sequenced Collections (JEP 431)
 * │   ├── unnamedpatterns/      UnnamedPatternsDemo      - Unnamed Patterns & Variables (JEP 443)
 * │   └── unnamedclasses/       UnnamedClassesDemo       - Unnamed Classes & Instance Main (JEP 445)
 * │
 * └── java25/
 *     ├── virtualthreads/       VirtualThreadsDemo       - Virtual Threads (stable)
 *     ├── recordpatterns/       RecordPatternsDemo       - Record Patterns (stable)
 *     ├── patternswitch/        PatternSwitchDemo        - Pattern Matching for switch (stable)
 *     ├── sequencedcollections/ SequencedCollectionsDemo - Sequenced Collections (stable)
 *     ├── streamgatherers/      StreamGatherersDemo      - Stream Gatherers (JEP 485, finalized)
 *     ├── structuredconcurrency/StructuredConcurrencyDemo- Structured Concurrency (JEP 499, preview)
 *     ├── scopedvalues/         ScopedValuesDemo         - Scoped Values (JEP 500, preview)
 *     ├── primitivepatterns/    PrimitivePatternsDemo    - Primitive Types in Patterns (JEP 488, preview)
 *     ├── flexibleconstructors/ FlexibleConstructorsDemo - Flexible Constructor Bodies (JEP 492, preview)
 *     ├── moduleimport/         ModuleImportDemo         - Module Import Declarations (JEP 494, preview)
 *     ├── implicitclasses/      ImplicitClassesDemo      - Simple Source Files (JEP 495, preview)
 *     ├── foreignmemory/        ForeignMemoryDemo        - Foreign Function & Memory API (JEP 454)
 *     ├── quantumcrypto/        QuantumCryptoDemo        - ML-KEM + ML-DSA (JEP 496/497, finalized)
 *     └── compactheaders/       CompactObjectHeadersDemo - Compact Object Headers (JEP 450, experimental)
 *
 * Run with: --enable-preview (required for Java 25 preview features)
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=".repeat(60));
        System.out.println("  Java Features Showcase: JDK 8 → JDK 25");
        System.out.println("=".repeat(60));
        System.out.println("Navigate to individual demo classes to run each feature.");
        System.out.println("All demos compile and run on JDK 25 with --enable-preview.");
        System.out.println();
        System.out.println("Java version: " + System.getProperty("java.version"));
        System.out.println("Java vendor:  " + System.getProperty("java.vendor"));
    }
}
