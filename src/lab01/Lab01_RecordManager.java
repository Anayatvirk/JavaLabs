package lab01;

import java.util.*;

class Student {
    int rollNo;
    String name;
    double marks;

    Student(int rollNo, String name, double marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    public String toString() {
        return "Roll No: " + rollNo + ", Name: " + name + ", Marks: " + marks;
    }
}

public class Lab01_RecordManager {
    static ArrayList<Student> list = new ArrayList<>();
    static HashSet<Integer> ids = new HashSet<>();          // unique roll numbers
    static HashMap<Integer, Student> map = new HashMap<>(); // ID based search

    static void add(Student s) {
        if (ids.contains(s.rollNo)) {
            System.out.println("Roll no " + s.rollNo + " already exists. Not added.");
            return;
        }
        list.add(s);
        ids.add(s.rollNo);
        map.put(s.rollNo, s);
        System.out.println("Added: " + s.name);
    }

    static void display() {
        System.out.println("--- All Students ---");
        for (Student s : list) {
            System.out.println(s);
        }
    }

    static void search(int id) {
        Student s = map.get(id);
        if (s != null) {
            System.out.println("Found: " + s);
        } else {
            System.out.println("Student with roll no " + id + " not found.");
        }
    }

    static void update(int id, double newMarks) {
        Student s = map.get(id);
        if (s != null) {
            s.marks = newMarks; // same object is in list and map
            System.out.println("Updated marks of " + s.name);
        } else {
            System.out.println("Student with roll no " + id + " not found.");
        }
    }

    static void delete(int id) {
        Student s = map.get(id);
        if (s != null) {
            list.remove(s);
            ids.remove(id);
            map.remove(id);
            System.out.println("Deleted: " + s.name);
        } else {
            System.out.println("Student with roll no " + id + " not found.");
        }
    }

    static void sortByMarks() {
        Collections.sort(list, new Comparator<Student>() {
            public int compare(Student a, Student b) {
                return Double.compare(b.marks, a.marks); // highest first
            }
        });
        System.out.println("Sorted by marks (highest first).");
    }

    public static void main(String[] args) {
        add(new Student(101, "Anu", 78.5));
        add(new Student(102, "Ravi", 85));
        add(new Student(103, "Simran", 66));
        add(new Student(101, "Duplicate", 50)); // duplicate id
        display();

        search(102);
        search(999);

        update(103, 90);
        delete(101);
        display();

        sortByMarks();
        display();
    }
}
