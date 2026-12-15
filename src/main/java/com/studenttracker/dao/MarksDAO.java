package com.studenttracker.dao;

import com.studenttracker.database.DatabaseConnection;
import com.studenttracker.exception.DatabaseOperationException;
import com.studenttracker.model.Marks;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object (DAO) for Marks entity.
 * Demonstrates:
 * 1. UPSERT (INSERT ... ON DUPLICATE KEY UPDATE)
 * 2. JOIN queries for aggregating subject and marks data
 * 3. Typed getters and ResultSet parsing
 */
public class MarksDAO {

    public boolean saveOrUpdate(Marks marks) throws DatabaseOperationException {
        String sql = "INSERT INTO marks (student_id, subject_id, marks_obtained, grade, exam_date) "
                   + "VALUES (?, ?, ?, ?, ?) "
                   + "ON DUPLICATE KEY UPDATE marks_obtained = VALUES(marks_obtained), "
                   + "grade = VALUES(grade), exam_date = VALUES(exam_date)";

        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setInt(1, marks.getStudentId());
            pstmt.setInt(2, marks.getSubjectId());
            pstmt.setDouble(3, marks.getMarksObtained());
            pstmt.setString(4, marks.getGrade());
            pstmt.setDate(5, Date.valueOf(marks.getExamDate()));

            int affected = pstmt.executeUpdate();
            return affected > 0;
        } catch (SQLException e) {
            throw new DatabaseOperationException("Error saving/updating marks: " + e.getMessage(), e);
        }
    }

    public List<Marks> getMarksByStudentId(int studentId) throws DatabaseOperationException {
        List<Marks> list = new ArrayList<>();
        String sql = "SELECT m.*, s.subject_code, s.subject_name, s.max_marks, s.pass_marks "
                   + "FROM marks m INNER JOIN subjects s ON m.subject_id = s.subject_id "
                   + "WHERE m.student_id = ? ORDER BY s.subject_code";

        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, studentId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Marks marks = new Marks(
                            rs.getInt("mark_id"),
                            rs.getInt("student_id"),
                            rs.getInt("subject_id"),
                            rs.getDouble("marks_obtained"),
                            rs.getString("grade"),
                            rs.getDate("exam_date").toLocalDate()
                    );
                    marks.setSubjectCode(rs.getString("subject_code"));
                    marks.setSubjectName(rs.getString("subject_name"));
                    marks.setMaxMarks(rs.getDouble("max_marks"));
                    marks.setPassMarks(rs.getDouble("pass_marks"));
                    list.add(marks);
                }
            }
            return list;
        } catch (SQLException e) {
            throw new DatabaseOperationException("Error fetching marks for student: " + e.getMessage(), e);
        }
    }

    public Marks findByStudentAndSubject(int studentId, int subjectId) throws DatabaseOperationException {
        String sql = "SELECT m.*, s.subject_code, s.subject_name, s.max_marks, s.pass_marks "
                   + "FROM marks m INNER JOIN subjects s ON m.subject_id = s.subject_id "
                   + "WHERE m.student_id = ? AND m.subject_id = ?";

        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, studentId);
            pstmt.setInt(2, subjectId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Marks marks = new Marks(
                            rs.getInt("mark_id"),
                            rs.getInt("student_id"),
                            rs.getInt("subject_id"),
                            rs.getDouble("marks_obtained"),
                            rs.getString("grade"),
                            rs.getDate("exam_date").toLocalDate()
                    );
                    marks.setSubjectCode(rs.getString("subject_code"));
                    marks.setSubjectName(rs.getString("subject_name"));
                    marks.setMaxMarks(rs.getDouble("max_marks"));
                    marks.setPassMarks(rs.getDouble("pass_marks"));
                    return marks;
                }
                return null;
            }
        } catch (SQLException e) {
            throw new DatabaseOperationException("Error querying student subject marks: " + e.getMessage(), e);
        }
    }

    public boolean deleteMarks(int studentId, int subjectId) throws DatabaseOperationException {
        String sql = "DELETE FROM marks WHERE student_id = ? AND subject_id = ?";

        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, studentId);
            pstmt.setInt(2, subjectId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new DatabaseOperationException("Error deleting marks: " + e.getMessage(), e);
        }
    }
}
