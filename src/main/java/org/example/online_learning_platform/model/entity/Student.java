package org.example.online_learning_platform.model.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Student {
    private String name;
    private Long studentId;
    private String phoneNumber;
    private String email;
    private List<Course> courses;
}
