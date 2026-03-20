package org.example.online_learning_platform.service;

import org.example.online_learning_platform.model.entity.Instructor;
import org.example.online_learning_platform.model.request.InstructorRequest;

import java.util.List;
import java.util.Optional;

public interface InstructorService {
    List<Instructor> getAllInstructor(Long page, Long size);

    Instructor createInstructor(InstructorRequest request);

    Instructor getInstructorById(Long id);

    Instructor updateInstructor(InstructorRequest request, Long id);

    Instructor deleteInstructor(Long id);
}
