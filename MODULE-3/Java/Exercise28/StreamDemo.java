package Exercise28;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

class Employee {
    String name;
    String department;
    double salary;

    public Employee(String name, String dept, double salary) {
        this.name = name;
        this.department = dept;
        this.salary = salary;
    }

    public String toString() {
        return String.format("%s (%s, $%.2f)", name, department, salary);
    }
}

public class StreamDemo {

    public static void main(String[] args) {
        // sample data
        List<Employee> team = Arrays.asList(
            new Employee("Alice", "Engineering", 85000),
            new Employee("Bob", "Marketing", 62000),
            new Employee("Charlie", "Engineering", 92000),
            new Employee("Diana", "Sales", 72000),
            new Employee("Eve", "Engineering", 78000),
            new Employee("Frank", "Marketing", 55000)
        );

        // filter: get all Engineering employees
        List<Employee> engineers = team.stream()
            .filter(emp -> "Engineering".equals(emp.department))
            .collect(Collectors.toList());

        System.out.println("=== Engineering Team ===");
        engineers.forEach(System.out::println);

        // map: extract all names
        List<String> allNames = team.stream()
            .map(emp -> emp.name)
            .collect(Collectors.toList());

        System.out.println("\n=== All Names ===");
        System.out.println(allNames);

        // filter + map: get names of high earners (>75000)
        List<String> highEarners = team.stream()
            .filter(emp -> emp.salary > 75000)
            .map(emp -> emp.name + " ($" + emp.salary + ")")
            .collect(Collectors.toList());

        System.out.println("\n=== High Earners ===");
        highEarners.forEach(System.out::println);

        // reduce: compute total salary
        double totalPayroll = team.stream()
            .map(emp -> emp.salary)
            .reduce(0.0, (sum, sal) -> sum + sal);

        System.out.println("\n=== Total Payroll: $" + totalPayroll);

        // counting: how many in each dept using collect with groupingBy
        var deptCounts = team.stream()
            .collect(Collectors.groupingBy(emp -> emp.department, Collectors.counting()));

        System.out.println("\n=== Department Headcount ===");
        deptCounts.forEach((dept, count) -> System.out.println(dept + ": " + count));

        // find first engineer
        team.stream()
            .filter(e -> "Engineering".equals(e.department))
            .findFirst()
            .ifPresent(e -> System.out.println("\nFirst engineer: " + e.name));
    }
}
