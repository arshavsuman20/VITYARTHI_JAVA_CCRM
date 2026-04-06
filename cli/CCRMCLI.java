<<<<<<< HEAD
package edu.ccrm.cli;

import edu.ccrm.config.AppConfig;
import edu.ccrm.domain.*;
import edu.ccrm.exception.DuplicateEnrollmentException;
import edu.ccrm.exception.MaxCreditLimitExceededException;
import edu.ccrm.io.BackupService;
import edu.ccrm.io.ImportExportService;
import edu.ccrm.service.CourseService;
import edu.ccrm.service.CourseServiceImpl;
import edu.ccrm.service.StudentService;
import edu.ccrm.service.StudentServiceImpl;
=======
package cli;

import config.AppConfig;
import domain.*;
import exception.DuplicateEnrollmentException;
import exception.MaxCreditLimitExceededException;
import io.BackupService;
import io.ImportExportService;
import service.CourseService;
import service.CourseServiceImpl;
import service.StudentService;
import service.StudentServiceImpl;
>>>>>>> 9d571e3 (Updated project structure, fixed packages, working version)

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class CCRMCLI {
    private final Scanner scanner;
    private final StudentService studentService;
    private final CourseService courseService;
    private final ImportExportService importExportService;
    private final BackupService backupService;
    private final AppConfig config;
    
    public CCRMCLI() {
        this.scanner = new Scanner(System.in);
        this.courseService = new CourseServiceImpl();
        this.studentService = new StudentServiceImpl(courseService);
        this.importExportService = new ImportExportService(studentService, courseService);
        this.backupService = new BackupService();
        this.config = AppConfig.getInstance();
    }
    
    public void start() {
        System.out.println("=== Campus Course & Records Manager (CCRM) ===");
        
        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    manageStudents();
                    break;
                case 2:
                    manageCourses();
                    break;
                case 3:
                    manageEnrollments();
                    break;
                case 4:
                    manageGrades();
                    break;
                case 5:
                    importExportData();
                    break;
                case 6:
                    backupOperations();
                    break;
                case 7:
                    generateReports();
                    break;
                case 8:
                    printJavaPlatformInfo();
                    break;
                case 0:
                    running = false;
                    System.out.println("Exiting CCRM. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        
        scanner.close();
    }
    
    private void printMainMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.println("1. Manage Students");
        System.out.println("2. Manage Courses");
        System.out.println("3. Manage Enrollments");
        System.out.println("4. Manage Grades");
        System.out.println("5. Import/Export Data");
        System.out.println("6. Backup Operations");
        System.out.println("7. Generate Reports");
        System.out.println("8. Java Platform Info");
        System.out.println("0. Exit");
    }
    
    private void manageStudents() {
        boolean backToMain = false;
        while (!backToMain) {
            System.out.println("\n--- Student Management ---");
            System.out.println("1. Add Student");
            System.out.println("2. List All Students");
            System.out.println("3. Find Student by ID");
            System.out.println("4. Update Student");
            System.out.println("5. Deactivate Student");
            System.out.println("6. View Student Transcript");
            System.out.println("0. Back to Main Menu");
            
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    listAllStudents();
                    break;
                case 3:
                    findStudentById();
                    break;
                case 4:
                    updateStudent();
                    break;
                case 5:
                    deactivateStudent();
                    break;
                case 6:
                    viewStudentTranscript();
                    break;
                case 0:
                    backToMain = true;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    
    private void addStudent() {
        System.out.println("\n--- Add New Student ---");
        String id = getStringInput("Student ID: ");
        String regNo = getStringInput("Registration Number: ");
        String fullName = getStringInput("Full Name: ");
        String email = getStringInput("Email: ");
        
        Student student = new Student(id, regNo, fullName, email);
        studentService.addStudent(student);
        System.out.println("Student added successfully!");
    }
    
    private void listAllStudents() {
        System.out.println("\n--- All Students ---");
        List<Student> students = studentService.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students found.");
        } else {
            students.forEach(System.out::println);
        }
    }
    
    private void findStudentById() {
        System.out.println("\n--- Find Student by ID ---");
        String id = getStringInput("Enter Student ID: ");
        
        Optional<Student> student = studentService.getStudentById(id);
        if (student.isPresent()) {
            System.out.println("Student found: " + student.get());
        } else {
            System.out.println("Student not found with ID: " + id);
        }
    }
    
    private void updateStudent() {
        System.out.println("\n--- Update Student ---");
        String id = getStringInput("Enter Student ID to update: ");
        
        Optional<Student> studentOpt = studentService.getStudentById(id);
        if (studentOpt.isPresent()) {
            Student student = studentOpt.get();
            System.out.println("Current details: " + student);
            
            String fullName = getStringInput("New Full Name (leave blank to keep current): ");
            if (!fullName.isEmpty()) {
                student.setFullName(fullName);
            }
            
            String email = getStringInput("New Email (leave blank to keep current): ");
            if (!email.isEmpty()) {
                student.setEmail(email);
            }
            
            studentService.updateStudent(student);
            System.out.println("Student updated successfully!");
        } else {
            System.out.println("Student not found with ID: " + id);
        }
    }
    
    private void deactivateStudent() {
        System.out.println("\n--- Deactivate Student ---");
        String id = getStringInput("Enter Student ID to deactivate: ");
        
        Optional<Student> student = studentService.getStudentById(id);
        if (student.isPresent()) {
            studentService.deactivateStudent(id);
            System.out.println("Student deactivated successfully!");
        } else {
            System.out.println("Student not found with ID: " + id);
        }
    }
    
    private void viewStudentTranscript() {
        System.out.println("\n--- View Student Transcript ---");
        String id = getStringInput("Enter Student ID: ");
        
        try {
            String transcript = studentService.generateTranscript(id);
            System.out.println("\n" + transcript);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    private void manageCourses() {
        boolean backToMain = false;
        while (!backToMain) {
            System.out.println("\n--- Course Management ---");
            System.out.println("1. Add Course");
            System.out.println("2. List All Courses");
            System.out.println("3. Find Course by Code");
            System.out.println("4. Update Course");
            System.out.println("5. Deactivate Course");
            System.out.println("6. Search Courses by Department");
            System.out.println("0. Back to Main Menu");
            
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    addCourse();
                    break;
                case 2:
                    listAllCourses();
                    break;
                case 3:
                    findCourseByCode();
                    break;
                case 4:
                    updateCourse();
                    break;
                case 5:
                    deactivateCourse();
                    break;
                case 6:
                    searchCoursesByDepartment();
                    break;
                case 0:
                    backToMain = true;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    
    private void addCourse() {
        System.out.println("\n--- Add New Course ---");
        String code = getStringInput("Course Code: ");
        String title = getStringInput("Course Title: ");
        int credits = getIntInput("Credits: ");
        
        System.out.println("Available Departments:");
        for (Department dept : Department.values()) {
            System.out.println("- " + dept.name());
        }
        String deptName = getStringInput("Department: ");
        
        try {
            Department department = Department.valueOf(deptName.toUpperCase());
            Course course = new Course(code, title, credits, department);
            courseService.addCourse(course);
            System.out.println("Course added successfully!");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid department. Course not added.");
        }
    }
    
    private void listAllCourses() {
        System.out.println("\n--- All Courses ---");
        List<Course> courses = courseService.getAllCourses();
        if (courses.isEmpty()) {
            System.out.println("No courses found.");
        } else {
            courses.forEach(System.out::println);
        }
    }
    
    private void findCourseByCode() {
        System.out.println("\n--- Find Course by Code ---");
        String code = getStringInput("Enter Course Code: ");
        
        Optional<Course> course = courseService.getCourseByCode(code);
        if (course.isPresent()) {
            System.out.println("Course found: " + course.get());
        } else {
            System.out.println("Course not found with code: " + code);
        }
    }
    
    private void updateCourse() {
        System.out.println("\n--- Update Course ---");
        String code = getStringInput("Enter Course Code to update: ");
        
        Optional<Course> courseOpt = courseService.getCourseByCode(code);
        if (courseOpt.isPresent()) {
            Course course = courseOpt.get();
            System.out.println("Current details: " + course);
            
            String title = getStringInput("New Title (leave blank to keep current): ");
            if (!title.isEmpty()) {
                course.setTitle(title);
            }
            
            String creditsStr = getStringInput("New Credits (leave blank to keep current): ");
            if (!creditsStr.isEmpty()) {
                try {
                    int credits = Integer.parseInt(creditsStr);
                    course.setCredits(credits);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid credits value. Keeping current value.");
                }
            }
            
            courseService.updateCourse(course);
            System.out.println("Course updated successfully!");
        } else {
            System.out.println("Course not found with code: " + code);
        }
    }
    
    private void deactivateCourse() {
        System.out.println("\n--- Deactivate Course ---");
        String code = getStringInput("Enter Course Code to deactivate: ");
        
        Optional<Course> course = courseService.getCourseByCode(code);
        if (course.isPresent()) {
            courseService.deactivateCourse(code);
            System.out.println("Course deactivated successfully!");
        } else {
            System.out.println("Course not found with code: " + code);
        }
    }
    
    private void searchCoursesByDepartment() {
        System.out.println("\n--- Search Courses by Department ---");
        System.out.println("Available Departments:");
        for (Department dept : Department.values()) {
            System.out.println("- " + dept.name());
        }
        String deptName = getStringInput("Enter Department: ");
        
        try {
            Department department = Department.valueOf(deptName.toUpperCase());
            List<Course> courses = courseService.getCoursesByDepartment(department);
            
            if (courses.isEmpty()) {
                System.out.println("No courses found in department: " + department);
            } else {
                System.out.println("Courses in " + department + ":");
                courses.forEach(System.out::println);
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid department.");
        }
    }
    
    private void manageEnrollments() {
        boolean backToMain = false;
        while (!backToMain) {
            System.out.println("\n--- Enrollment Management ---");
            System.out.println("1. Enroll Student in Course");
            System.out.println("2. Unenroll Student from Course");
            System.out.println("3. View Student's Enrolled Courses");
            System.out.println("0. Back to Main Menu");
            
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    enrollStudentInCourse();
                    break;
                case 2:
                    unenrollStudentFromCourse();
                    break;
                case 3:
                    viewStudentEnrollments();
                    break;
                case 0:
                    backToMain = true;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    
    private void enrollStudentInCourse() {
        System.out.println("\n--- Enroll Student in Course ---");
        String studentId = getStringInput("Student ID: ");
        String courseCode = getStringInput("Course Code: ");
        
        try {
            studentService.enrollStudentInCourse(studentId, courseCode);
            System.out.println("Student enrolled successfully!");
        } catch (DuplicateEnrollmentException e) {
            System.out.println("Enrollment failed: " + e.getMessage());
        } catch (MaxCreditLimitExceededException e) {
            System.out.println("Enrollment failed: " + e.getMessage());
            System.out.println("Current credits: " + e.getCurrentCredits() + 
                             ", Attempted: " + e.getAttemptedCredits() +
                             ", Max allowed: " + e.getMaxAllowed());
        } catch (IllegalArgumentException e) {
            System.out.println("Enrollment failed: " + e.getMessage());
        }
    }
    
    private void unenrollStudentFromCourse() {
        System.out.println("\n--- Unenroll Student from Course ---");
        String studentId = getStringInput("Student ID: ");
        String courseCode = getStringInput("Course Code: ");
        
        try {
            studentService.unenrollStudentFromCourse(studentId, courseCode);
            System.out.println("Student unenrolled successfully!");
        } catch (IllegalArgumentException e) {
            System.out.println("Unenrollment failed: " + e.getMessage());
        }
    }
    
    private void viewStudentEnrollments() {
        System.out.println("\n--- View Student Enrollments ---");
        String studentId = getStringInput("Enter Student ID: ");
        
        Optional<Student> student = studentService.getStudentById(studentId);
        if (student.isPresent()) {
            List<Course> enrolledCourses = student.get().getEnrolledCourses();
            if (enrolledCourses.isEmpty()) {
                System.out.println("Student is not enrolled in any courses.");
            } else {
                System.out.println("Enrolled courses:");
                enrolledCourses.forEach(System.out::println);
            }
        } else {
            System.out.println("Student not found with ID: " + studentId);
        }
    }
    
    private void manageGrades() {
        boolean backToMain = false;
        while (!backToMain) {
            System.out.println("\n--- Grade Management ---");
            System.out.println("1. Record Grade");
            System.out.println("2. View Student GPA");
            System.out.println("0. Back to Main Menu");
            
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    recordGrade();
                    break;
                case 2:
                    viewStudentGPA();
                    break;
                case 0:
                    backToMain = true;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    
    private void recordGrade() {
        System.out.println("\n--- Record Grade ---");
        String studentId = getStringInput("Student ID: ");
        String courseCode = getStringInput("Course Code: ");
        
        System.out.println("Available Grades:");
        for (Grade grade : Grade.values()) {
            if (grade != Grade.NOT_GRADED) {
                System.out.println("- " + grade.getSymbol() + " (" + grade.getPoints() + " points)");
            }
        }
        String gradeSymbol = getStringInput("Grade Symbol: ");
        
        try {
            studentService.recordGrade(studentId, courseCode, gradeSymbol);
            System.out.println("Grade recorded successfully!");
        } catch (IllegalArgumentException e) {
            System.out.println("Grade recording failed: " + e.getMessage());
        }
    }
    
    private void viewStudentGPA() {
        System.out.println("\n--- View Student GPA ---");
        String studentId = getStringInput("Enter Student ID: ");
        
        try {
            double gpa = studentService.calculateGPA(studentId);
            System.out.println("Student GPA: " + String.format("%.2f", gpa));
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    private void importExportData() {
        boolean backToMain = false;
        while (!backToMain) {
            System.out.println("\n--- Import/Export Data ---");
            System.out.println("1. Import Students from CSV");
            System.out.println("2. Import Courses from CSV");
            System.out.println("3. Export Students to CSV");
            System.out.println("4. Export Courses to CSV");
            System.out.println("0. Back to Main Menu");
            
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    importStudentsFromCSV();
                    break;
                case 2:
                    importCoursesFromCSV();
                    break;
                case 3:
                    exportStudentsToCSV();
                    break;
                case 4:
                    exportCoursesToCSV();
                    break;
                case 0:
                    backToMain = true;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    
    private void importStudentsFromCSV() {
        System.out.println("\n--- Import Students from CSV ---");
        String filename = getStringInput("CSV filename (in data directory): ");
        Path filePath = config.getDataDirectory().resolve(filename);
        
        try {
            importExportService.importStudentsFromCSV(filePath);
            System.out.println("Students imported successfully!");
        } catch (IOException e) {
            System.out.println("Import failed: " + e.getMessage());
        }
    }
    
    private void importCoursesFromCSV() {
        System.out.println("\n--- Import Courses from CSV ---");
        String filename = getStringInput("CSV filename (in data directory): ");
        Path filePath = config.getDataDirectory().resolve(filename);
        
        try {
            importExportService.importCoursesFromCSV(filePath);
            System.out.println("Courses imported successfully!");
        } catch (IOException e) {
            System.out.println("Import failed: " + e.getMessage());
        }
    }
    
    private void exportStudentsToCSV() {
        System.out.println("\n--- Export Students to CSV ---");
        String filename = getStringInput("CSV filename (in data directory): ");
        Path filePath = config.getDataDirectory().resolve(filename);
        
        try {
            importExportService.exportStudentsToCSV(filePath);
            System.out.println("Students exported successfully to: " + filePath);
        } catch (IOException e) {
            System.out.println("Export failed: " + e.getMessage());
        }
    }
    
    private void exportCoursesToCSV() {
        System.out.println("\n--- Export Courses to CSV ---");
        String filename = getStringInput("CSV filename (in data directory): ");
        Path filePath = config.getDataDirectory().resolve(filename);
        
        try {
            importExportService.exportCoursesToCSV(filePath);
            System.out.println("Courses exported successfully to: " + filePath);
        } catch (IOException e) {
            System.out.println("Export failed: " + e.getMessage());
        }
    }
    
    private void backupOperations() {
        boolean backToMain = false;
        while (!backToMain) {
            System.out.println("\n--- Backup Operations ---");
            System.out.println("1. Create Backup");
            System.out.println("2. Calculate Backup Size");
            System.out.println("3. Calculate Data Directory Size (Recursive)");
            System.out.println("0. Back to Main Menu");
            
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    createBackup();
                    break;
                case 2:
                    calculateBackupSize();
                    break;
                case 3:
                    calculateDataDirectorySize();
                    break;
                case 0:
                    backToMain = true;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    
    private void createBackup() {
        System.out.println("\n--- Create Backup ---");
        try {
            Path backupDir = backupService.createBackup(config.getDataDirectory(), config.getBackupDirectory());
            System.out.println("Backup created successfully at: " + backupDir);
            
            long size = backupService.calculateBackupSize(backupDir);
            System.out.println("Backup size: " + size + " bytes");
        } catch (IOException e) {
            System.out.println("Backup failed: " + e.getMessage());
        }
    }
    
    private void calculateBackupSize() {
        System.out.println("\n--- Calculate Backup Size ---");
        String backupName = getStringInput("Backup folder name (in backups directory): ");
        Path backupDir = config.getBackupDirectory().resolve(backupName);
        
        try {
            long size = backupService.calculateBackupSize(backupDir);
            System.out.println("Backup size: " + size + " bytes");
        } catch (IOException e) {
            System.out.println("Calculation failed: " + e.getMessage());
        }
    }
    
    private void calculateDataDirectorySize() {
        System.out.println("\n--- Calculate Data Directory Size (Recursive) ---");
        try {
            long size = backupService.calculateDirectorySizeRecursive(config.getDataDirectory());
            System.out.println("Data directory size: " + size + " bytes");
        } catch (Exception e) {
            System.out.println("Calculation failed: " + e.getMessage());
        }
    }
    
    private void generateReports() {
        boolean backToMain = false;
        while (!backToMain) {
            System.out.println("\n--- Generate Reports ---");
            System.out.println("1. Grade Distribution Report");
            System.out.println("2. Top Students by GPA");
            System.out.println("3. Courses with Most Credits");
            System.out.println("0. Back to Main Menu");
            
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    generateGradeDistributionReport();
                    break;
                case 2:
                    generateTopStudentsReport();
                    break;
                case 3:
                    generateTopCoursesReport();
                    break;
                case 0:
                    backToMain = true;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    
    private void generateGradeDistributionReport() {
        System.out.println("\n--- Grade Distribution Report ---");
        // This would use the getGradeDistribution method from StudentServiceImpl
        System.out.println("Grade distribution report functionality would be implemented here.");
    }
    
    private void generateTopStudentsReport() {
        System.out.println("\n--- Top Students by GPA ---");
        int limit = getIntInput("Number of top students to show: ");
        System.out.println("Top students report functionality would be implemented here.");
    }
    
    private void generateTopCoursesReport() {
        System.out.println("\n--- Courses with Most Credits ---");
        int limit = getIntInput("Number of courses to show: ");
        
        // Using the stream API example from CourseServiceImpl
        CourseServiceImpl courseServiceImpl = (CourseServiceImpl) courseService;
        List<Course> topCourses = courseServiceImpl.getCoursesWithMostCredits(limit);
        
        if (topCourses.isEmpty()) {
            System.out.println("No courses found.");
        } else {
            System.out.println("Top " + limit + " courses with most credits:");
            for (int i = 0; i < topCourses.size(); i++) {
                Course course = topCourses.get(i);
                System.out.println((i + 1) + ". " + course.getTitle() + " (" + course.getCredits() + " credits)");
            }
        }
    }
    
    private void printJavaPlatformInfo() {
        System.out.println("\n--- Java Platform Information ---");
        System.out.println("Java SE (Standard Edition) vs Java ME (Micro Edition) vs Java EE (Enterprise Edition):");
        System.out.println("- Java SE: Core Java platform for desktop and server applications");
        System.out.println("- Java EE: Enterprise extensions for large-scale distributed systems");
        System.out.println("- Java ME: Micro edition for embedded and mobile devices");
        System.out.println("\nThis application is built on Java SE, which provides the core APIs for:");
        System.out.println("- Object-oriented programming");
        System.out.println("- File I/O operations (NIO.2)");
        System.out.println("- Multithreading and concurrency");
        System.out.println("- Collections framework");
        System.out.println("- Stream API for functional-style operations");
    }
    
    private String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
    
    private int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }
    
    public static void main(String[] args) {
        CCRMCLI cli = new CCRMCLI();
        cli.start();
    }
}