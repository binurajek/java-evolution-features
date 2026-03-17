package org.binuraj.java25.moduleimport;

// JEP 494 - Module Import Declarations (2nd Preview in Java 25)
// import module java.base; would import ALL exported packages of java.base at once.
// This avoids writing dozens of individual import statements.
// NOTE: 'import module' syntax requires --enable-preview and is a source-level feature.
//       The example below shows the EQUIVALENT of what 'import module java.base' provides.

// Traditional way (what you'd normally write):
import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.HashMap;
import java.io.IOException;
import java.nio.file.Path;

// With JEP 494 (module import), the above is replaced by a single line:
//   import module java.base;
// This imports all public types from all packages exported by java.base.

/**
 * JEP 494 - Module Import Declarations (2nd Preview in Java 25)
 *
 * New syntax:  import module <module-name>;
 *
 * Benefits:
 *  - Single import replaces many individual package imports
 *  - Especially useful in scripts, educational code, and exploratory programs
 *  - Works with any named module on the module path
 *
 * Example (requires --enable-preview):
 *   import module java.base;       // replaces all java.util.*, java.io.*, java.nio.* etc.
 *   import module java.desktop;    // imports java.awt.*, javax.swing.* etc.
 *   import module java.sql;        // imports java.sql.*, javax.sql.* etc.
 */
public class ModuleImportDemo {

    public static void main(String[] args) {
        // All these types are available via 'import module java.base'
        List<String> names = new ArrayList<>(List.of("Alice", "Bob", "Charlie"));
        Map<String, Integer> scores = new HashMap<>();
        scores.put("Alice", 95);
        scores.put("Bob", 87);

        names.forEach(name -> System.out.println(name + " -> " + scores.getOrDefault(name, 0)));

        Path path = Path.of("/tmp/example.txt");
        System.out.println("Path: " + path);

        // Demonstrating that IOException (from java.io) is also available
        try {
            throw new IOException("demo");
        } catch (IOException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println("\nWith 'import module java.base', all the above imports");
        System.out.println("(List, Map, ArrayList, HashMap, IOException, Path) are");
        System.out.println("covered by a single: import module java.base;");
    }
}
