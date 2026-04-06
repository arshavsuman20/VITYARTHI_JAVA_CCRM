<<<<<<< HEAD
package edu.ccrm.io;

import edu.ccrm.domain.*;
import edu.ccrm.service.CourseService;
import edu.ccrm.service.StudentService;
=======
package io;

import domain.*;
import service.CourseService;
import service.StudentService;
>>>>>>> 9d571e3 (Updated project structure, fixed packages, working version)

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ImportExportService {
    private final StudentService studentService;
    private final CourseService courseService;
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;
    
    public ImportExportService(StudentService studentService, CourseService courseService) {
        this.studentService = studentService;
        this.courseService = courseService;
    }
    
    public void importStudentsFromCSV(Path filePath) throws IOException {
        try (Stream<String> lines = Files.lines(filePath)) {
            lines.skip(1) // Skip header
                 .map(this::parseStudentFromCSV)
                 .forEach(studentService::addStudent);
        }
    }
    
    public void importCoursesFromCSV(Path filePath) throws IOException {
        try (Stream<String> lines = Files.lines(filePath)) {
            lines.skip(1) // Skip header
                 .map(this::parseCourseFromCSV)
                 .forEach(courseService::addCourse);
        }
    }
    
    public void exportStudentsToCSV(Path filePath) throws IOException {
        List<String> lines = studentService.getAllStudents().stream()
                .map(this::convertStudentToCSV)
                .collect(Collectors.toList());
        
        // Add header
        lines.add(0, "ID,RegNo,FullName,Email,Status,DateCreated");
        
        Files.write(filePath, lines);
    }
    
    public void exportCoursesToCSV(Path filePath) throws IOException {
        List<String> lines = courseService.getAllCourses().stream()
                .map(this::convertCourseToCSV)
                .collect(Collectors.toList());
        
        // Add header
        lines.add(0, "Code,Title,Credits,Department,Instructor,Semester,Active");
        
        Files.write(filePath, lines);
    }
    
    private Student parseStudentFromCSV(String line) {
        String[] parts = line.split(",");
        if (parts.length < 5) {
            throw new IllegalArgumentException("Invalid student CSV line: " + line);
        }
        
        String id = parts[0];
        String regNo = parts[1];
        String fullName = parts[2];
        String email = parts[3];
        Student.StudentStatus status = Student.StudentStatus.valueOf(parts[4]);
        LocalDate dateCreated = parts.length > 5 ? LocalDate.parse(parts[5], DATE_FORMATTER) : LocalDate.now();
        
        Student student = new Student(id, regNo, fullName, email);
        student.setStatus(status);
        return student;
    }
    
    private Course parseCourseFromCSV(String line) {
        String[] parts = line.split(",");
        if (parts.length < 4) {
            throw new IllegalArgumentException("Invalid course CSV line: " + line);
        }
        
        String code = parts[0];
        String title = parts[1];
        int credits = Integer.parseInt(parts[2]);
        Department department = Department.valueOf(parts[3]);
        
        Course course = new Course(code, title, credits, department);
        
        if (parts.length > 4 && !parts[4].isEmpty()) {
            // Note: Instructor would need to be looked up by ID
        }
        
        if (parts.length > 5 && !parts[5].isEmpty()) {
            Semester semester = Semester.valueOf(parts[5]);
            course.setSemester(semester);
        }
        
        if (parts.length > 6) {
            boolean active = Boolean.parseBoolean(parts[6]);
            course.setActive(active);
        }
        
        return course;
    }
    
    private String convertStudentToCSV(Student student) {
        return String.join(",",
                student.getId(),
                student.getRegNo(),
                student.getFullName(),
                student.getEmail(),
                student.getStatus().name(),
                student.getDateCreated().format(DATE_FORMATTER)
        );
    }
    
    private String convertCourseToCSV(Course course) {
        return String.join(",",
                course.getCode(),
                course.getTitle(),
                String.valueOf(course.getCredits()),
                course.getDepartment().name(),
                course.getInstructor() != null ? course.getInstructor().getId() : "",
                course.getSemester() != null ? course.getSemester().name() : "",
                String.valueOf(course.isActive())
        );
    }
}