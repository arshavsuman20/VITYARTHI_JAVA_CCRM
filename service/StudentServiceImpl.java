<<<<<<< HEAD
package edu.ccrm.service;

import edu.ccrm.domain.*;
import edu.ccrm.exception.DuplicateEnrollmentException;
import edu.ccrm.exception.MaxCreditLimitExceededException;
=======
package service;

import domain.*;
import exception.DuplicateEnrollmentException;
import exception.MaxCreditLimitExceededException;
>>>>>>> 9d571e3 (Updated project structure, fixed packages, working version)

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class StudentServiceImpl implements StudentService {
    private final Map<String, Student> students = new ConcurrentHashMap<>();
    private final Map<String, Enrollment> enrollments = new ConcurrentHashMap<>();
    private final CourseService courseService;
    private static final int MAX_CREDITS_PER_SEMESTER = 18;
    
    public StudentServiceImpl(CourseService courseService) {
        this.courseService = courseService;
    }
    
    @Override
    public void addStudent(Student student) {
        students.put(student.getId(), student);
    }
    
    @Override
    public Optional<Student> getStudentById(String id) {
        return Optional.ofNullable(students.get(id));
    }
    
    @Override
    public Optional<Student> getStudentByRegNo(String regNo) {
        return students.values().stream()
                .filter(student -> student.getRegNo().equals(regNo))
                .findFirst();
    }
    
    @Override
    public List<Student> getAllStudents() {
        return new ArrayList<>(students.values());
    }
    
    @Override
    public void updateStudent(Student student) {
        if (students.containsKey(student.getId())) {
            students.put(student.getId(), student);
        }
    }
    
    @Override
    public void deactivateStudent(String studentId) {
        getStudentById(studentId).ifPresent(student -> 
            student.setStatus(Student.StudentStatus.INACTIVE));
    }
    
    @Override
    public void enrollStudentInCourse(String studentId, String courseCode) 
            throws DuplicateEnrollmentException, MaxCreditLimitExceededException {
        
        Student student = getStudentById(studentId)
                .orElseThrow(() -> new IllegalArgumentException("Student not found"));
        
        Course course = courseService.getCourseByCode(courseCode)
                .orElseThrow(() -> new IllegalArgumentException("Course not found"));
        
        // Check for duplicate enrollment
        String enrollmentKey = generateEnrollmentKey(studentId, courseCode);
        if (enrollments.containsKey(enrollmentKey)) {
            throw new DuplicateEnrollmentException(
                "Student " + student.getFullName() + " is already enrolled in course " + course.getTitle());
        }
        
        // Check credit limit
        int currentCredits = getCurrentSemesterCredits(student);
        if (currentCredits + course.getCredits() > MAX_CREDITS_PER_SEMESTER) {
            throw new MaxCreditLimitExceededException(
                "Credit limit exceeded for student " + student.getFullName(),
                currentCredits, course.getCredits(), MAX_CREDITS_PER_SEMESTER);
        }
        
        // Create enrollment
        Enrollment enrollment = new Enrollment(student, course);
        enrollments.put(enrollmentKey, enrollment);
        student.enrollInCourse(course);
    }
    
    @Override
    public void unenrollStudentFromCourse(String studentId, String courseCode) {
        String enrollmentKey = generateEnrollmentKey(studentId, courseCode);
        Enrollment enrollment = enrollments.remove(enrollmentKey);
        
        if (enrollment != null) {
            Student student = enrollment.getStudent();
            Course course = enrollment.getCourse();
            student.getEnrolledCourses().remove(course);
        }
    }
    
    @Override
    public void recordGrade(String studentId, String courseCode, String gradeSymbol) {
        String enrollmentKey = generateEnrollmentKey(studentId, courseCode);
        Enrollment enrollment = enrollments.get(enrollmentKey);
        
        if (enrollment != null) {
            try {
                Grade grade = Grade.valueOf(gradeSymbol);
                enrollment.setGrade(grade);
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("Invalid grade symbol: " + gradeSymbol);
            }
        }
    }
    
    @Override
    public String generateTranscript(String studentId) {
        Student student = getStudentById(studentId)
                .orElseThrow(() -> new IllegalArgumentException("Student not found"));
        
        StringBuilder transcript = new StringBuilder();
        transcript.append("Transcript for: ").append(student.getFullName()).append("\n");
        transcript.append("Registration No: ").append(student.getRegNo()).append("\n");
        transcript.append("Status: ").append(student.getStatus()).append("\n\n");
        transcript.append("Courses:\n");
        
        List<Enrollment> studentEnrollments = enrollments.values().stream()
                .filter(e -> e.getStudent().getId().equals(studentId))
                .collect(Collectors.toList());
        
        double totalGradePoints = 0;
        int totalCredits = 0;
        
        for (Enrollment enrollment : studentEnrollments) {
            Course course = enrollment.getCourse();
            Grade grade = enrollment.getGrade();
            
            transcript.append(String.format("%-10s %-40s %-5s %-5s %-5s%n",
                    course.getCode(),
                    course.getTitle(),
                    course.getCredits(),
                    grade.getSymbol(),
                    String.format("%.2f", grade.getPoints())));
            
            if (grade != Grade.NOT_GRADED) {
                totalGradePoints += grade.getPoints() * course.getCredits();
                totalCredits += course.getCredits();
            }
        }
        
        double gpa = totalCredits > 0 ? totalGradePoints / totalCredits : 0.0;
        transcript.append("\nGPA: ").append(String.format("%.2f", gpa));
        
        return transcript.toString();
    }
    
    @Override
    public double calculateGPA(String studentId) {
        List<Enrollment> studentEnrollments = enrollments.values().stream()
                .filter(e -> e.getStudent().getId().equals(studentId))
                .collect(Collectors.toList());
        
        double totalGradePoints = 0;
        int totalCredits = 0;
        
        for (Enrollment enrollment : studentEnrollments) {
            Course course = enrollment.getCourse();
            Grade grade = enrollment.getGrade();
            
            if (grade != Grade.NOT_GRADED) {
                totalGradePoints += grade.getPoints() * course.getCredits();
                totalCredits += course.getCredits();
            }
        }
        
        return totalCredits > 0 ? totalGradePoints / totalCredits : 0.0;
    }
    
    private int getCurrentSemesterCredits(Student student) {
        return student.getEnrolledCourses().stream()
                .mapToInt(Course::getCredits)
                .sum();
    }
    
    private String generateEnrollmentKey(String studentId, String courseCode) {
        return studentId + ":" + courseCode;
    }
    
    // Additional method for stream processing example
    public Map<Grade, Long> getGradeDistribution() {
        return enrollments.values().stream()
                .map(Enrollment::getGrade)
                .filter(grade -> grade != Grade.NOT_GRADED)
                .collect(Collectors.groupingBy(
                    grade -> grade, 
                    Collectors.counting()
                ));
    }
}