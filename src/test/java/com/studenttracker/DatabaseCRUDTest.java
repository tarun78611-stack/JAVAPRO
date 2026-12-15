package com.studenttracker;

import com.studenttracker.dao.AttendanceDAO;
import com.studenttracker.dao.MarksDAO;
import com.studenttracker.dao.StudentDAO;
import com.studenttracker.dao.SubjectDAO;
import com.studenttracker.database.DatabaseConnection;
import com.studenttracker.database.DatabaseInitializer;
import com.studenttracker.model.Attendance;
import com.studenttracker.model.Marks;
import com.studenttracker.model.Student;
import com.studenttracker.model.Subject;

import java.util.List;

/**
 * Direct integration test verifying live MySQL CRUD operations:
 * INSERT, SELECT, UPDATE, DELETE on Students, Subjects, Marks, and Attendance.
 */
public class DatabaseCRUDTest {

    public static void main(String[] args) {
        System.out.println("==========================================================");
        System.out.println("       RUNNING LIVE MYSQL DATABASE CRUD TEST SUITE        ");
        System.out.println("==========================================================");

        if (!DatabaseConnection.isConnected()) {
            System.err.println("[ERROR] MySQL is not connected. Aborting CRUD tests.");
            System.exit(1);
        }

        try {
            // 1. Initialize schema
            System.out.println("[Step 1] Initializing schema and verifying tables...");
            DatabaseInitializer.initializeDatabase();

            StudentDAO studentDAO = new StudentDAO();
            SubjectDAO subjectDAO = new SubjectDAO();
            MarksDAO marksDAO = new MarksDAO();
            AttendanceDAO attendanceDAO = new AttendanceDAO();

            // 2. Test INSERT Student
            String testRoll = "TEST_ROLL_" + System.currentTimeMillis() % 10000;
            System.out.println("[Step 2] Testing INSERT: Creating student with roll " + testRoll + "...");
            Student newStudent = new Student(testRoll, "Test Automation Student", "test.auto@domain.com", 
                    "9876543210", "B.E. CSE", 3, "CSE-A");
            Student savedStudent = studentDAO.save(newStudent);
            int studentId = savedStudent.getStudentId();
            System.out.println("  -> Successfully INSERTED student with generated DB ID: " + studentId);

            // 3. Test SELECT Student
            System.out.println("[Step 3] Testing SELECT: Fetching student by ID and Roll Number...");
            Student fetched = studentDAO.findById(studentId);
            assert fetched.getRollNumber().equals(testRoll) : "Roll number mismatch!";
            Student fetchedByRoll = studentDAO.findByRollNumber(testRoll);
            assert fetchedByRoll.getStudentId() == studentId : "Student ID mismatch!";
            System.out.println("  -> Successfully SELECTED student: " + fetched.getFullName());

            // 4. Test UPDATE Student
            System.out.println("[Step 4] Testing UPDATE: Modifying student details...");
            fetched.setFullName("Updated Automation Student");
            fetched.setSection("CSE-B");
            boolean updated = studentDAO.update(fetched);
            assert updated : "Update failed!";
            Student reFetched = studentDAO.findById(studentId);
            assert reFetched.getFullName().equals("Updated Automation Student") : "Updated name mismatch!";
            System.out.println("  -> Successfully UPDATED student record.");

            // 5. Test Subjects & Marks operations
            System.out.println("[Step 5] Testing Subject & Marks operations...");
            List<Subject> subjects = subjectDAO.findAll();
            if (!subjects.isEmpty()) {
                Subject sub = subjects.get(0);
                subjectDAO.assignSubjectToStudent(studentId, sub.getSubjectId());
                Marks marks = new Marks(studentId, sub.getSubjectId(), 88.5, "A");
                marksDAO.saveOrUpdate(marks);
                List<Marks> studentMarks = marksDAO.getMarksByStudentId(studentId);
                assert !studentMarks.isEmpty() : "Marks entry was not saved!";
                System.out.println("  -> Successfully saved and verified Marks for subject: " + sub.getSubjectCode());
            }

            // 6. Test Attendance operations
            System.out.println("[Step 6] Testing Attendance operations...");
            Attendance att = new Attendance(studentId, 50, 46);
            attendanceDAO.saveOrUpdate(att);
            Attendance fetchedAtt = attendanceDAO.findByStudentId(studentId);
            assert fetchedAtt.getAttendedClasses() == 46 : "Attended classes count mismatch!";
            System.out.printf("  -> Successfully recorded Attendance: %d/%d (%.2f%%)%n",
                    fetchedAtt.getAttendedClasses(), fetchedAtt.getTotalClasses(), fetchedAtt.getAttendancePercentage());

            // 7. Test DELETE Student (Cascade deletes marks & attendance)
            System.out.println("[Step 7] Testing DELETE: Removing test student record...");
            boolean deleted = studentDAO.delete(studentId);
            assert deleted : "Delete operation returned false!";
            System.out.println("  -> Successfully DELETED test student.");

            // Verify deletion
            boolean notFound = false;
            try {
                studentDAO.findById(studentId);
            } catch (Exception e) {
                notFound = true;
            }
            assert notFound : "Student was still found after deletion!";
            System.out.println("  -> Verified that record no longer exists in database.");

            System.out.println("\n==========================================================");
            System.out.println("   ALL DATABASE CRUD TESTS PASSED WITH 100% SUCCESS!      ");
            System.out.println("==========================================================");

        } catch (Throwable t) {
            System.err.println("\n[ERROR] Database CRUD Test failed: " + t.getMessage());
            t.printStackTrace();
            System.exit(1);
        }
    }
}
