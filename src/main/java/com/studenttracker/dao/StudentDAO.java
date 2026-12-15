package com.studenttracker.dao;

import com.studenttracker.database.DatabaseConnection;
import com.studenttracker.exception.DatabaseOperationException;
import com.studenttracker.exception.DuplicateStudentException;
import com.studenttracker.exception.StudentNotFoundException;
import com.studenttracker.model.Student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object (DAO) for Student entity.
 * Demonstrates:
 * 1. CRUD operations (Create, Read, Update, Delete)
 * 2. PreparedStatement with parameterized queries to prevent SQL Injection
 * 3. Typed getters (getInt, getString) and Java object mapping
 * 4. Try-with-resources for automatic resource closing (Statement, ResultSet, Connection)
 */
public class StudentDAO {

    public Student save(Student student) throws DatabaseOperationException, DuplicateStudentException {
        String sql = "INSERT INTO students (roll_number, full_name, email, phone_number, course, semester, section) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setString(1, student.getRollNumber().trim());
            pstmt.setString(2, student.getFullName().trim());
            pstmt.setString(3, student.getEmail().trim());
            pstmt.setString(4, student.getPhoneNumber().trim());
            pstmt.setString(5, student.getCourse().trim());
            pstmt.setInt(6, student.getSemester());
            pstmt.setString(7, student.getSection().trim().toUpperCase());

            int affectedRows = pstmt.executeUpdate();
            if (affectedRows == 0) {
                throw new DatabaseOperationException("Creating student failed, no rows affected.");
            }

            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    student.setStudentId(generatedKeys.getInt(1));
                }
            }

            return student;
        } catch (SQLException e) {
            if (e.getErrorCode() == 1062 || e.getMessage().toLowerCase().contains("duplicate")) {
                throw new DuplicateStudentException(student.getRollNumber());
            }
            throw new DatabaseOperationException("Error saving student to database: " + e.getMessage(), e);
        }
    }

    public Student findById(int studentId) throws DatabaseOperationException, StudentNotFoundException {
        String sql = "SELECT * FROM students WHERE student_id = ?";

        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, studentId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapRowToStudent(rs);
                } else {
                    throw new StudentNotFoundException("Student ID: " + studentId);
                }
            }
        } catch (SQLException e) {
            throw new DatabaseOperationException("Error querying student by ID: " + e.getMessage(), e);
        }
    }

    public Student findByRollNumber(String rollNumber) throws DatabaseOperationException, StudentNotFoundException {
        String sql = "SELECT * FROM students WHERE roll_number = ?";

        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, rollNumber.trim());
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapRowToStudent(rs);
                } else {
                    throw new StudentNotFoundException("Roll Number: " + rollNumber);
                }
            }
        } catch (SQLException e) {
            throw new DatabaseOperationException("Error querying student by roll number: " + e.getMessage(), e);
        }
    }

    public List<Student> findAll() throws DatabaseOperationException {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM students ORDER BY roll_number ASC";

        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                list.add(mapRowToStudent(rs));
            }
            return list;
        } catch (SQLException e) {
            throw new DatabaseOperationException("Error fetching students: " + e.getMessage(), e);
        }
    }

    public List<Student> searchByNameOrRoll(String keyword) throws DatabaseOperationException {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM students WHERE full_name LIKE ? OR roll_number LIKE ? ORDER BY roll_number ASC";

        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            String pattern = "%" + keyword.trim() + "%";
            pstmt.setString(1, pattern);
            pstmt.setString(2, pattern);

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRowToStudent(rs));
                }
            }
            return list;
        } catch (SQLException e) {
            throw new DatabaseOperationException("Error searching students: " + e.getMessage(), e);
        }
    }

    public boolean update(Student student) throws DatabaseOperationException, StudentNotFoundException {
        String sql = "UPDATE students SET full_name = ?, email = ?, phone_number = ?, "
                   + "course = ?, semester = ?, section = ? WHERE student_id = ?";

        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, student.getFullName().trim());
            pstmt.setString(2, student.getEmail().trim());
            pstmt.setString(3, student.getPhoneNumber().trim());
            pstmt.setString(4, student.getCourse().trim());
            pstmt.setInt(5, student.getSemester());
            pstmt.setString(6, student.getSection().trim().toUpperCase());
            pstmt.setInt(7, student.getStudentId());

            int updated = pstmt.executeUpdate();
            if (updated == 0) {
                throw new StudentNotFoundException("ID: " + student.getStudentId());
            }
            return true;
        } catch (SQLException e) {
            throw new DatabaseOperationException("Error updating student: " + e.getMessage(), e);
        }
    }

    public boolean delete(int studentId) throws DatabaseOperationException, StudentNotFoundException {
        String sql = "DELETE FROM students WHERE student_id = ?";

        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, studentId);
            int deleted = pstmt.executeUpdate();
            if (deleted == 0) {
                throw new StudentNotFoundException("ID: " + studentId);
            }
            return true;
        } catch (SQLException e) {
            throw new DatabaseOperationException("Error deleting student: " + e.getMessage(), e);
        }
    }

    private Student mapRowToStudent(ResultSet rs) throws SQLException {
        return new Student(
                rs.getInt("student_id"),
                rs.getString("roll_number"),
                rs.getString("full_name"),
                rs.getString("email"),
                rs.getString("phone_number"),
                rs.getString("course"),
                rs.getInt("semester"),
                rs.getString("section")
        );
    }
}
