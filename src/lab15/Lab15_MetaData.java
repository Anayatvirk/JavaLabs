package lab15;

import java.sql.*;

public class Lab15_MetaData {
    static final String URL = "jdbc:mysql://localhost:3306/college";
    static final String USER = "root";
    static final String PASSWORD = "root";

    public static void main(String[] args) {
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement st = con.createStatement()) {

            st.executeUpdate("CREATE TABLE IF NOT EXISTS Student("
                    + "id INT PRIMARY KEY, name VARCHAR(50), course VARCHAR(50), marks DOUBLE)");

            // ---- ResultSetMetaData ----
            try (ResultSet rs = st.executeQuery("SELECT * FROM Student")) {
                ResultSetMetaData rsmd = rs.getMetaData();
                int count = rsmd.getColumnCount();

                System.out.println("Table name   : " + rsmd.getTableName(1));
                System.out.println("Column count : " + count);
                for (int i = 1; i <= count; i++) {
                    System.out.println("Column " + i + ": " + rsmd.getColumnName(i)
                            + "  (type: " + rsmd.getColumnTypeName(i) + ")");
                }
            }

            // ---- DatabaseMetaData ----
            DatabaseMetaData dbmd = con.getMetaData();
            System.out.println("\nDatabase product name : " + dbmd.getDatabaseProductName());
            System.out.println("Database version      : " + dbmd.getDatabaseProductVersion());
            System.out.println("JDBC driver name      : " + dbmd.getDriverName());
            System.out.println("JDBC driver version   : " + dbmd.getDriverVersion());

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}
