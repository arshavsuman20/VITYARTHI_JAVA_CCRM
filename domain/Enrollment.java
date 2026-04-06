<<<<<<< HEAD
package edu.ccrm.domain;
=======
package domain;
>>>>>>> 9d571e3 (Updated project structure, fixed packages, working version)

import java.time.LocalDate;
import java.util.Objects;

public class Enrollment {
    private final Student student;
    private final Course course;
    private LocalDate enrollmentDate;
    private Grade grade;
    
    public Enrollment(Student student, Course course) {
        this.student = Objects.requireNonNull(student, "Student cannot be null");
        this.course = Objects.requireNonNull(course, "Course cannot be null");
        this.enrollmentDate = LocalDate.now();
        this.grade = Grade.NOT_GRADED;
    }
    
    // Getters
    public Student getStudent() { return student; }
    public Course getCourse() { return course; }
    public LocalDate getEnrollmentDate() { return enrollmentDate; }
    public Grade getGrade() { return grade; }
    
    public void setGrade(Grade grade) {
        this.grade = grade;
    }
    
    public double getGradePoints() {
        return grade.getPoints() * course.getCredits();
    }
    
    @Override
    public String toString() {
        return "Enrollment{" +
                "student=" + student.getFullName() +
                ", course=" + course.getTitle() +
                ", enrollmentDate=" + enrollmentDate +
                ", grade=" + grade +
                '}';
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Enrollment that = (Enrollment) o;
        return student.equals(that.student) && course.equals(that.course);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(student, course);
    }
}