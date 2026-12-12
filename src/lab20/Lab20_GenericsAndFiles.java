package lab20;

import java.io.*;
import java.util.*;

// Simple generic class
class Box<T> {
    private T item;

    void store(T item) {
        this.item = item;
    }

    T get() {
        return item;
    }
}

class Student {
    int id;
    String name;
    double marks;

    Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public String toString() {
        return id + "," + name + "," + marks;
    }
}

public class Lab20_GenericsAndFiles {
    public static void main(String[] args) {
        // ---------- Part 1: Generics ----------
        Box<String> b1 = new Box<>();
        b1.store("Hello Generics");
        System.out.println("String box  : " + b1.get());

        Box<Integer> b2 = new Box<>();
        b2.store(100);
        System.out.println("Integer box : " + b2.get());

        Box<Student> b3 = new Box<>();
        b3.store(new Student(0, "Sample", 50));
        System.out.println("Student box : " + b3.get());

        // ---------- Part 2: File handling ----------
        ArrayList<Student> list = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader("students.csv"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length != 3) {
                    System.out.println("Skipping invalid line: " + line);
                    continue;
                }
                try {
                    int id = Integer.parseInt(parts[0].trim());
                    String name = parts[1].trim();
                    double marks = Double.parseDouble(parts[2].trim());
                    list.add(new Student(id, name, marks));
                } catch (NumberFormatException e) {
                    System.out.println("Skipping line with bad number: " + line);
                }
            }
        } catch (IOException e) {
            System.out.println("Could not read file: " + e.getMessage());
            return;
        }

        System.out.println("\nRecords read from file:");
        for (Student s : list) System.out.println(s);

        // search
        int searchId = 2;
        for (Student s : list) {
            if (s.id == searchId) {
                System.out.println("\nSearch result: " + s);
            }
        }

        // update: add 5 marks to student with id 3
        for (Student s : list) {
            if (s.id == 3) {
                s.marks = s.marks + 5;
                System.out.println("Updated marks of " + s.name);
            }
        }

        // write updated records to another file
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("updated_students.csv"))) {
            for (Student s : list) {
                bw.write(s.toString());
                bw.newLine();
            }
            System.out.println("Updated records written to updated_students.csv");
        } catch (IOException e) {
            System.out.println("Could not write file: " + e.getMessage());
        }
    }
}
