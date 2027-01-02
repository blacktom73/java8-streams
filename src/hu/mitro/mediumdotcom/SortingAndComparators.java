package hu.mitro.mediumdotcom;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class SortingAndComparators {

    static class Employee {
        String name;
        double salary;

        Employee(String name, double salary) {
            this.name = name;
            this.salary = salary;
        }

        public double getSalary() {
            return salary;
        }

        public String getName() {
            return name;
        }

        @Override
        public String toString() {
            return "Employee{" +
                    "name='" + name + '\'' +
                    ", salary=" + salary +
                    '}';
        }
    }

    public static void main(String[] args) {
        // Question 15: Sort integers ascending
        List<Integer> numbers = Arrays.asList(5, 2, 8, 1, 9, 3);
        List<Integer> sortedNumbers = numbers.stream()
                .sorted()
                .toList();
        System.out.println(sortedNumbers);

        // Question 16: Sort employees by salary
        List<Employee> employees = Arrays.asList(
                new Employee("Amit", 100000),
                new Employee("Riya", 80000),
                new Employee("Karan", 90000)
        );
        List<Employee> employeesBySalary = employees.stream()
                .sorted(Comparator.comparing(Employee::getSalary))
                .toList();
        System.out.println(employeesBySalary);

        // Question 17: Sort by multiple fields
        List<Employee> employeesByNameAndSalary = employees.stream()
                .sorted(Comparator.comparing(Employee::getName)
                        .thenComparing(Employee::getSalary))
                .toList();
        System.out.println(employeesByNameAndSalary);
    }

}
