package org.example.online_learning_platform.repository;

import org.apache.ibatis.annotations.*;
import org.example.online_learning_platform.model.entity.Student;
import org.example.online_learning_platform.model.request.StudentRequest;

import java.util.List;

@Mapper
public interface StudentRepository {

    // Get All Student
    @Results(id = "studentMapper", value = {
            @Result(property = "name", column = "student_name"),
            @Result(property = "studentId", column = "Student_id"),
            @Result(property = "phoneNumber", column = "phone_number"),
            @Result(property = "courses", column = "student_id", many = @Many(select = "org.example.online_learning_platform.repository.StudentCourseRepository.getCoursesByStudentId"))
    })
    @Select("""
        SELECT * from students OFFSET #{offset} LIMIT #{size};
    """)
    List<Student> getAllStudent(Long offset, Long size);

    // Get Student by id
    @ResultMap("studentMapper")
    @Select("""
        SELECT * from students WHERE student_id = #{id};
    """)
    Student getStudentById(Long id);

    // Create Student
    @ResultMap("studentMapper")
    @Select("""
        Insert into students values (default, #{req.name}, #{req.email}, #{req.phoneNumber}) returning *;
    """)
    Student createStudent(@Param("req") StudentRequest request);

    // Update Student
    @ResultMap("studentMapper")
    @Select("""
        UPDATE students set student_name = #{req.name}, phone_number = #{req.phoneNumber}, email = #{req.email} WHERE student_id = #{id} returning *;
    """)
    void updateStudent(@Param("req") StudentRequest request, Long id);

    // Delete Student
    @ResultMap("studentMapper")
    @Select("""
        DELETE from students WHERE student_id = #{id} returning *
    """)
    Student deleteStudent(Long id);
}
