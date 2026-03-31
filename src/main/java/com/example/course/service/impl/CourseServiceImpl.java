
package com.example.course.service.impl;

import com.example.course.model.Course;
import com.example.course.service.CourseService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CourseServiceImpl implements CourseService {

    private List<Course> courses = new ArrayList<>();

    public Course addCourse(Course course) {
        courses.add(course);
        return course;
    }

    public List<Course> getAllCourses() {
        return courses;
    }

    public Course getCourseById(int id) {
        return courses.stream()
                .filter(c -> c.getCourseId() == id)
                .findFirst()
                .orElse(null);
    }

    public Course updateCourse(int id, Course course) {
        Course existing = getCourseById(id);
        if(existing != null) {
            existing.setTitle(course.getTitle());
            existing.setDuration(course.getDuration());
            existing.setFee(course.getFee());
        }
        return existing;
    }

    public boolean deleteCourse(int id) {
        Course c = getCourseById(id);
        if(c != null) {
            courses.remove(c);
            return true;
        }
        return false;
    }

    public List<Course> searchByTitle(String title) {
        return courses.stream()
                .filter(c -> c.getTitle().toLowerCase().contains(title.toLowerCase()))
                .collect(Collectors.toList());
    }
}
