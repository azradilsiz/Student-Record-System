--CREATE DATABASE StudentRecordSystem;
USE StudentRecordSystem;

--DEPARTMENT TABLOSU
CREATE TABLE Department (
    department_id   INT PRIMARY KEY,
    department_name VARCHAR(50) NOT NULL
);

-- STUDENT TABLOSU
CREATE TABLE Student (
    student_id       INT PRIMARY KEY,
    student_name     VARCHAR(50) NOT NULL,
    student_surname  VARCHAR(50) NOT NULL,
    student_email    VARCHAR(100),
    student_password VARCHAR(30) NOT NULL,
    birthdate        DATE,
    department_id    INT,
    enrollment_year  INT,
    
    FOREIGN KEY (department_id) REFERENCES Department(department_id)
);

-- INSTRUCTOR TABLOSU
CREATE TABLE Instructor (
    instructor_id       INT PRIMARY KEY,
    instructor_name     VARCHAR(50) NOT NULL,
    instructor_surname  VARCHAR(50) NOT NULL,
    instructor_email    VARCHAR(100),
    office              VARCHAR(50)
);

-- COURSE TABLOSU
CREATE TABLE Course (
    course_id       INT PRIMARY KEY,
    course_name     VARCHAR(100) NOT NULL,
    credit          INT,
    course_semester VARCHAR(20)
);

-- SECTION TABLOSU
CREATE TABLE Section (
    section_id        INT PRIMARY KEY,
    course_id         INT,
    section_year      INT,
    capacity          INT,
    instructor_id     INT,
    section_semester  VARCHAR(20),
    section_time      TIME,
    section_day       CHAR(10),

    FOREIGN KEY (course_id) REFERENCES Course(course_id),
    FOREIGN KEY (instructor_id) REFERENCES Instructor(instructor_id)
);

-- ENROLLMENT TABLOSU (Öğrenci – Section Kaydı + Not)
CREATE TABLE Enrollment (
    enrollment_id        INT PRIMARY KEY,
    student_id           INT,
    section_id           INT,
    grade                VARCHAR(5),
    enrollment_semester  VARCHAR(20),

    FOREIGN KEY (student_id) REFERENCES Student(student_id),
    FOREIGN KEY (section_id) REFERENCES Section(section_id)
);



