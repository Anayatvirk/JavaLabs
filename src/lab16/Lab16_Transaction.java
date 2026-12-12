package lab16;

import java.sql.*;

public class Lab16_Transaction {
    static final String URL = "jdbc:mysql://localhost:3306/college";
    static final String USER = "root";
    static final String PASSWORD = "root";

    public static void main(String[] args) {
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement st = con.createStatement()) {

            // setup: Account table with two accounts
            st.executeUpdate("CREATE TABLE IF NOT EXISTS Account(accNo INT PRIMARY KEY, balance DOUBLE)");
            st.executeUpdate("DELETE FROM Account");
            st.executeUpdate("INSERT INTO Account VALUES (1, 5000)");
            st.executeUpdate("INSERT INTO Account VALUES (2, 3000)");

            showBalances(con);

            // Transfer 1000 from account 1 to account 2 (should succeed)
            transfer(con, 1, 2, 1000);
            showBalances(con);

            // Transfer to a non-existing account 99 (should fail and rollback)
            transfer(con, 1, 99, 500);
            showBalances(con);

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    static void transfer(Connection con, int from, int to, double amount) {
        System.out.println("\nTransferring " + amount + " from " + from + " to " + to);
        try {
            con.setAutoCommit(false); // start transaction

            try (PreparedStatement debit = con.prepareStatement(
                    "UPDATE Account SET balance = balance - ? WHERE accNo = ?");
                 PreparedStatement credit = con.prepareStatement(
                    "UPDATE Account SET balance = balance + ? WHERE accNo = ?")) {

                debit.setDouble(1, amount);
                debit.setInt(2, from);
                debit.executeUpdate();

                credit.setDouble(1, amount);
                credit.setInt(2, to);
                int rows = credit.executeUpdate();

                if (rows == 0) {
                    // no such account: raise an SQLException on purpose
                    throw new SQLException("Destination account not found", "02000", 1001);
                }

                con.commit();   // both steps successful
                System.out.println("Transaction committed");
            }
        } catch (SQLException e) {
            System.out.println("Transaction failed!");
            System.out.println("SQL State     : " + e.getSQLState());
            System.out.println("Error Code    : " + e.getErrorCode());
            System.out.println("Error Message : " + e.getMessage());
            try {
                con.rollback(); // undo both steps
                System.out.println("Transaction rolled back");
            } catch (SQLException ex) {
                System.out.println("Rollback failed: " + ex.getMessage());
            }
        } finally {
            try {
                con.setAutoCommit(true);
            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    static void showBalances(Connection con) throws SQLException {
        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM Account")) {
            System.out.println("--- Balances ---");
            while (rs.next()) {
                System.out.println("Account " + rs.getInt(1) + " : " + rs.getDouble(2));
            }
        }
    }
}
