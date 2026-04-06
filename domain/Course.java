<<<<<<< HEAD
package edu.ccrm.domain;
=======
package domain;
>>>>>>> 9d571e3 (Updated project structure, fixed packages, working version)

import java.util.Objects;

public class Course {
    private final String code;
    private String title;
    private int credits;
    private Instructor instructor;
    private Semester semester;
    private Department department;
    private boolean active;
    
    public Course(String code, String title, int credits, Department department) {
        this.code = Objects.requireNonNull(code, "Course code cannot be null");
        this.title = Objects.requireNonNull(title, "Course title cannot be null");
        this.credits = credits;
        this.department = Objects.requireNonNull(department, "Department cannot be null");
        this.active = true;
    }
    
    // Getters and setters
    public String getCode() { return code; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public int getCredits() { return credits; }
    public void setCredits(int credits) { this.credits = credits; }
    public Instructor getInstructor() { return instructor; }
    public void setInstructor(Instructor instructor) { this.instructor = instructor; }
    public Semester getSemester() { return semester; }
    public void setSemester(Semester semester) { this.semester = semester; }
    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
    
    @Override
    public String toString() {
        return "Course{" +
                "code='" + code + '\'' +
                ", title='" + title + '\'' +
                ", credits=" + credits +
                ", instructor=" + (instructor != null ? instructor.getFullName() : "None") +
                ", semester=" + semester +
                ", department=" + department +
                '}';
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Course course = (Course) o;
        return code.equals(course.code);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(code);
    }
    
    // Builder pattern implementation
    public static class Builder {
        private String code;
        private String title;
        private int credits;
        private Department department;
        
        public Builder setCode(String code) {
            this.code = code;
            return this;
        }
        
        public Builder setTitle(String title) {
            this.title = title;
            return this;
        }
        
        public Builder setCredits(int credits) {
            this.credits = credits;
            return this;
        }
        
        public Builder setDepartment(Department department) {
            this.department = department;
            return this;
        }
        
        public Course build() {
            return new Course(code, title, credits, department);
        }
    }
}