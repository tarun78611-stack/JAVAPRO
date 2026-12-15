package com.studenttracker.service;

import com.studenttracker.dao.AttendanceDAO;
import com.studenttracker.exception.DatabaseOperationException;
import com.studenttracker.exception.ValidationException;
import com.studenttracker.model.Attendance;

import java.util.Map;

/**
 * Service managing student attendance records and threshold checks.
 */
public class AttendanceService {

    private final AttendanceDAO attendanceDAO;
    private double attendanceThreshold = 75.0; // Default academic standard threshold

    public AttendanceService() {
        this.attendanceDAO = new AttendanceDAO();
    }

    public boolean recordAttendance(int studentId, int totalClasses, int attendedClasses)
            throws ValidationException, DatabaseOperationException {

        if (totalClasses < 0 || attendedClasses < 0) {
            throw new ValidationException("Attendance", "Classes count cannot be negative.");
        }
        if (attendedClasses > totalClasses) {
            throw new ValidationException("Attendance", "Attended classes (" + attendedClasses 
                    + ") cannot exceed total classes (" + totalClasses + ").");
        }

        Attendance attendance = new Attendance(studentId, totalClasses, attendedClasses);
        return attendanceDAO.saveOrUpdate(attendance);
    }

    public Attendance getAttendanceForStudent(int studentId) throws DatabaseOperationException {
        return attendanceDAO.findByStudentId(studentId);
    }

    public Map<Integer, Attendance> getAllAttendance() throws DatabaseOperationException {
        return attendanceDAO.getAllAttendance();
    }

    public double getAttendanceThreshold() {
        return attendanceThreshold;
    }

    public void setAttendanceThreshold(double threshold) {
        if (threshold >= 0 && threshold <= 100) {
            this.attendanceThreshold = threshold;
        }
    }

    public boolean isEligible(Attendance att) {
        return att != null && att.getAttendancePercentage() >= attendanceThreshold;
    }
}
