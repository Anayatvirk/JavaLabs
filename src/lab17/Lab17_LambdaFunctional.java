package lab17;

import java.util.*;
import java.util.function.*;

class Employee {
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    String getName() { return name; }
    double getSalary() { return salary; }

    public String toString() {
        return id + " " + name + " " + salary;
    }
}

public class Lab17_LambdaFunctional {
    public static void main(String[] args) {
        List<Employee> list = new ArrayList<>();
        list.add(new Employee(1, "Ravi", 45000));
        list.add(new Employee(2, "Anu", 60000));
        list.add(new Employee(3, "Simran", 52000));
        list.add(new Employee(4, "Karan", 38000));

        // 1. Sort using anonymous Comparator (by salary)
        Collections.sort(list, new Comparator<Employee>() {
            public int compare(Employee a, Employee b) {
                return Double.compare(a.salary, b.salary);
            }
        });
        System.out.println("Sorted by salary (anonymous class):");
        for (Employee e : list) System.out.println(e);

        // 2. Sort using lambda (by name)
        Collections.sort(list, (a, b) -> a.name.compareTo(b.name));
        System.out.println("\nSorted by name (lambda):");
        for (Employee e : list) System.out.println(e);

        // 3. Predicate - filter
        Predicate<Employee> highSalary = e -> e.salary > 50000;
        System.out.println("\nEmployees with salary > 50000 (Predicate):");
        for (Employee e : list) {
            if (highSalary.test(e)) System.out.println(e);
        }

        // 4. Function - transform
        Function<Employee, String> getUpperName = e -> e.name.toUpperCase();
        System.out.println("\nNames in upper case (Function):");
        for (Employee e : list) System.out.println(getUpperName.apply(e));

        // 5. Consumer - display
        Consumer<Employee> printer = e -> System.out.println("Employee -> " + e.name);
        System.out.println("\nUsing Consumer:");
        list.forEach(printer);

        // 6. Supplier - generate data
        Supplier<Employee> newEmployee = () -> new Employee(5, "NewJoinee", 30000);
        System.out.println("\nGenerated using Supplier: " + newEmployee.get());

        // 7. Method reference
        System.out.println("\nMethod reference (System.out::println):");
        list.forEach(System.out::println);
    }
}
