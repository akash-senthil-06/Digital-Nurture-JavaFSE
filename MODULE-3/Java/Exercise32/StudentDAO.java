package Exercise32;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// Data Access Object for Student entity
// Provides CRUD operations: Create, Read, Update, Delete
public class StudentDAO {

    private static final String DB_URL = "jdbc:mysql://localhost:3306/school_db";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "password";

    // helper to get a connection
    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }

    // CREATE - insert a new student
    public boolean insertStudent(Student s) {
        String sql = "INSERT INTO students (roll_number, name, course, marks) VALUES (?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, s.getRollNumber());
            ps.setString(2, s.getName());
            ps.setString(3, s.getCourse());
            ps.setDouble(4, s.getMarks());

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (SQLException ex) {
            System.err.println("Insert failed: " + ex.getMessage());
            return false;
        }
    }

    // READ - get student by roll number
    public Student getStudent(int rollNo) {
        String sql = "SELECT * FROM students WHERE roll_number = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, rollNo);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Student s = new Student();
                s.setRollNumber(rs.getInt("roll_number"));
                s.setName(rs.getString("name"));
                s.setCourse(rs.getString("course"));
                s.setMarks(rs.getDouble("marks"));
                return s;
            }
        } catch (SQLException ex) {
            System.err.println("Fetch failed: " + ex.getMessage());
        }
        return null;
    }

    // READ - get all students
    public List<Student> getAllStudents() {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM students";
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Student s = new Student();
                s.setRollNumber(rs.getInt("roll_number"));
                s.setName(rs.getString("name"));
                s.setCourse(rs.getString("course"));
                s.setMarks(rs.getDouble("marks"));
                list.add(s);
            }
        } catch (SQLException ex) {
            System.err.println("Fetch all failed: " + ex.getMessage());
        }
        return list;
    }

    // UPDATE - update student marks
    public boolean updateMarks(int rollNo, double newMarks) {
        String sql = "UPDATE students SET marks = ? WHERE roll_number = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDouble(1, newMarks);
            ps.setInt(2, rollNo);

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (SQLException ex) {
            System.err.println("Update failed: " + ex.getMessage());
            return false;
        }
    }

    // DELETE - remove a student
    public boolean deleteStudent(int rollNo) {
        String sql = "DELETE FROM students WHERE roll_number = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, rollNo);

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (SQLException ex) {
            System.err.println("Delete failed: " + ex.getMessage());
            return false;
        }
    }
}
