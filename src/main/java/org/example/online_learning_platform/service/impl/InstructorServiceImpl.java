package org.example.online_learning_platform.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.online_learning_platform.model.entity.Instructor;
import org.example.online_learning_platform.model.request.InstructorRequest;
import org.example.online_learning_platform.repository.InstructorRepository;
import org.example.online_learning_platform.service.InstructorService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InstructorServiceImpl implements InstructorService {

    private final InstructorRepository instructorRepository;

    @Override
    public List<Instructor> getAllInstructor(Long page, Long size) {
        Long offset = (page-1) * size;
        return instructorRepository.getAllInstructor(offset, size);
    }

    @Override
    public Instructor createInstructor(InstructorRequest request) {
        return instructorRepository.createInstructor(request);
    }

    @Override
    public Instructor getInstructorById(Long id) {
        return instructorRepository.getInstructorById(id);
    }

    @Override
    public Instructor updateInstructor(InstructorRequest request, Long id) {
        return instructorRepository.updateInstructor(request, id);
    }

    @Override
    public Instructor deleteInstructor(Long id) {
        return instructorRepository.deleteInstructor(id);
    }
}
