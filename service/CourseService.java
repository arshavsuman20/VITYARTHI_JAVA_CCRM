<<<<<<< HEAD
package edu.ccrm.service;

import edu.ccrm.domain.Course;
import edu.ccrm.domain.Department;
import edu.ccrm.domain.Instructor;
import edu.ccrm.domain.Semester;
=======
package service;

import domain.Course;
import domain.Department;
import domain.Instructor;
import domain.Semester;
>>>>>>> 9d571e3 (Updated project structure, fixed packages, working version)

import java.util.List;
import java.util.Optional;

public interface CourseService {
    void addCourse(Course course);
    Optional<Course> getCourseByCode(String code);
    List<Course> getAllCourses();
    List<Course> getCoursesByInstructor(String instructorId);
    List<Course> getCoursesByDepartment(Department department);
    List<Course> getCoursesBySemester(Semester semester);
    void updateCourse(Course course);
    void deactivateCourse(String courseCode);
    void assignInstructorToCourse(String courseCode, Instructor instructor);
}