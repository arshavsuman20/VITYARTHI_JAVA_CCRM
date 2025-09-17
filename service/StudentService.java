package edu.ccrm.service;

import edu.ccrm.domain.Student;
import edu.ccrm.exception.DuplicateEnrollmentException;
import edu.ccrm.exception.MaxCreditLimitExceededException;

import java.util.List;
import java.util.Optional;

public interface StudentService {
    void addStudent(Student student);
    Optional<Student> getStudentById(String id);
    Optional<Student> getStudentByRegNo(String regNo);
    List<Student> getAllStudents();
    void updateStudent(Student student);
    void deactivateStudent(String studentId);
    void enrollStudentInCourse(String studentId, String courseCode) 
        throws DuplicateEnrollmentException, MaxCreditLimitExceededException;
    void unenrollStudentFromCourse(String studentId, String courseCode);
    void recordGrade(String studentId, String courseCode, String gradeSymbol);
    String generateTranscript(String studentId);
    double calculateGPA(String studentId);
}