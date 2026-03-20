package org.example.online_learning_platform.service;

import org.example.online_learning_platform.model.entity.Student;
import org.example.online_learning_platform.model.request.StudentRequest;

import java.util.List;

public interface StudentService {
    List<Student> getAllStudent(Long page, Long size);

    Student getStudentById(Long id);

    Student createStudent(StudentRequest request);

    Student updateStudent(StudentRequest request, Long id);

    Student deleteStudent(Long id);
}
