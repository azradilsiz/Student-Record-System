CREATE DATABASE StudentRecordSystem;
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
INSERT INTO Student (student_id, student_name, student_surname, student_email, student_password, birthdate, department_id, enrollment_year)
VALUES (220444039, 'Azra', 'Dilsiz', 's220444039@stu.thk.edu.tr', 'azrad0807', '2004-06-17', 444, 2022),
       (230446002,'Ali',N'Yılmaz','s230446002@stu.thk.edu.tr','1234','2003-08-01',446,2023),
       (240222006,'Zeynep','Kara','s240222006@stu.thk.edu.tr','5678','2005-09-22',222,2024),
       (220444049,N'Öykü','Uygur','s220444049@stu.thk.edu.tr','oyku0808','2004-10-01',444,2022),
       (220444057,'Tuana','Ay','s220444057@stu.thk.edu.tr','tuana1835','2004-05-27',444,2022) ;


INSERT INTO Department VALUES (444, 'Computer Engineering');
INSERT INTO Department VALUES (222, 'Electrical and Electronics Engineering');
INSERT INTO Department VALUES (446, 'Software Engineering');

INSERT INTO Course(course_id , course_name,credit, course_semester)
VALUES (301, 'Database Systems', 4, '5'),
       (201,'Digital Logic Design',4,'3'),
       (101,'Introduction to Programming',3,'1');

INSERT INTO Instructor(instructor_id, instructor_name, instructor_surname, instructor_email, office)
VALUES (4440301, N'Şadi', N'Şehab', 'salshehabi@thk.edu.tr', 'B-201'),
       (2220201,'Hasan', 'Aksoy','haksoy@thk.edu.tr','B-101'),
       (4460101,'Ziya','Karakaya','zkarakaya@thk.edu.tr','B-401');

INSERT INTO Section VALUES (1, 301, 2025, 80, 4440301, 'FALL', '09:40:00', 'Thursday'),
                           (2,201,2025,40,2220201,'FALL','10:40','Tuesday'),
                           (3,101,2025,100,4460101,'FALL','13:40','Wednesday');

INSERT INTO Enrollment (enrollment_id, student_id, section_id, grade, enrollment_semester)
VALUES (1, 220444039,1, NULL, 'Fall 2025'),
       (2,240222006,2,60,'FALL 2025'),
       (3,230446002,3,30,'FALL 2025'),
       (4,220444049,1,NULL,'FALL 2025'),
       (5,220444057,1,NULL,'FALL 2025');
SELECT*FROM Department ;
SELECT*FROM Student;
SELECT*FROM Course;
SELECT*FROM Section;
SELECT*FROM Instructor;
SELECT*FROM Enrollment;
