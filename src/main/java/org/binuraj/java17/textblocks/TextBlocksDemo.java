package org.binuraj.java17.textblocks;

/**
 * Java 15 - Text Blocks (JEP 378, finalized)
 * Multi-line string literals with automatic indentation stripping.
 */
public class TextBlocksDemo {

    public static void main(String[] args) {

        // 1. JSON text block
        String json = """
                {
                    "name": "Alice",
                    "age": 30,
                    "skills": ["Java", "Python", "SQL"]
                }
                """;
        System.out.println("JSON:\n" + json);

        // 2. HTML text block
        String html = """
                <html>
                    <body>
                        <h1>Hello, Java 15!</h1>
                    </body>
                </html>
                """;
        System.out.println("HTML:\n" + html);

        // 3. SQL text block
        String sql = """
                SELECT u.name, u.email, o.total
                FROM users u
                JOIN orders o ON u.id = o.user_id
                WHERE o.total > 100
                ORDER BY o.total DESC
                """;
        System.out.println("SQL:\n" + sql);

        // 4. Indentation control - closing """ position matters
        String indented = """
                    Line 1
                    Line 2
                """; // closing """ at column 16 strips 16 spaces
        System.out.println("Indented:\n" + indented);

        // 5. Escape sequences in text blocks
        // \s - explicit trailing space (prevents stripping)
        // \ (line continuation) - joins lines without newline
        String oneLiner = """
                Hello, \
                World!
                """;
        System.out.println("Line continuation: " + oneLiner);

        // 6. String methods work normally
        System.out.println("JSON contains 'Alice': " + json.contains("Alice"));
        System.out.println("JSON lines: " + json.lines().count());

        // 7. formatted() - text block with placeholders
        String template = """
                Name:  %s
                Age:   %d
                Score: %.1f
                """.formatted("Bob", 25, 98.5);
        System.out.println("Formatted:\n" + template);
    }
}
