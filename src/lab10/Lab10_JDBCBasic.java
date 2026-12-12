package lab10;

import java.sql.*;

public class Lab10_JDBCBasic {
    // Change these 3 lines according to your MySQL setup
    static final String URL = "jdbc:mysql://localhost:3306/college";
    static final String USER = "root";
    static final String PASSWORD = "root";

    public static void main(String[] args) {
        // try-with-resources closes Connection, Statement and ResultSet automatically
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement st = con.createStatement()) {

            System.out.println("Connected to database");

            st.executeUpdate("CREATE TABLE IF NOT EXISTS Student("
                    + "id INT PRIMARY KEY, name VARCHAR(50), course VARCHAR(50), marks DOUBLE)");
            st.executeUpdate("DELETE FROM Student"); // so the program can be run again

            st.executeUpdate("INSERT INTO Student VALUES (1, 'Anu', 'CSE', 78.5)");
            st.executeUpdate("INSERT INTO Student VALUES (2, 'Ravi', 'AIML', 85)");
            st.executeUpdate("INSERT INTO Student VALUES (3, 'Simran', 'CSE', 66)");
            System.out.println("3 records inserted");

            try (ResultSet rs = st.executeQuery("SELECT * FROM Student")) {
                System.out.println("ID\tName\tCourse\tMarks");
                while (rs.next()) {
                    System.out.println(rs.getInt("id") + "\t" + rs.getString("name") + "\t"
                            + rs.getString("course") + "\t" + rs.getDouble("marks"));
                }
            }
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}
