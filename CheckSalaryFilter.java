import java.util.*;

class Employee {
    String name;
    int salary;

    Employee(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }
}

public class CheckSalaryFilter {
    public static void main(String[] args) {
        List<Employee> empList = Arrays.asList(
            new Employee("A", 40000),
            new Employee("B", 60000),
            new Employee("C", 70000)
        );

        empList.stream()
               .filter(e -> e.salary > 50000)
               .forEach(e -> System.out.println(e.name + " " + e.salary));
    }
}