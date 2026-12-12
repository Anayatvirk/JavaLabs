package lab11;

import java.sql.*;
import java.util.Scanner;

public class Lab11_ExecuteQueryUpdate {
    static final String URL = "jdbc:mysql://localhost:3306/college";
    static final String USER = "root";
    static final String PASSWORD = "root";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement st = con.createStatement()) {

            st.executeUpdate("CREATE TABLE IF NOT EXISTS Student("
                    + "id INT PRIMARY KEY, name VARCHAR(50), course VARCHAR(50), marks DOUBLE)");

            // ---- INSERT ----
            System.out.print("Enter id: ");
            int id = sc.nextInt();
            System.out.print("Enter name: ");
            String name = sc.next();
            System.out.print("Enter course: ");
            String course = sc.next();
            System.out.print("Enter marks: ");
            double marks = sc.nextDouble();

            int rows = st.executeUpdate("INSERT INTO Student VALUES (" + id + ", '" + name + "', '"
                    + course + "', " + marks + ")");
            System.out.println("INSERT done. Rows affected: " + rows);

            // ---- UPDATE ----
            System.out.print("Enter new marks for id " + id + ": ");
            double newMarks = sc.nextDouble();
            rows = st.executeUpdate("UPDATE Student SET marks = " + newMarks + " WHERE id = " + id);
            System.out.println("UPDATE done. Rows affected: " + rows);

            // ---- SELECT ----
            showAll(st);

            // ---- DELETE ----
            System.out.print("Enter id to delete: ");
            int delId = sc.nextInt();
            rows = st.executeUpdate("DELETE FROM Student WHERE id = " + delId);
            System.out.println("DELETE done. Rows affected: " + rows);

            showAll(st);

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    static void showAll(Statement st) throws SQLException {
        try (ResultSet rs = st.executeQuery("SELECT * FROM Student")) {
            System.out.println("--- Student Records ---");
            while (rs.next()) {
                System.out.println(rs.getInt(1) + " " + rs.getString(2) + " "
                        + rs.getString(3) + " " + rs.getDouble(4));
            }
        }
    }
}
