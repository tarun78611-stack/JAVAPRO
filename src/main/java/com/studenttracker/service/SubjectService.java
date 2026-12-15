package com.studenttracker.service;

import com.studenttracker.dao.SubjectDAO;
import com.studenttracker.exception.DatabaseOperationException;
import com.studenttracker.exception.ValidationException;
import com.studenttracker.model.Subject;

import java.util.List;

/**
 * Service managing academic subjects and student enrollments.
 */
public class SubjectService {

    private final SubjectDAO subjectDAO;

    public SubjectService() {
        this.subjectDAO = new SubjectDAO();
    }

    public Subject registerSubject(String code, String name, double maxMarks, double passMarks, int credits)
            throws ValidationException, DatabaseOperationException {

        if (code == null || code.trim().isEmpty()) {
            throw new ValidationException("Subject Code", "Subject code cannot be empty.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new ValidationException("Subject Name", "Subject name cannot be empty.");
        }
        if (maxMarks <= 0) {
            throw new ValidationException("Max Marks", "Max marks must be greater than 0.");
        }
        if (passMarks < 0 || passMarks > maxMarks) {
            throw new ValidationException("Pass Marks", "Pass marks must be between 0 and " + maxMarks);
        }
        if (credits <= 0) {
            throw new ValidationException("Credits", "Credits must be a positive integer.");
        }

        Subject subject = new Subject(code.trim().toUpperCase(), name.trim(), maxMarks, passMarks, credits);
        return subjectDAO.save(subject);
    }

    public List<Subject> getAllSubjects() throws DatabaseOperationException {
        return subjectDAO.findAll();
    }

    public Subject getSubjectById(int subjectId) throws DatabaseOperationException {
        return subjectDAO.findById(subjectId);
    }

    public Subject getSubjectByCode(String code) throws DatabaseOperationException {
        return subjectDAO.findByCode(code);
    }

    public boolean updateSubject(Subject subject) throws ValidationException, DatabaseOperationException {
        if (subject.getMaxMarks() <= 0 || subject.getPassMarks() < 0 || subject.getPassMarks() > subject.getMaxMarks()) {
            throw new ValidationException("Marks Configuration", "Invalid marks thresholds.");
        }
        return subjectDAO.update(subject);
    }

    public boolean deleteSubject(int subjectId) throws DatabaseOperationException {
        return subjectDAO.delete(subjectId);
    }

    public boolean assignSubjectToStudent(int studentId, int subjectId) throws DatabaseOperationException {
        return subjectDAO.assignSubjectToStudent(studentId, subjectId);
    }

    public List<Subject> getSubjectsForStudent(int studentId) throws DatabaseOperationException {
        return subjectDAO.getSubjectsForStudent(studentId);
    }
}
