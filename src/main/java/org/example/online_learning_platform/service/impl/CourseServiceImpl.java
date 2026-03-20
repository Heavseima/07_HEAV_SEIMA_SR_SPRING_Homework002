package org.example.online_learning_platform.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.online_learning_platform.model.entity.Course;
import org.example.online_learning_platform.model.request.CourseRequest;
import org.example.online_learning_platform.repository.CourseRepository;
import org.example.online_learning_platform.service.CourseService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;

    @Override
    public List<Course> getAllCourse(Long page, Long size) {
        Long offset = (page-1) * size;
        return courseRepository.getAllCourse(page, size);
    }

    @Override
    public Course getCourseById(Long id) {
        return courseRepository.getCourseById(id);
    }

    @Override
    public Course createCourse(CourseRequest request) {
        return courseRepository.createCourse(request);
    }

    @Override
    public Course updateCourse(Long id, CourseRequest request) {
        return courseRepository.updateCourse(id, request);
    }

    @Override
    public Course deleteCourse(Long id) {
        return courseRepository.deleteCourse(id);
    }
}
