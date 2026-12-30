package hu.mitro.mediumdotcom;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupingAndPartitioning {

    public static void main(String[] args) {
        // Question 11: Group numbers by even/odd
        List<Integer> numbers1 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);
        Map<String, List<Integer>> partitionedNumbers1 = numbers1.stream()
                .collect(Collectors.groupingBy(number -> number % 2 == 0 ? "Even" : "Odd"));
        System.out.println(partitionedNumbers1);

        // Question 12: Group employees by department
        List<Employee> employees = Arrays.asList(
                new Employee("Sarvesh", "SDE"),
                new Employee("Sonali", "HR"),
                new Employee("Barvesh", "SDE"),
                new Employee("Kavesh", "Finance"),
                new Employee("Moresh", "HR"),
                new Employee("Paramesh", "SDE")
        );
        Map<String, List<Employee>> employeesByDept = employees.stream().collect(Collectors.groupingBy(Employee::getDept));
        System.out.println(employeesByDept);

        // Question 13: Count employees per department
        Map<String, Long> countByDept = employees.stream().collect(Collectors.groupingBy(Employee::getDept, Collectors.counting()));
        System.out.println(countByDept);

        // Question 14: Partition numbers (>10 / ≤10)
        List<Integer> numbers2 = Arrays.asList(5, 8, 12, 15, 3, 20, 1);
        Map<Boolean, List<Integer>> partitionedNumbers2 = numbers2.stream()
                .collect(Collectors.partitioningBy(number -> number <= 10));
        System.out.println(partitionedNumbers2);

    }


}
