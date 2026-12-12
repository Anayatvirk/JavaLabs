package lab13;

import java.sql.*;
import java.util.Scanner;

public class Lab13_MenuCRUD {
    static final String URL = "jdbc:mysql://localhost:3306/college";
    static final String USER = "root";
    static final String PASSWORD = "root";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {

            try (Statement st = con.createStatement()) {
                st.executeUpdate("CREATE TABLE IF NOT EXISTS Student("
                        + "id INT PRIMARY KEY, name VARCHAR(50), course VARCHAR(50), marks DOUBLE)");
            }

            int choice;
            do {
                System.out.println("\n1-Add  2-Display All  3-Search by ID  4-Update  5-Delete  6-Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        add(con, sc);
                        break;
                    case 2:
                        displayAll(con);
                        break;
                    case 3:
                        searchById(con, sc);
                        break;
                    case 4:
                        update(con, sc);
                        break;
                    case 5:
                        delete(con, sc);
                        break;
                    case 6:
                        System.out.println("Bye!");
                        break;
                    default:
                        System.out.println("Invalid choice");
                }
            } while (choice != 6);

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    static void add(Connection con, Scanner sc) throws SQLException {
        System.out.print("Enter id: ");
        int id = sc.nextInt();
        System.out.print("Enter name: ");
        String name = sc.next();
        System.out.print("Enter course: ");
        String course = sc.next();
        System.out.print("Enter marks: ");
        double marks = sc.nextDouble();

        try (PreparedStatement ps = con.prepareStatement("INSERT INTO Student VALUES (?, ?, ?, ?)")) {
            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, course);
            ps.setDouble(4, marks);
            ps.executeUpdate();
            System.out.println("Record added");
        } catch (SQLException e) {
            System.out.println("Could not add record: " + e.getMessage());
        }
    }

    static void displayAll(Connection con) throws SQLException {
        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM Student")) {
            System.out.println("ID\tName\tCourse\tMarks");
            while (rs.next()) {
                System.out.println(rs.getInt(1) + "\t" + rs.getString(2) + "\t"
                        + rs.getString(3) + "\t" + rs.getDouble(4));
            }
        }
    }

    static void searchById(Connection con, Scanner sc) throws SQLException {
        System.out.print("Enter id to search: ");
        int id = sc.nextInt();
        try (PreparedStatement ps = con.prepareStatement("SELECT * FROM Student WHERE id = ?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    System.out.println(rs.getInt(1) + " " + rs.getString(2) + " "
                            + rs.getString(3) + " " + rs.getDouble(4));
                } else {
                    System.out.println("No student found with id " + id);
                }
            }
        }
    }

    static void update(Connection con, Scanner sc) throws SQLException {
        System.out.print("Enter id to update: ");
        int id = sc.nextInt();
        System.out.print("Enter new marks: ");
        double marks = sc.nextDouble();
        try (PreparedStatement ps = con.prepareStatement("UPDATE Student SET marks = ? WHERE id = ?")) {
            ps.setDouble(1, marks);
            ps.setInt(2, id);
            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "Record updated" : "No student found with id " + id);
        }
    }

    static void delete(Connection con, Scanner sc) throws SQLException {
        System.out.print("Enter id to delete: ");
        int id = sc.nextInt();
        try (PreparedStatement ps = con.prepareStatement("DELETE FROM Student WHERE id = ?")) {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "Record deleted" : "No student found with id " + id);
        }
    }
}
