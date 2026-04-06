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

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class CourseServiceImpl implements CourseService {
    private final Map<String, Course> courses = new ConcurrentHashMap<>();
    
    @Override
    public void addCourse(Course course) {
        courses.put(course.getCode(), course);
    }
    
    @Override
    public Optional<Course> getCourseByCode(String code) {
        return Optional.ofNullable(courses.get(code));
    }
    
    @Override
    public List<Course> getAllCourses() {
        return new ArrayList<>(courses.values());
    }
    
    @Override
    public List<Course> getCoursesByInstructor(String instructorId) {
        return courses.values().stream()
                .filter(course -> course.getInstructor() != null && 
                                 course.getInstructor().getId().equals(instructorId))
                .collect(Collectors.toList());
    }
    
    @Override
    public List<Course> getCoursesByDepartment(Department department) {
        return courses.values().stream()
                .filter(course -> course.getDepartment() == department)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<Course> getCoursesBySemester(Semester semester) {
        return courses.values().stream()
                .filter(course -> course.getSemester() == semester)
                .collect(Collectors.toList());
    }
    
    @Override
    public void updateCourse(Course course) {
        if (courses.containsKey(course.getCode())) {
            courses.put(course.getCode(), course);
        }
    }
    
    @Override
    public void deactivateCourse(String courseCode) {
        getCourseByCode(courseCode).ifPresent(course -> course.setActive(false));
    }
    
    @Override
    public void assignInstructorToCourse(String courseCode, Instructor instructor) {
        getCourseByCode(courseCode).ifPresent(course -> course.setInstructor(instructor));
    }
    
    // Stream API example: Find courses with most credits
    public List<Course> getCoursesWithMostCredits(int limit) {
        return courses.values().stream()
                .sorted((c1, c2) -> Integer.compare(c2.getCredits(), c1.getCredits()))
                .limit(limit)
                .collect(Collectors.toList());
    }
}