package Exercise33;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class TransactionDemo {

    private static final String DB_URL = "jdbc:mysql://localhost:3306/bank_db";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "password";

    public static void main(String[] args) {
        // transfer funds between two accounts
        String fromAccount = "ACC1001";
        String toAccount = "ACC1002";
        double transferAmount = 500.00;

        Connection conn = null;
        try {
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);

            // disable auto-commit to manage transaction manually
            conn.setAutoCommit(false);

            System.out.println("Starting fund transfer...");

            // step 1: deduct from source account
            String debitSQL = "UPDATE accounts SET balance = balance - ? WHERE account_no = ? AND balance >= ?";
            try (PreparedStatement debitStmt = conn.prepareStatement(debitSQL)) {
                debitStmt.setDouble(1, transferAmount);
                debitStmt.setString(2, fromAccount);
                debitStmt.setDouble(3, transferAmount);

                int debited = debitStmt.executeUpdate();
                if (debited == 0) {
                    throw new SQLException("Insufficient balance or invalid account: " + fromAccount);
                }
                System.out.println("Debited " + transferAmount + " from " + fromAccount);
            }

            // step 2: credit to destination account
            String creditSQL = "UPDATE accounts SET balance = balance + ? WHERE account_no = ?";
            try (PreparedStatement creditStmt = conn.prepareStatement(creditSQL)) {
                creditStmt.setDouble(1, transferAmount);
                creditStmt.setString(2, toAccount);

                int credited = creditStmt.executeUpdate();
                if (credited == 0) {
                    throw new SQLException("Invalid destination account: " + toAccount);
                }
                System.out.println("Credited " + transferAmount + " to " + toAccount);
            }

            // if everything succeeded, commit the transaction
            conn.commit();
            System.out.println("Transaction committed successfully!");

        } catch (SQLException ex) {
            System.err.println("Transaction failed: " + ex.getMessage());
            // roll back the transaction on any error
            if (conn != null) {
                try {
                    conn.rollback();
                    System.out.println("Transaction rolled back.");
                } catch (SQLException rbEx) {
                    System.err.println("Rollback failed: " + rbEx.getMessage());
                }
            }
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true); // restore default
                    conn.close();
                    System.out.println("Connection closed.");
                } catch (SQLException ex) {
                    System.err.println("Close error: " + ex.getMessage());
                }
            }
        }
    }
}
