package org.example.online_learning_platform.repository;

import org.apache.ibatis.annotations.*;
import org.example.online_learning_platform.model.entity.Instructor;
import org.example.online_learning_platform.model.request.InstructorRequest;

import java.util.List;

@Mapper
public interface InstructorRepository {

    @Results(id = "instructorMapper", value = {
            @Result(property = "instructorId", column = "instructor_id", id = true),
            @Result(property = "name", column = "instructor_name")
    })
    @Select("""
        SELECT * from instructors OFFSET #{offset} LIMIT #{size};
    """)
    List<Instructor> getAllInstructor(@Param("offset") Long offset, @Param("size") Long size);

    @ResultMap("instructorMapper")
    @Select("""
        INSERT Into instructors values (default, #{req.name}, #{req.email}) returning *;
    """)
    Instructor createInstructor(@Param("req") InstructorRequest request);

    @ResultMap("instructorMapper")
    @Select("""
        SELECT * from instructors WHERE instructor_id = #{id};
    """)
    Instructor getInstructorById(Long id);

    @ResultMap("instructorMapper")
    @Select("""
        UPDATE instructors SET instructor_name = #{req.name}, email = #{req.email} where instructor_id = #{id};
    """)
    Instructor updateInstructor(@Param("req") InstructorRequest request,@Param("id") Long id);

    @ResultMap("instructorMapper")
    @Select("""
        DELETE from instructors where instructor_id = #{id} returning *;
    """)
    Instructor deleteInstructor(Long id);
}
