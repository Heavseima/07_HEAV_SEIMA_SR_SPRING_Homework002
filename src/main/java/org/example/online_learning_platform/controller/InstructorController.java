package org.example.online_learning_platform.controller;

import lombok.RequiredArgsConstructor;
import org.example.online_learning_platform.model.entity.Instructor;
import org.example.online_learning_platform.model.request.InstructorRequest;
import org.example.online_learning_platform.model.response.ApiResponse;
import org.example.online_learning_platform.service.InstructorService;
import org.example.online_learning_platform.util.ResponseTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/v1/instructors")
@RequiredArgsConstructor
public class InstructorController {

    private final InstructorService instructorService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Instructor>>> getAllInstructor(@RequestParam(defaultValue = "1") Long page, @RequestParam(defaultValue = "10") Long size) {
        Optional<List<Instructor>> list = Optional.ofNullable(instructorService.getAllInstructor(page, size));
        return list.map(instructors -> ResponseEntity.status(HttpStatus.OK).body(ResponseTemplate.success(instructors, "Successfully Retrieved"))).orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).body(ResponseTemplate.notFound("No instructor found with the given page")));
    }

    @GetMapping("/{instructor-id}")
    public ResponseEntity<ApiResponse<Instructor>> getInstructorById(@PathVariable("instructor-id") Long id) {
        Optional<Instructor> instructor = Optional.ofNullable(instructorService.getInstructorById(id));
        return instructor.map(instruct -> ResponseEntity.status(HttpStatus.OK).body(ResponseTemplate.success(instruct, "Successfully retrieved"))).orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).body(ResponseTemplate.notFound("No instructor found with the given ID")));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Instructor>> createInstructor(@RequestBody InstructorRequest request) {
        Optional<Instructor> instructor = Optional.ofNullable(instructorService.createInstructor(request));
        return instructor.map(instruct -> ResponseEntity.status(HttpStatus.CREATED).body(ResponseTemplate.success(instruct, HttpStatus.CREATED, "successfully added"))).orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).body(ResponseTemplate.notFound("No instructor found with the given ID")));
    }

    @PutMapping("/{instructor-id}")
    public ResponseEntity<ApiResponse<Instructor>> updateInstructor(@RequestBody InstructorRequest request, @PathVariable("instructor-id") Long id) {
        Optional<Instructor> instructor = Optional.ofNullable(instructorService.updateInstructor(request, id));
        return instructor.map(instruct -> ResponseEntity.status(HttpStatus.OK).body(ResponseTemplate.success(instruct, "Successfully updated"))).orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).body(ResponseTemplate.notFound("No instructor found with the given ID")));
    }

    @DeleteMapping("/{instructor-id}")
    public ResponseEntity<ApiResponse<Void>> deleteInstructor(@PathVariable("instructor-id") Long id) {
        Instructor instructor = instructorService.deleteInstructor(id);
        return instructor == null ? ResponseEntity.status(HttpStatus.NOT_FOUND).body(ResponseTemplate.notFound("No instructor found with the given ID")) : ResponseEntity.status(HttpStatus.OK).body(ResponseTemplate.success(null,"instructor deleted successfully"));
    }
}
