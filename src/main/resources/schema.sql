CREATE TABLE if NOT EXISTS students
(
    student_id SERIAL PRIMARY KEY ,
    student_name VARCHAR(50) NOT NULL ,
    email VARCHAR(50) NOT NULL ,
    phone_number VARCHAR(15) NOT NULL
);

CREATE TABLE if NOT EXISTS instructors
(
    instructor_id SERIAL PRIMARY KEY,
    instructor_name VARCHAR(50) NOT NULL,
    email VARCHAR(50) NOT NULL
);

CREATE TABLE if NOT EXISTS courses
(
    course_id SERIAL PRIMARY KEY,
    course_name VARCHAR(50) NOT NULL,
    description varchar(100) NOT NULL,
    instructor_id int NOT NULL,
    CONSTRAINT fk_instructor FOREIGN KEY (instructor_id) references instructors (instructor_id) ON DELETE CASCADE ON UPDATE CASCADE
);

CREATE TABLE if NOT EXISTS student_courses
(
    student_id int NOT NULL,
    course_id int NOT NULL,
    PRIMARY KEY (student_id, course_id),
    CONSTRAINT fk_student FOREIGN KEY (student_id) references students (student_id) ON DELETE CASCADE ON UPDATE CASCADE,
    CONSTRAINT fk_course FOREIGN KEY (course_id) references courses (course_id) ON DELETE CASCADE ON UPDATE CASCADE
)