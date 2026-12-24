package Problem4JDBC.src;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    // Add
    void addStudent(Student s) throws SQLException {
        String sql = "INSERT INTO students (full_name, email, phone, age, course_id) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, s.fullName);
            ps.setString(2, s.email);
            ps.setString(3, s.phone);
            ps.setInt(4, s.age);
            ps.setInt(5, s.courseId);
            ps.executeUpdate();
        }
    }

    // List
    List<Student> getAllStudents() throws SQLException {
        List<Student> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM students");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(toStudent(rs));
            }
        }
        return list;
    }

    // Search
    Student findById(int id) throws SQLException {
        String sql = "SELECT * FROM students WHERE student_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return toStudent(rs);
                return null;                       // not found
            }
        }
    }

    // Update
    boolean updateStudent(Student s) throws SQLException {
        String sql = "UPDATE students SET full_name=?, email=?, phone=?, age=?, course_id=? WHERE student_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, s.fullName);
            ps.setString(2, s.email);
            ps.setString(3, s.phone);
            ps.setInt(4, s.age);
            ps.setInt(5, s.courseId);
            ps.setInt(6, s.studentId);
            return ps.executeUpdate() > 0;
        }
    }

    // Delete
    boolean deleteStudent(int id) throws SQLException {
        String sql = "DELETE FROM students WHERE student_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    // row to object
    private Student toStudent(ResultSet rs) throws SQLException {
        return new Student(rs.getInt("student_id"), rs.getString("full_name"),
                rs.getString("email"), rs.getString("phone"),
                rs.getInt("age"), rs.getInt("course_id"));
    }
}