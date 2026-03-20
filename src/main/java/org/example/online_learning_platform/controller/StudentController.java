package org.example.online_learning_platform.controller;

import lombok.AllArgsConstructor;
import org.example.online_learning_platform.model.entity.Student;
import org.example.online_learning_platform.model.request.StudentRequest;
import org.example.online_learning_platform.model.response.ApiResponse;
import org.example.online_learning_platform.service.StudentService;
import org.example.online_learning_platform.util.ResponseTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/v1/students")
@AllArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Student>>> getAllStudent(@RequestParam(defaultValue = "1") Long page, @RequestParam(defaultValue = "10") Long size) {
        Optional<List<Student>> list = Optional.ofNullable(studentService.getAllStudent(page, size));
        return list.map(students -> ResponseEntity.status(HttpStatus.OK).body(ResponseTemplate.success(students, "Successfully retrieved"))).orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).body(ResponseTemplate.notFound("No students found with the given page")));
    }

    @GetMapping("/{student-id}")
    public ResponseEntity<ApiResponse<Student>> getStudentById(@PathVariable("student-id") Long id) {
        Optional<Student> student = Optional.ofNullable(studentService.getStudentById(id));
        return student.map(students -> ResponseEntity.status(HttpStatus.OK).body(ResponseTemplate.success(students, "Successfully retrieved"))).orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).body(ResponseTemplate.notFound("No students found with the given ID")));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Student>> createStudent(@RequestBody StudentRequest request) {
        Optional<Student> student = Optional.ofNullable(studentService.createStudent(request));
        return student.map(students -> ResponseEntity.status(HttpStatus.CREATED).body(ResponseTemplate.success(students, HttpStatus.CREATED, "successfully added"))).orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).body(ResponseTemplate.notFound("No students found with the given ID")));
    }

    @PutMapping("/{student-id}")
    public ResponseEntity<ApiResponse<Student>> updateStudent(@RequestBody StudentRequest request, @PathVariable("student-id") Long id) {
        Optional<Student> student = Optional.ofNullable(studentService.updateStudent(request, id));
        return student.map(students -> ResponseEntity.status(HttpStatus.OK).body(ResponseTemplate.success(students, "Successfully updated"))).orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).body(ResponseTemplate.notFound("No students found with the given ID")));
    }

    @DeleteMapping("/{student-id}")
    public ResponseEntity<ApiResponse<Void>> deleteStudent(@PathVariable("student-id") Long id) {
        Student student = studentService.deleteStudent(id);
        return student == null ? ResponseEntity.status(HttpStatus.NOT_FOUND).body(ResponseTemplate.notFound("No students found with the given ID")) : ResponseEntity.status(HttpStatus.OK).body(ResponseTemplate.success(null,"Student deleted successfully"));
    }
}
