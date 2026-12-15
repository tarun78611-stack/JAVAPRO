package com.studenttracker.service;

import com.studenttracker.dao.AttendanceDAO;
import com.studenttracker.dao.MarksDAO;
import com.studenttracker.dao.StudentDAO;
import com.studenttracker.exception.DatabaseOperationException;
import com.studenttracker.exception.StudentNotFoundException;
import com.studenttracker.model.Attendance;
import com.studenttracker.model.Marks;
import com.studenttracker.model.PerformanceReport;
import com.studenttracker.model.Student;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Service providing high-level academic performance calculations, rankings,
 * and comprehensive Stream API / Lambda demonstrations.
 */
public class PerformanceService {

    private final StudentDAO studentDAO;
    private final MarksDAO marksDAO;
    private final AttendanceDAO attendanceDAO;

    public PerformanceService() {
        this.studentDAO = new StudentDAO();
        this.marksDAO = new MarksDAO();
        this.attendanceDAO = new AttendanceDAO();
    }

    /**
     * Generates a complete PerformanceReport for a single student.
     */
    public PerformanceReport generateStudentReport(int studentId) 
            throws DatabaseOperationException, StudentNotFoundException {
        Student student = studentDAO.findById(studentId);
        List<Marks> marks = marksDAO.getMarksByStudentId(studentId);
        Attendance attendance = attendanceDAO.findByStudentId(studentId);

        PerformanceReport report = new PerformanceReport(student);
        report.setMarksList(marks);
        report.setAttendance(attendance);
        report.recalculate();
        return report;
    }

    /**
     * Generates PerformanceReports for all students, sorted and assigned class ranks.
     * Demonstrates Collections.sort() and Comparable implementation.
     */
    public List<PerformanceReport> generateAllReports() throws DatabaseOperationException {
        List<Student> students = studentDAO.findAll();
        Map<Integer, Attendance> attendanceMap = attendanceDAO.getAllAttendance();

        List<PerformanceReport> reports = new ArrayList<>();
        for (Student s : students) {
            List<Marks> marks = marksDAO.getMarksByStudentId(s.getStudentId());
            Attendance att = attendanceMap.getOrDefault(s.getStudentId(), new Attendance(s.getStudentId(), 0, 0));

            PerformanceReport rep = new PerformanceReport(s);
            rep.setMarksList(marks);
            rep.setAttendance(att);
            rep.recalculate();
            reports.add(rep);
        }

        // Sort descending by percentage using natural Comparable
        Collections.sort(reports);

        // Assign ranks (handling ties properly)
        int rank = 1;
        for (int i = 0; i < reports.size(); i++) {
            if (i > 0 && Double.compare(reports.get(i).getOverallPercentage(), reports.get(i - 1).getOverallPercentage()) == 0) {
                // Tie: share same rank
                reports.get(i).setClassRank(reports.get(i - 1).getClassRank());
            } else {
                reports.get(i).setClassRank(rank);
            }
            rank++;
        }

        return reports;
    }

    /**
     * Returns top N students by academic percentage.
     * Demonstrates Stream API: sorted(), limit(), collect().
     */
    public List<PerformanceReport> getTopPerformers(int limit) throws DatabaseOperationException {
        return generateAllReports().stream()
                .filter(r -> !r.getMarksList().isEmpty()) // Only students with recorded marks
                .sorted(Comparator.comparingDouble(PerformanceReport::getOverallPercentage).reversed())
                .limit(limit)
                .collect(Collectors.toList());
    }

    /**
     * Filters students scoring above a specified percentage threshold.
     * Demonstrates Stream API: filter(), collect().
     */
    public List<PerformanceReport> getStudentsAbovePercentage(double threshold) throws DatabaseOperationException {
        return generateAllReports().stream()
                .filter(r -> r.getOverallPercentage() >= threshold)
                .collect(Collectors.toList());
    }

    /**
     * Identifies students with attendance below a specified threshold.
     * Demonstrates Stream API: filter(), map(), sorted().
     */
    public List<PerformanceReport> getAttendanceShortageStudents(double threshold) throws DatabaseOperationException {
        return generateAllReports().stream()
                .filter(r -> r.getAttendance().getAttendancePercentage() < threshold)
                .sorted(Comparator.comparingDouble(r -> r.getAttendance().getAttendancePercentage()))
                .collect(Collectors.toList());
    }

    /**
     * Computes overall class statistics: average marks, highest, lowest.
     */
    public Map<String, Object> getClassStatistics() throws DatabaseOperationException {
        List<PerformanceReport> reports = generateAllReports();
        Map<String, Object> stats = new LinkedHashMap<>();

        if (reports.isEmpty()) {
            stats.put("totalStudents", 0);
            stats.put("classAveragePercentage", 0.0);
            stats.put("highestPercentage", 0.0);
            stats.put("lowestPercentage", 0.0);
            stats.put("passCount", 0);
            stats.put("failCount", 0);
            return stats;
        }

        List<PerformanceReport> evaluated = reports.stream()
                .filter(r -> !r.getMarksList().isEmpty())
                .collect(Collectors.toList());

        double avg = evaluated.stream().mapToDouble(PerformanceReport::getOverallPercentage).average().orElse(0.0);
        double max = evaluated.stream().mapToDouble(PerformanceReport::getOverallPercentage).max().orElse(0.0);
        double min = evaluated.stream().mapToDouble(PerformanceReport::getOverallPercentage).min().orElse(0.0);
        long passed = evaluated.stream().filter(PerformanceReport::isPassedAllSubjects).count();
        long failed = evaluated.size() - passed;

        stats.put("totalStudents", reports.size());
        stats.put("evaluatedStudents", evaluated.size());
        stats.put("classAveragePercentage", Math.round(avg * 100.0) / 100.0);
        stats.put("highestPercentage", max);
        stats.put("lowestPercentage", min);
        stats.put("passCount", passed);
        stats.put("failCount", failed);

        return stats;
    }
}
