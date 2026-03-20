package org.example.online_learning_platform.service.impl;

import lombok.AllArgsConstructor;
import org.example.online_learning_platform.model.entity.Student;
import org.example.online_learning_platform.model.request.StudentRequest;
import org.example.online_learning_platform.repository.StudentCourseRepository;
import org.example.online_learning_platform.repository.StudentRepository;
import org.example.online_learning_platform.service.StudentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final StudentCourseRepository studentCourseRepository;

    @Override
    public List<Student> getAllStudent(Long page, Long size) {
        Long offset = (page - 1) * size;
        return studentRepository.getAllStudent(offset, size);
    }

    @Override
    public Student getStudentById(Long id) {
        return studentRepository.getStudentById(id);
    }

    @Override
    public Student createStudent(StudentRequest request) {

        Student student = studentRepository.createStudent(request);

        for (var courseId : request.getCourseIds()) {
            studentCourseRepository.insertStudentCourse(student.getStudentId(), courseId);
        }

        return studentRepository.getStudentById(student.getStudentId());
    }

    @Override
    public Student updateStudent(StudentRequest request, Long id) {
        studentRepository.updateStudent(request, id);

        studentCourseRepository.deleteByStudentId(id);

        for (var courseId : request.getCourseIds()) {
            studentCourseRepository.insertStudentCourse(id, courseId);
        }

        return studentRepository.getStudentById(id);
    }

    @Override
    public Student deleteStudent(Long id) {
        return studentRepository.deleteStudent(id);
    }
}
