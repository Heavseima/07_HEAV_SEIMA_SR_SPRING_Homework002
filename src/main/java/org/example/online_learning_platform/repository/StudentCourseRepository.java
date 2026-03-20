package org.example.online_learning_platform.repository;

import org.apache.ibatis.annotations.*;
import org.example.online_learning_platform.model.entity.Course;

import java.util.List;
import java.util.function.LongFunction;

@Mapper
public interface StudentCourseRepository {

    @Results(id = "studentCourseMapper", value = {
            @Result(property = "courseId", column = "course_id"),
            @Result(property = "name", column = "course_name"),
            @Result(property = "instructor.instructorId", column = "instructor_id"),
            @Result(property = "instructor.name", column = "instructor_name"),
            @Result(property = "instructor.email", column = "email")
    })
    @Select("""
        SELECT\s
                c.course_id,
                c.course_name,
                c.description,
                i.instructor_id,
                i.instructor_name,
                i.email
            FROM student_courses sc
            INNER JOIN courses c ON sc.course_id = c.course_id
            INNER JOIN instructors i ON c.instructor_id = i.instructor_id
            WHERE sc.student_id = #{studentId};
    """)
    List<Course> getCoursesByStudentId(Long studentId);

    @ResultMap("studentCourseMapper")
    @Insert("""
        INSERT INTO student_courses VALUES (#{studentId}, #{courseId});
    """)
    void insertStudentCourse(@Param("studentId") Long studentId,@Param("courseId") Long courseId);

    @ResultMap("studentCourseMapper")
    @Delete("""
        DELETE FROM student_courses WHERE student_id = #{studentId};
    """)
    void deleteByStudentId(Long studentId);
}
