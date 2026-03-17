package org.binuraj.java8.datetime;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjusters;

/**
 * Java 8 - Date and Time API (java.time)
 * Immutable, thread-safe replacement for java.util.Date and Calendar.
 */
public class DateTimeDemo {

    public static void main(String[] args) {

        // 1. LocalDate - date without time
        LocalDate today = LocalDate.now();
        LocalDate birthday = LocalDate.of(1990, Month.JUNE, 15);
        System.out.println("Today: " + today);
        System.out.println("Birthday: " + birthday);
        System.out.println("Days until next birthday: " +
            ChronoUnit.DAYS.between(today, birthday.withYear(today.getYear())
                .isBefore(today) ? birthday.withYear(today.getYear() + 1) : birthday.withYear(today.getYear())));

        // 2. LocalTime - time without date
        LocalTime now = LocalTime.now();
        LocalTime meeting = LocalTime.of(14, 30);
        System.out.println("Now: " + now.truncatedTo(ChronoUnit.SECONDS));
        System.out.println("Meeting: " + meeting);
        System.out.println("Minutes until meeting: " + ChronoUnit.MINUTES.between(now, meeting));

        // 3. LocalDateTime - date + time, no timezone
        LocalDateTime ldt = LocalDateTime.now();
        System.out.println("LocalDateTime: " + ldt.truncatedTo(ChronoUnit.SECONDS));

        // 4. ZonedDateTime - with timezone
        ZonedDateTime utc    = ZonedDateTime.now(ZoneId.of("UTC"));
        ZonedDateTime ist    = utc.withZoneSameInstant(ZoneId.of("Asia/Kolkata"));
        ZonedDateTime ny     = utc.withZoneSameInstant(ZoneId.of("America/New_York"));
        System.out.println("UTC: " + utc.truncatedTo(ChronoUnit.SECONDS));
        System.out.println("IST: " + ist.truncatedTo(ChronoUnit.SECONDS));
        System.out.println("NY:  " + ny.truncatedTo(ChronoUnit.SECONDS));

        // 5. Instant - machine timestamp
        Instant start = Instant.now();
        Instant end   = start.plusSeconds(3600);
        System.out.println("Duration: " + Duration.between(start, end).toMinutes() + " minutes");

        // 6. Period - date-based amount
        Period period = Period.between(birthday, today);
        System.out.println("Age: " + period.getYears() + " years, " + period.getMonths() + " months");

        // 7. DateTimeFormatter
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd-MMM-yyyy HH:mm");
        System.out.println("Formatted: " + ldt.format(fmt));
        LocalDate parsed = LocalDate.parse("25-Dec-2025", DateTimeFormatter.ofPattern("dd-MMM-yyyy"));
        System.out.println("Parsed: " + parsed);

        // 8. TemporalAdjusters
        LocalDate firstDayOfMonth = today.with(TemporalAdjusters.firstDayOfMonth());
        LocalDate nextMonday      = today.with(TemporalAdjusters.next(DayOfWeek.MONDAY));
        System.out.println("First of month: " + firstDayOfMonth);
        System.out.println("Next Monday: "    + nextMonday);

        // 9. Arithmetic
        LocalDate nextWeek  = today.plusWeeks(1);
        LocalDate lastMonth = today.minusMonths(1);
        System.out.println("Next week: "  + nextWeek);
        System.out.println("Last month: " + lastMonth);
    }
}
