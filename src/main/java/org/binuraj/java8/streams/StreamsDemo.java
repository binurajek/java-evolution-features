package org.binuraj.java8.streams;

import java.util.*;
import java.util.stream.*;

/**
 * Java 8 - Streams API
 * Functional-style operations on sequences of elements.
 */
public class StreamsDemo {

    record Employee(String name, String dept, double salary) {}

    public static void main(String[] args) {
        List<Employee> employees = List.of(
            new Employee("Alice",   "Engineering", 95000),
            new Employee("Bob",     "Engineering", 85000),
            new Employee("Charlie", "HR",          60000),
            new Employee("Diana",   "HR",          65000),
            new Employee("Eve",     "Engineering", 110000)
        );

        // 1. filter + map + collect
        List<String> highEarners = employees.stream()
            .filter(e -> e.salary() > 80000)
            .map(Employee::name)
            .sorted()
            .collect(Collectors.toList());
        System.out.println("High earners: " + highEarners);

        // 2. groupingBy
        Map<String, List<Employee>> byDept = employees.stream()
            .collect(Collectors.groupingBy(Employee::dept));
        byDept.forEach((dept, emps) ->
            System.out.println(dept + ": " + emps.stream().map(Employee::name).toList()));

        // 3. averagingDouble
        Map<String, Double> avgSalaryByDept = employees.stream()
            .collect(Collectors.groupingBy(Employee::dept, Collectors.averagingDouble(Employee::salary)));
        System.out.println("Avg salary by dept: " + avgSalaryByDept);

        // 4. reduce
        double totalSalary = employees.stream()
            .mapToDouble(Employee::salary)
            .reduce(0, Double::sum);
        System.out.println("Total salary: " + totalSalary);

        // 5. flatMap
        List<List<Integer>> nested = List.of(List.of(1, 2), List.of(3, 4), List.of(5));
        List<Integer> flat = nested.stream().flatMap(Collection::stream).toList();
        System.out.println("flatMap: " + flat);

        // 6. distinct + limit + skip
        List<Integer> nums = List.of(1, 2, 2, 3, 3, 3, 4, 5);
        List<Integer> result = nums.stream().distinct().skip(1).limit(3).toList();
        System.out.println("distinct+skip+limit: " + result);

        // 7. Collectors.joining
        String names = employees.stream().map(Employee::name).collect(Collectors.joining(", ", "[", "]"));
        System.out.println("Names: " + names);

        // 8. anyMatch / allMatch / noneMatch
        System.out.println("Any in HR: "  + employees.stream().anyMatch(e -> e.dept().equals("HR")));
        System.out.println("All > 50k: "  + employees.stream().allMatch(e -> e.salary() > 50000));
        System.out.println("None < 0: "   + employees.stream().noneMatch(e -> e.salary() < 0));

        // 9. min / max
        employees.stream().max(Comparator.comparingDouble(Employee::salary))
            .ifPresent(e -> System.out.println("Highest paid: " + e.name()));

        // 10. IntStream range
        int sumTo10 = IntStream.rangeClosed(1, 10).sum();
        System.out.println("Sum 1-10: " + sumTo10);
    }
}
