package org.binuraj.java8.repeatingannotations;

import java.lang.annotation.*;

/**
 * Java 8 - Repeating Annotations & Type Annotations
 * @Repeatable allows the same annotation to be applied multiple times.
 * Type annotations can be placed on any use of a type.
 */
public class RepeatingAnnotationsDemo {

    // 1. Define a repeatable annotation
    @Repeatable(Schedules.class)
    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.METHOD)
    @interface Schedule {
        String day();
        String time() default "09:00";
    }

    // Container annotation (required for @Repeatable)
    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.METHOD)
    @interface Schedules {
        Schedule[] value();
    }

    // 2. Apply the annotation multiple times
    @Schedule(day = "Monday",    time = "09:00")
    @Schedule(day = "Wednesday", time = "14:00")
    @Schedule(day = "Friday",    time = "11:00")
    public void weeklyMeeting() {
        System.out.println("Weekly meeting");
    }

    // 3. Type annotations (Java 8)
    @Retention(RetentionPolicy.RUNTIME)
    @Target({ElementType.TYPE_USE, ElementType.TYPE_PARAMETER})
    @interface NonNull {}

    static <@NonNull T> T identity(@NonNull T value) { return value; }

    public static void main(String[] args) throws Exception {
        RepeatingAnnotationsDemo demo = new RepeatingAnnotationsDemo();

        // Read repeating annotations via reflection
        var method = RepeatingAnnotationsDemo.class.getMethod("weeklyMeeting");

        // getAnnotationsByType - reads all repeated annotations
        Schedule[] schedules = method.getAnnotationsByType(Schedule.class);
        System.out.println("Schedules for weeklyMeeting:");
        for (Schedule s : schedules) {
            System.out.println("  " + s.day() + " at " + s.time());
        }

        // getAnnotation - reads the container
        Schedules container = method.getAnnotation(Schedules.class);
        System.out.println("Container has " + container.value().length + " schedules");

        // Type annotation usage
        @NonNull String value = identity("Hello");
        System.out.println("Type annotated value: " + value);
    }
}
