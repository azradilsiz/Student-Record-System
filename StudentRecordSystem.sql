--CREATE DATABASE StudentRecordSystem;

CREATE TABLE Department (
    department_id    INT PRIMARY KEY,
    name             VARCHAR(25)
);

CREATE TABLE Student(
    student_id       INT PRIMARY KEY,
    department_id    INT,
    student_name     VARCHAR(25),
    student_surname  VARCHAR(25),
    email            VARCHAR(100),
    birthdate        DATE,
    enrollment_year  INT,
 FOREIGN KEY (department_id) REFERENCES Department(department_id));

CREATE TABLE Instructor (
    instructor_id       INT PRIMARY KEY,
    instructor_name     VARCHAR(25),
    instructor_surname  VARCHAR(25),
    instructor_email    VARCHAR(100),
    office              VARCHAR(50)
);

CREATE TABLE Course (
    course_id        INT PRIMARY KEY,
    course_name      VARCHAR(100),
    credit    INT,
    course_semester  INT
);

CREATE TABLE Section (
    section_id    INT PRIMARY KEY,
    course_id     INT,
    section_semester      VARCHAR(20),
    section_year        INT,
    instructor_id INT,
    capacity      INT,

    FOREIGN KEY (course_id) REFERENCES Course(course_id),

    FOREIGN KEY (instructor_id) REFERENCES Instructor(instructor_id)
);

CREATE TABLE Enrollment (
    enrollment_id        INT PRIMARY KEY,
    grade                VARCHAR(5),
    enrollment_semester  VARCHAR(20),
    student_id           INT,
    course_id            INT,

    FOREIGN KEY (student_id) REFERENCES Student(student_id),

    FOREIGN KEY (course_id) REFERENCES Course(course_id)
);

SELECT*FROM Enrollment;



