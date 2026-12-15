package com.studenttracker.service;

import com.studenttracker.dao.MarksDAO;
import com.studenttracker.dao.SubjectDAO;
import com.studenttracker.exception.DatabaseOperationException;
import com.studenttracker.exception.InvalidMarksException;
import com.studenttracker.model.Grade;
import com.studenttracker.model.Marks;
import com.studenttracker.model.Subject;

import java.util.List;

/**
 * Service managing marks entry, grade determination, and score calculations.
 */
public class MarksService {

    private final MarksDAO marksDAO;
    private final SubjectDAO subjectDAO;

    public MarksService() {
        this.marksDAO = new MarksDAO();
        this.subjectDAO = new SubjectDAO();
    }

    public boolean recordMarks(int studentId, int subjectId, double marksObtained)
            throws InvalidMarksException, DatabaseOperationException {

        Subject subject = subjectDAO.findById(subjectId);
        double maxMarks = (subject != null) ? subject.getMaxMarks() : 100.0;

        // Validation: Score cannot be negative and cannot exceed max allowed marks
        if (marksObtained < 0.0 || marksObtained > maxMarks) {
            throw new InvalidMarksException(
                    String.format("Invalid marks: %.2f. Marks must be between 0.0 and %.2f for subject %s",
                            marksObtained, maxMarks, (subject != null ? subject.getSubjectName() : "ID " + subjectId)),
                    marksObtained, maxMarks
            );
        }

        // Calculate Grade according to percentage scored
        double percentage = (marksObtained / maxMarks) * 100.0;
        Grade gradeEnum = Grade.fromPercentage(percentage);
        String grade = gradeEnum.getLabel();

        // Also make sure student is enrolled in this subject
        subjectDAO.assignSubjectToStudent(studentId, subjectId);

        Marks marks = new Marks(studentId, subjectId, marksObtained, grade);
        return marksDAO.saveOrUpdate(marks);
    }

    public List<Marks> getMarksForStudent(int studentId) throws DatabaseOperationException {
        return marksDAO.getMarksByStudentId(studentId);
    }

    public Marks getMarksForStudentAndSubject(int studentId, int subjectId) throws DatabaseOperationException {
        return marksDAO.findByStudentAndSubject(studentId, subjectId);
    }

    public boolean removeMarks(int studentId, int subjectId) throws DatabaseOperationException {
        return marksDAO.deleteMarks(studentId, subjectId);
    }
}
