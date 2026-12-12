package lab14;

import java.sql.*;
import java.util.ArrayList;

// Java class representing one row of the table
class StudentRecord {
    int id;
    String name;
    String course;
    double marks;

    StudentRecord(int id, String name, String course, double marks) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.marks = marks;
    }

    public String toString() {
        return id + " | " + name + " | " + course + " | " + marks;
    }
}

public class Lab14_ResultSetMapping {
    static final String URL = "jdbc:mysql://localhost:3306/college";
    static final String USER = "root";
    static final String PASSWORD = "root";

    public static void main(String[] args) {
        ArrayList<StudentRecord> students = new ArrayList<>();

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement st = con.createStatement()) {

            st.executeUpdate("CREATE TABLE IF NOT EXISTS Student("
                    + "id INT PRIMARY KEY, name VARCHAR(50), course VARCHAR(50), marks DOUBLE)");
            st.executeUpdate("DELETE FROM Student");
            st.executeUpdate("INSERT INTO Student VALUES (1, 'Anu', 'CSE', 78.5)");
            st.executeUpdate("INSERT INTO Student VALUES (2, 'Ravi', 'AIML', 85)");
            st.executeUpdate("INSERT INTO Student VALUES (3, 'Simran', 'CSE', 66)");

            try (ResultSet rs = st.executeQuery("SELECT id, name, course, marks FROM Student")) {
                while (rs.next()) {
                    int id = rs.getInt("id");
                    String name = rs.getString("name");
                    String course = rs.getString("course");
                    double marks = rs.getDouble("marks");

                    // one object for every row
                    students.add(new StudentRecord(id, name, course, marks));
                }
            }
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }

        System.out.println("Students stored in ArrayList: " + students.size());
        for (StudentRecord s : students) {
            System.out.println(s);
        }
    }
}
