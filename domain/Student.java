<<<<<<< HEAD
package edu.ccrm.domain;
=======
package domain;
>>>>>>> 9d571e3 (Updated project structure, fixed packages, working version)

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Student extends Person {
    private String regNo;
    private StudentStatus status;
    private List<Course> enrolledCourses;
    
    public Student(String id, String regNo, String fullName, String email) {
        super(id, fullName, email);
        this.regNo = Objects.requireNonNull(regNo, "Registration number cannot be null");
        this.status = StudentStatus.ACTIVE;
        this.enrolledCourses = new ArrayList<>();
    }
    
    // Getters and setters
    public String getRegNo() { return regNo; }
    public void setRegNo(String regNo) { this.regNo = regNo; }
    public StudentStatus getStatus() { return status; }
    public void setStatus(StudentStatus status) { this.status = status; }
    public List<Course> getEnrolledCourses() { return enrolledCourses; }
    
    public void enrollInCourse(Course course) {
        if (!enrolledCourses.contains(course)) {
            enrolledCourses.add(course);
        }
    }
    
    public void unenrollFromCourse(Course course) {
        enrolledCourses.remove(course);
    }
    
    @Override
    public String getRole() {
        return "Student";
    }
    
    @Override
    public String toString() {
        return "Student{" +
                "id='" + getId() + '\'' +
                ", regNo='" + regNo + '\'' +
                ", fullName='" + getFullName() + '\'' +
                ", email='" + getEmail() + '\'' +
                ", status=" + status +
                ", enrolledCourses=" + enrolledCourses.size() +
                '}';
    }
    
    public enum StudentStatus {
        ACTIVE, INACTIVE, GRADUATED, SUSPENDED
    }
}