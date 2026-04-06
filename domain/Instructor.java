<<<<<<< HEAD
package edu.ccrm.domain;
=======
package domain;
>>>>>>> 9d571e3 (Updated project structure, fixed packages, working version)

import java.util.ArrayList;
import java.util.List;

public class Instructor extends Person {
    private Department department;
    private List<Course> assignedCourses;
    
    public Instructor(String id, String fullName, String email, Department department) {
        super(id, fullName, email);
        this.department = department;
        this.assignedCourses = new ArrayList<>();
    }
    
    // Getters and setters
    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }
    public List<Course> getAssignedCourses() { return assignedCourses; }
    
    public void assignCourse(Course course) {
        if (!assignedCourses.contains(course)) {
            assignedCourses.add(course);
            course.setInstructor(this);
        }
    }
    
    public void removeCourse(Course course) {
        assignedCourses.remove(course);
        course.setInstructor(null);
    }
    
    @Override
    public String getRole() {
        return "Instructor";
    }
    
    @Override
    public String toString() {
        return "Instructor{" +
                "id='" + getId() + '\'' +
                ", fullName='" + getFullName() + '\'' +
                ", email='" + getEmail() + '\'' +
                ", department=" + department +
                ", assignedCourses=" + assignedCourses.size() +
                '}';
    }
}