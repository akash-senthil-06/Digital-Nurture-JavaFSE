package Exercise31;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBCConnectionDemo {

    // connection details - adjust for your database
    // For MySQL: com.mysql.cj.jdbc.Driver
    // For PostgreSQL: org.postgresql.Driver
    // For Oracle: oracle.jdbc.OracleDriver
    private static final String DB_URL = "jdbc:mysql://localhost:3306/school_db";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "password";

    // JDBC driver class name
    // private static final String DRIVER_CLASS = "com.mysql.cj.jdbc.Driver";

    public static void main(String[] args) {
        System.out.println("Attempting database connection...");

        // try-with-resources ensures Connection, Statement, ResultSet are closed
        String query = "SELECT id, name, grade FROM students";

        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            System.out.println("Connected to database successfully!");

            // process the result set
            while (rs.next()) {
                int studentId = rs.getInt("id");
                String studentName = rs.getString("name");
                String studentGrade = rs.getString("grade");

                System.out.printf("ID: %d | Name: %s | Grade: %s%n",
                        studentId, studentName, studentGrade);
            }

        } catch (SQLException ex) {
            System.err.println("Database error occurred:");
            System.err.println("  Message: " + ex.getMessage());
            System.err.println("  Error code: " + ex.getErrorCode());
            System.err.println("  SQL state: " + ex.getSQLState());
        }

        System.out.println("-- JDBC Demo finished --");
    }
}
