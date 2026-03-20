package org.example.online_learning_platform.repository;

import org.apache.ibatis.annotations.*;
import org.example.online_learning_platform.model.entity.Course;
import org.example.online_learning_platform.model.request.CourseRequest;

import java.util.List;

@Mapper
public interface CourseRepository {

    @Results(id = "courseMapper", value = {
            @Result(property = "instructor", column = "instructor_id", one = @One(select = "org.example.online_learning_platform.repository.InstructorRepository.getInstructorById")),
            @Result(property = "courseId", column = "course_id", id = true),
            @Result(property = "name", column = "course_name"),
    })
    @Select("""
        SELECT * from courses OFFSET #{offset} LIMIT #{size};
    """)
    List<Course> getAllCourse(@Param("offset") Long offset,@Param("size") Long size);

    @ResultMap("courseMapper")
    @Select("""
        SELECT * from courses WHERE course_id = #{id};
    """)
    Course getCourseById(Long id);

    @ResultMap("courseMapper")
    @Select("""
        INSERT INTO courses VALUES (default, #{req.name}, #{req.description}, #{req.instructorId}) RETURNING *;
    """)
    Course createCourse(@Param("req") CourseRequest request);

    @ResultMap("courseMapper")
    @Select("""
        UPDATE courses SET course_name = #{req.name}, description = #{req.description}, instructor_id = #{req.instructorId} WHERE course_id = #{id} RETURNING *;
    """)
    Course updateCourse(@Param("id") Long id, @Param("req") CourseRequest request);

    @ResultMap("courseMapper")
    @Select("""
        DELETE from courses WHERE course_id = #{id} RETURNING *;
    """)
    Course deleteCourse(Long id);
}
