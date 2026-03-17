package org.binuraj.java11.stringmethods;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Java 11 - New String Methods
 * isBlank, lines, strip, stripLeading, stripTrailing, repeat
 */
public class StringMethodsDemo {

    public static void main(String[] args) {

        // 1. isBlank() - true if empty or only whitespace (Unicode-aware)
        System.out.println("isBlank tests:");
        System.out.println("  \"\".isBlank()       = " + "".isBlank());
        System.out.println("  \"  \".isBlank()     = " + "  ".isBlank());
        System.out.println("  \"hi\".isBlank()     = " + "hi".isBlank());
        System.out.println("  \"\\t\\n\".isBlank()  = " + "\t\n".isBlank());

        // 2. strip() - Unicode-aware trim (vs trim() which only handles ASCII whitespace)
        String padded = "  \u2003Hello World\u2003  "; // \u2003 = em space
        System.out.println("\nstrip() vs trim():");
        System.out.println("  strip():         '" + padded.strip() + "'");
        System.out.println("  trim():          '" + padded.trim() + "'");  // won't remove em space
        System.out.println("  stripLeading():  '" + padded.stripLeading() + "'");
        System.out.println("  stripTrailing(): '" + padded.stripTrailing() + "'");

        // 3. lines() - splits by line terminators, returns Stream<String>
        String multiline = "Line 1\nLine 2\r\nLine 3\rLine 4";
        System.out.println("\nlines():");
        multiline.lines().forEach(l -> System.out.println("  '" + l + "'"));

        List<String> nonBlankLines = multiline.lines()
            .filter(l -> !l.isBlank())
            .collect(Collectors.toList());
        System.out.println("Non-blank line count: " + nonBlankLines.size());

        // 4. repeat(n) - repeats the string n times
        System.out.println("\nrepeat():");
        System.out.println("  \"ab\".repeat(4) = " + "ab".repeat(4));
        System.out.println("  \"-\".repeat(20) = " + "-".repeat(20));

        // 5. Combining new methods
        String csv = "  Alice  \n  Bob  \n  \n  Charlie  ";
        List<String> names = csv.lines()
            .map(String::strip)
            .filter(s -> !s.isBlank())
            .collect(Collectors.toList());
        System.out.println("\nParsed names: " + names);
    }
}
