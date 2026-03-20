package org.example.online_learning_platform.service;

import org.example.online_learning_platform.model.entity.Course;
import org.example.online_learning_platform.model.request.CourseRequest;

import java.util.List;

public interface CourseService {
    List<Course> getAllCourse(Long page, Long size);

    Course getCourseById(Long id);

    Course createCourse(CourseRequest request);

    Course updateCourse(Long id, CourseRequest request);

    Course deleteCourse(Long id);
}
