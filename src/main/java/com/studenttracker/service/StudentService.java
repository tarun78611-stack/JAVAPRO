package com.studenttracker.service;

import com.studenttracker.dao.StudentDAO;
import com.studenttracker.exception.DatabaseOperationException;
import com.studenttracker.exception.DuplicateStudentException;
import com.studenttracker.exception.StudentNotFoundException;
import com.studenttracker.exception.ValidationException;
import com.studenttracker.model.Student;

import java.util.List;

/**
 * Service layer coordinating Student business rules, validations, and persistence.
 */
public class StudentService {

    private final StudentDAO studentDAO;

    public StudentService() {
        this.studentDAO = new StudentDAO();
    }

    public StudentService(StudentDAO studentDAO) {
        this.studentDAO = studentDAO;
    }

    public Student registerStudent(String rollNumber, String fullName, String email, 
                                   String phone, String course, int semester, String section) 
            throws ValidationException, DuplicateStudentException, DatabaseOperationException {
        
        validateStudentInput(rollNumber, fullName, email, phone, course, semester, section);

        Student student = new Student(rollNumber, fullName, email, phone, course, semester, section);
        return studentDAO.save(student);
    }

    public List<Student> getAllStudents() throws DatabaseOperationException {
        return studentDAO.findAll();
    }

    public Student getStudentById(int id) throws DatabaseOperationException, StudentNotFoundException {
        return studentDAO.findById(id);
    }

    public Student getStudentByRollNumber(String rollNumber) throws DatabaseOperationException, StudentNotFoundException {
        if (rollNumber == null || rollNumber.trim().isEmpty()) {
            throw new StudentNotFoundException("Empty roll number supplied");
        }
        return studentDAO.findByRollNumber(rollNumber.trim());
    }

    public List<Student> searchStudents(String keyword) throws DatabaseOperationException {
        if (keyword == null || keyword.trim().isEmpty()) {
            return getAllStudents();
        }
        return studentDAO.searchByNameOrRoll(keyword.trim());
    }

    public boolean updateStudent(Student student) throws ValidationException, StudentNotFoundException, DatabaseOperationException {
        validateStudentInput(student.getRollNumber(), student.getFullName(), student.getEmail(), 
                             student.getPhoneNumber(), student.getCourse(), student.getSemester(), student.getSection());
        return studentDAO.update(student);
    }

    public boolean deleteStudent(int studentId) throws StudentNotFoundException, DatabaseOperationException {
        return studentDAO.delete(studentId);
    }

    private void validateStudentInput(String rollNumber, String fullName, String email, 
                                      String phone, String course, int semester, String section) 
            throws ValidationException {
        
        if (rollNumber == null || rollNumber.trim().isEmpty()) {
            throw new ValidationException("Roll Number", "Roll number cannot be empty.");
        }
        if (fullName == null || fullName.trim().length() < 2) {
            throw new ValidationException("Full Name", "Name must be at least 2 characters long.");
        }
        if (email == null || !email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            throw new ValidationException("Email", "Invalid email format. E.g. name@domain.com");
        }
        if (phone == null || !phone.matches("^[0-9+()\\-\\s]{7,15}$")) {
            throw new ValidationException("Phone Number", "Invalid phone number (must be 7-15 digits).");
        }
        if (course == null || course.trim().isEmpty()) {
            throw new ValidationException("Course", "Course name cannot be empty.");
        }
        if (semester < 1 || semester > 12) {
            throw new ValidationException("Semester", "Semester must be between 1 and 12.");
        }
        if (section == null || section.trim().isEmpty()) {
            throw new ValidationException("Section", "Section cannot be empty.");
        }
    }
}
