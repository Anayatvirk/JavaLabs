package lab12;

import java.sql.*;

public class Lab12_PreparedStatement {
    static final String URL = "jdbc:mysql://localhost:3306/college";
    static final String USER = "root";
    static final String PASSWORD = "root";

    public static void main(String[] args) {
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement st = con.createStatement()) {

            st.executeUpdate("CREATE TABLE IF NOT EXISTS Student("
                    + "id INT PRIMARY KEY, name VARCHAR(50), course VARCHAR(50), marks DOUBLE)");
            st.executeUpdate("DELETE FROM Student");

            // ---- INSERT using ? placeholders ----
            String insertSql = "INSERT INTO Student VALUES (?, ?, ?, ?)";
            try (PreparedStatement ps = con.prepareStatement(insertSql)) {
                ps.setInt(1, 1);
                ps.setString(2, "Anu");
                ps.setString(3, "CSE");
                ps.setDouble(4, 78.5);
                ps.executeUpdate();

                ps.setInt(1, 2);
                ps.setString(2, "Ravi");
                ps.setString(3, "AIML");
                ps.setDouble(4, 85);
                ps.executeUpdate();
            }
            System.out.println("Records inserted using PreparedStatement");

            // ---- SEARCH ----
            String searchSql = "SELECT * FROM Student WHERE id = ?";
            try (PreparedStatement ps = con.prepareStatement(searchSql)) {
                ps.setInt(1, 2);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        System.out.println("Found: " + rs.getInt("id") + " " + rs.getString("name")
                                + " " + rs.getString("course") + " " + rs.getDouble("marks"));
                    }
                }
            }

            // ---- UPDATE ----
            String updateSql = "UPDATE Student SET marks = ? WHERE id = ?";
            try (PreparedStatement ps = con.prepareStatement(updateSql)) {
                ps.setDouble(1, 92.0);
                ps.setInt(2, 1);
                int rows = ps.executeUpdate();
                System.out.println("Updated rows: " + rows);
            }

            // ---- Comparison with string concatenation ----
            String name = "Ravi";
            String badSql = "SELECT * FROM Student WHERE name = '" + name + "'";
            System.out.println("\nConcatenated SQL : " + badSql);
            System.out.println("If name = \"x' OR '1'='1\" the SQL becomes:");
            String evil = "x' OR '1'='1";
            System.out.println("SELECT * FROM Student WHERE name = '" + evil + "'  -> returns ALL rows (SQL injection!)");
            System.out.println("PreparedStatement treats the input only as data, so it is safe.");
            System.out.println("It is also faster for repeated use because the SQL is precompiled.");

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}
