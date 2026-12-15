package com.studenttracker.dao;

import com.studenttracker.database.DatabaseConnection;
import com.studenttracker.exception.DatabaseOperationException;
import com.studenttracker.model.Subject;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object (DAO) for Subject entity and Student-Subject enrollments.
 */
public class SubjectDAO {

    public Subject save(Subject subject) throws DatabaseOperationException {
        String sql = "INSERT INTO subjects (subject_code, subject_name, max_marks, pass_marks, credits) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setString(1, subject.getSubjectCode().trim().toUpperCase());
            pstmt.setString(2, subject.getSubjectName().trim());
            pstmt.setDouble(3, subject.getMaxMarks());
            pstmt.setDouble(4, subject.getPassMarks());
            pstmt.setInt(5, subject.getCredits());

            pstmt.executeUpdate();
            try (ResultSet keys = pstmt.getGeneratedKeys()) {
                if (keys.next()) {
                    subject.setSubjectId(keys.getInt(1));
                }
            }
            return subject;
        } catch (SQLException e) {
            throw new DatabaseOperationException("Error saving subject: " + e.getMessage(), e);
        }
    }

    public Subject findById(int subjectId) throws DatabaseOperationException {
        String sql = "SELECT * FROM subjects WHERE subject_id = ?";

        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, subjectId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapRowToSubject(rs);
                }
                return null;
            }
        } catch (SQLException e) {
            throw new DatabaseOperationException("Error fetching subject by ID: " + e.getMessage(), e);
        }
    }

    public Subject findByCode(String code) throws DatabaseOperationException {
        String sql = "SELECT * FROM subjects WHERE subject_code = ?";

        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, code.trim().toUpperCase());
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapRowToSubject(rs);
                }
                return null;
            }
        } catch (SQLException e) {
            throw new DatabaseOperationException("Error fetching subject by code: " + e.getMessage(), e);
        }
    }

    public List<Subject> findAll() throws DatabaseOperationException {
        List<Subject> list = new ArrayList<>();
        String sql = "SELECT * FROM subjects ORDER BY subject_code ASC";

        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                list.add(mapRowToSubject(rs));
            }
            return list;
        } catch (SQLException e) {
            throw new DatabaseOperationException("Error fetching all subjects: " + e.getMessage(), e);
        }
    }

    public boolean update(Subject subject) throws DatabaseOperationException {
        String sql = "UPDATE subjects SET subject_name = ?, max_marks = ?, pass_marks = ?, credits = ? WHERE subject_id = ?";

        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, subject.getSubjectName().trim());
            pstmt.setDouble(2, subject.getMaxMarks());
            pstmt.setDouble(3, subject.getPassMarks());
            pstmt.setInt(4, subject.getCredits());
            pstmt.setInt(5, subject.getSubjectId());

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new DatabaseOperationException("Error updating subject: " + e.getMessage(), e);
        }
    }

    public boolean delete(int subjectId) throws DatabaseOperationException {
        String sql = "DELETE FROM subjects WHERE subject_id = ?";

        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, subjectId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new DatabaseOperationException("Error deleting subject: " + e.getMessage(), e);
        }
    }

    public boolean assignSubjectToStudent(int studentId, int subjectId) throws DatabaseOperationException {
        String sql = "INSERT IGNORE INTO student_subjects (student_id, subject_id) VALUES (?, ?)";

        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, studentId);
            pstmt.setInt(2, subjectId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new DatabaseOperationException("Error assigning subject: " + e.getMessage(), e);
        }
    }

    public List<Subject> getSubjectsForStudent(int studentId) throws DatabaseOperationException {
        List<Subject> list = new ArrayList<>();
        String sql = "SELECT s.* FROM subjects s INNER JOIN student_subjects ss "
                   + "ON s.subject_id = ss.subject_id WHERE ss.student_id = ? ORDER BY s.subject_code";

        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, studentId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRowToSubject(rs));
                }
            }
            return list;
        } catch (SQLException e) {
            throw new DatabaseOperationException("Error fetching subjects for student: " + e.getMessage(), e);
        }
    }

    private Subject mapRowToSubject(ResultSet rs) throws SQLException {
        return new Subject(
                rs.getInt("subject_id"),
                rs.getString("subject_code"),
                rs.getString("subject_name"),
                rs.getDouble("max_marks"),
                rs.getDouble("pass_marks"),
                rs.getInt("credits")
        );
    }
}
