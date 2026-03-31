
package com.example.course.service;

import com.example.course.model.Course;
import java.util.List;

public interface CourseService {

    Course addCourse(Course course);
    List<Course> getAllCourses();
    Course getCourseById(int id);
    Course updateCourse(int id, Course course);
    boolean deleteCourse(int id);
    List<Course> searchByTitle(String title);
}
