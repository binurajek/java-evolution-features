package org.binuraj.java17.switchexpressions;

/**
 * Java 14 - Switch Expressions (JEP 361, finalized)
 * Switch can now be used as an expression (returns a value).
 * Arrow syntax eliminates fall-through. yield returns from blocks.
 */
public class SwitchExpressionsDemo {

    enum Day { MON, TUE, WED, THU, FRI, SAT, SUN }

    public static void main(String[] args) {

        // 1. Arrow switch expression - no fall-through, returns value
        Day day = Day.WED;
        String type = switch (day) {
            case MON, TUE, WED, THU, FRI -> "Weekday";
            case SAT, SUN                -> "Weekend";
        };
        System.out.println(day + " is a " + type);

        // 2. Switch expression with yield (block body)
        int numLetters = switch (day) {
            case MON, FRI, SUN -> 6;
            case TUE           -> 7;
            case THU, SAT      -> 8;
            case WED           -> {
                System.out.println("Computing letters for WED...");
                yield 9;
            }
        };
        System.out.println("Letters in " + day + ": " + numLetters);

        // 3. Switch expression over String
        String command = "start";
        int code = switch (command) {
            case "start"   -> 1;
            case "stop"    -> 2;
            case "restart" -> 3;
            default        -> -1;
        };
        System.out.println("Command code: " + code);

        // 4. Switch expression over int
        int month = 2;
        int daysInMonth = switch (month) {
            case 1, 3, 5, 7, 8, 10, 12 -> 31;
            case 4, 6, 9, 11            -> 30;
            case 2                      -> 28;
            default -> throw new IllegalArgumentException("Invalid month: " + month);
        };
        System.out.println("Days in month " + month + ": " + daysInMonth);

        // 5. Traditional switch statement still works
        switch (day) {
            case SAT, SUN -> System.out.println("Weekend - rest!");
            default       -> System.out.println("Weekday - work!");
        }

        // 6. Nested switch expression
        for (Day d : Day.values()) {
            String schedule = switch (d) {
                case SAT, SUN -> "Off";
                case MON, FRI -> "Short day";
                default       -> "Full day";
            };
            System.out.println(d + ": " + schedule);
        }
    }
}
