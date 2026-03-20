package org.example.online_learning_platform.controller;

import lombok.RequiredArgsConstructor;
import org.example.online_learning_platform.model.entity.Course;
import org.example.online_learning_platform.model.entity.Instructor;
import org.example.online_learning_platform.model.request.CourseRequest;
import org.example.online_learning_platform.model.response.ApiResponse;
import org.example.online_learning_platform.service.CourseService;
import org.example.online_learning_platform.util.ResponseTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/v1/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Course>>> getAllCourse(@RequestParam(defaultValue = "1") Long page, @RequestParam(defaultValue = "10") Long size) {
        Optional<List<Course>> list = Optional.ofNullable(courseService.getAllCourse(page, size));
        return list.map(c -> ResponseEntity.status(HttpStatus.OK).body(ResponseTemplate.success(c, "successfully retrieved"))).orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).body(ResponseTemplate.notFound("No course found")));
    }

    @GetMapping("/{course-id}")
    public ResponseEntity<ApiResponse<Course>> getCourseById(@PathVariable("course-id") Long id) {
        Optional<Course> course = Optional.ofNullable(courseService.getCourseById(id));
        return course.map(c -> ResponseEntity.status(HttpStatus.OK).body(ResponseTemplate.success(c, "Successfully retrieved"))).orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).body(ResponseTemplate.notFound("No course found with the given id")));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Course>> createCourse(@RequestBody CourseRequest request) {
        Optional<Course> course = Optional.ofNullable(courseService.createCourse(request));
        return course.map(c -> ResponseEntity.status(HttpStatus.CREATED).body(ResponseTemplate.success(c, HttpStatus.CREATED, "Successfully created"))).orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).body(ResponseTemplate.notFound("Something went wrong")));
    }

    @PutMapping("/{course-id}")
    public ResponseEntity<ApiResponse<Course>> updateCourse(@PathVariable("course-id") Long id, @RequestBody CourseRequest request) {
        Optional<Course> course = Optional.ofNullable(courseService.updateCourse(id, request));
        return course.map(c -> ResponseEntity.status(HttpStatus.OK).body(ResponseTemplate.success(c,"Successfully updated"))).orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).body(ResponseTemplate.notFound("Something went wrong")));
    }

    @DeleteMapping("/{course-id}")
    public ResponseEntity<ApiResponse<Void>> deleteInstructor(@PathVariable("course-id") Long id) {
        Course course = courseService.deleteCourse(id);
        return course == null ? ResponseEntity.status(HttpStatus.NOT_FOUND).body(ResponseTemplate.notFound("No course found with the given ID")) : ResponseEntity.status(HttpStatus.OK).body(ResponseTemplate.success(null,"course deleted successfully"));
    }
}
