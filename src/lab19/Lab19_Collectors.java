package lab19;

import java.util.*;
import java.util.stream.*;

class Student {
    String name;
    String course;
    double marks;

    Student(String name, String course, double marks) {
        this.name = name;
        this.course = course;
        this.marks = marks;
    }

    String getName() { return name; }
    String getCourse() { return course; }
    double getMarks() { return marks; }

    public String toString() {
        return name + "(" + marks + ")";
    }
}

public class Lab19_Collectors {
    public static void main(String[] args) {
        List<Student> list = Arrays.asList(
            new Student("Anu", "CSE", 78),
            new Student("Ravi", "AIML", 85),
            new Student("Simran", "CSE", 35),
            new Student("Karan", "AIML", 92),
            new Student("Meera", "CSE", 55),
            new Student("Dev", "AIML", 30)
        );

        // toList and toSet
        List<String> names = list.stream().map(Student::getName).collect(Collectors.toList());
        System.out.println("Names (toList): " + names);

        Set<String> courses = list.stream().map(Student::getCourse).collect(Collectors.toSet());
        System.out.println("Courses (toSet): " + courses);

        // joining
        String joined = list.stream().map(Student::getName).collect(Collectors.joining(", "));
        System.out.println("Joined names: " + joined);

        // groupingBy - group-wise records
        Map<String, List<Student>> byCourse = list.stream().collect(Collectors.groupingBy(Student::getCourse));
        System.out.println("\nGroup-wise records:");
        for (String c : byCourse.keySet()) {
            System.out.println(c + " -> " + byCourse.get(c));
        }

        // partitioningBy - pass / fail (pass mark = 40)
        Map<Boolean, List<Student>> passFail = list.stream().collect(Collectors.partitioningBy(s -> s.marks >= 40));
        System.out.println("\nPassed: " + passFail.get(true));
        System.out.println("Failed: " + passFail.get(false));

        // counting per course
        Map<String, Long> countByCourse = list.stream()
                .collect(Collectors.groupingBy(Student::getCourse, Collectors.counting()));
        System.out.println("\nCount per course: " + countByCourse);

        // summarizingDouble - count, average, min, max
        DoubleSummaryStatistics stats = list.stream().collect(Collectors.summarizingDouble(Student::getMarks));
        System.out.println("\nTotal students : " + stats.getCount());
        System.out.println("Average marks  : " + stats.getAverage());
        System.out.println("Minimum marks  : " + stats.getMin());
        System.out.println("Maximum marks  : " + stats.getMax());
    }
}
