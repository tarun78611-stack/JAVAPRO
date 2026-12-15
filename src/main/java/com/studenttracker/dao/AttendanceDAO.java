package com.studenttracker.dao;

import com.studenttracker.database.DatabaseConnection;
import com.studenttracker.exception.DatabaseOperationException;
import com.studenttracker.model.Attendance;

import java.sql.*;
import java.util.HashMap;
import java.util.Map;

/**
 * Data Access Object (DAO) for Attendance entity.
 */
public class AttendanceDAO {

    public boolean saveOrUpdate(Attendance attendance) throws DatabaseOperationException {
        String sql = "INSERT INTO attendance (student_id, total_classes, attended_classes, attendance_percentage) "
                   + "VALUES (?, ?, ?, ?) "
                   + "ON DUPLICATE KEY UPDATE total_classes = VALUES(total_classes), "
                   + "attended_classes = VALUES(attended_classes), "
                   + "attendance_percentage = VALUES(attendance_percentage)";

        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            attendance.recalculatePercentage();
            pstmt.setInt(1, attendance.getStudentId());
            pstmt.setInt(2, attendance.getTotalClasses());
            pstmt.setInt(3, attendance.getAttendedClasses());
            pstmt.setDouble(4, attendance.getAttendancePercentage());

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new DatabaseOperationException("Error updating attendance: " + e.getMessage(), e);
        }
    }

    public Attendance findByStudentId(int studentId) throws DatabaseOperationException {
        String sql = "SELECT * FROM attendance WHERE student_id = ?";

        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, studentId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Attendance att = new Attendance(
                            rs.getInt("attendance_id"),
                            rs.getInt("student_id"),
                            rs.getInt("total_classes"),
                            rs.getInt("attended_classes")
                    );
                    att.setAttendancePercentage(rs.getDouble("attendance_percentage"));
                    Timestamp ts = rs.getTimestamp("last_updated");
                    if (ts != null) {
                        att.setLastUpdated(ts.toLocalDateTime());
                    }
                    return att;
                }
                // If not found, return default 0 attendance
                return new Attendance(studentId, 0, 0);
            }
        } catch (SQLException e) {
            throw new DatabaseOperationException("Error fetching attendance for student: " + e.getMessage(), e);
        }
    }

    public Map<Integer, Attendance> getAllAttendance() throws DatabaseOperationException {
        Map<Integer, Attendance> map = new HashMap<>();
        String sql = "SELECT * FROM attendance";

        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                int studentId = rs.getInt("student_id");
                Attendance att = new Attendance(
                        rs.getInt("attendance_id"),
                        studentId,
                        rs.getInt("total_classes"),
                        rs.getInt("attended_classes")
                );
                att.setAttendancePercentage(rs.getDouble("attendance_percentage"));
                map.put(studentId, att);
            }
            return map;
        } catch (SQLException e) {
            throw new DatabaseOperationException("Error fetching all attendance: " + e.getMessage(), e);
        }
    }
}
