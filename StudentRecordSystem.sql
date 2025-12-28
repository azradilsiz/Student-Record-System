CREATE DATABASE StudentRecordSystem;
GO
USE StudentRecordSystem;
GO
--DEPARTMENT TABLE
CREATE TABLE Department (
                            department_id   INT PRIMARY KEY,
                            department_name VARCHAR(50) NOT NULL
);

-- STUDENT TABLE
CREATE TABLE Student (
                         student_id       INT PRIMARY KEY,
                         student_name     NVARCHAR(20) NOT NULL,
                         student_surname  NVARCHAR(20) NOT NULL,
                         student_email    CHAR(22),
                         student_password VARCHAR(20) NOT NULL,
                         birthdate        DATE,
                         department_id    INT,
                         enrollment_year  INT,

                         FOREIGN KEY (department_id) REFERENCES Department(department_id)
);

-- INSTRUCTOR TABLE
CREATE TABLE Instructor (
                            instructor_id       INT PRIMARY KEY,
                            instructor_name     NVARCHAR(20) NOT NULL,
                            instructor_surname  NVARCHAR(20) NOT NULL,
                            instructor_email    VARCHAR(50),
                            office              VARCHAR(10)
);

-- COURSE TABLE
CREATE TABLE Course (
                        course_id       INT PRIMARY KEY,
                        course_name     VARCHAR(50) NOT NULL,
                        credit          INT,
                        course_semester VARCHAR(20)
);

-- SECTION TABLE
CREATE TABLE Section (
                         section_id        INT PRIMARY KEY,
                         course_id         INT,
                         section_year      INT,
                         capacity          INT,
                         instructor_id     INT,
                         section_semester  VARCHAR(10),
                         section_time      TIME,
                         section_day       VARCHAR(10),

                         FOREIGN KEY (course_id) REFERENCES Course(course_id),
                         FOREIGN KEY (instructor_id) REFERENCES Instructor(instructor_id)
);

-- ENROLLMENT TABLE
CREATE TABLE Enrollment (
                            enrollment_id INT IDENTITY(1,1) PRIMARY KEY,
                            student_id INT NOT NULL,
                            section_id INT NOT NULL,
                            grade VARCHAR(3) NULL,
                            enrollment_semester VARCHAR(20) NOT NULL,
                            FOREIGN KEY (student_id) REFERENCES Student(student_id),
                            FOREIGN KEY (section_id) REFERENCES Section(section_id),
                            UNIQUE (student_id, section_id)
);
GO
CREATE OR ALTER PROCEDURE sp_EnrollStudentToSection
    @student_id INT,
    @section_id INT,
    @enrollment_semester VARCHAR(20)
AS
BEGIN
    INSERT INTO Enrollment (student_id, section_id, grade, enrollment_semester)
    VALUES (@student_id, @section_id, NULL, @enrollment_semester);
END
GO

INSERT INTO Department VALUES (444, 'Computer Engineering');
INSERT INTO Department VALUES (222, 'Electrical and Electronics Engineering');
INSERT INTO Department VALUES (446, 'Software Engineering');

INSERT INTO Student (student_id, student_name, student_surname, student_email, student_password, birthdate, department_id, enrollment_year)
VALUES (220444039, 'Azra', 'Dilsiz', 's220444039@stu.thk.edu.tr', 'azrad0807', '2004-06-17', 444, 2022),
       (230446002,'Ali','Yılmaz','s230446002@stu.thk.edu.tr','1234','2003-08-01',446,2023),
       (240222006,'Zeynep','Kara','s240222006@stu.thk.edu.tr','5678','2005-09-22',222,2024),
       (220444049,'Öykü','Uygur','s220444049@stu.thk.edu.tr','oyku0808','2004-10-01',444,2022),
       (220444057,'Tuana','Ay','s220444057@stu.thk.edu.tr','tuana1835','2004-05-27',444,2022) ;


INSERT INTO Course(course_id , course_name,credit, course_semester)
VALUES (301, 'Database Systems', 4, '5'),
       (201,'Digital Logic Design',4,'3'),
       (101,'Introduction to Programming',3,'1');

INSERT INTO Instructor(instructor_id, instructor_name, instructor_surname, instructor_email, office)
VALUES (4440301, 'Şadi', 'Şehab', 'salshehabi@thk.edu.tr', 'B-201'),
       (2220201,'Hasan', 'Aksoy','haksoy@thk.edu.tr','B-101'),
       (4460101,'Ziya','Karakaya','zkarakaya@thk.edu.tr','B-401');

INSERT INTO Section VALUES (1, 301, 2025, 80, 4440301, 'FALL', '09:40:00', 'Thursday'),
                           (2,201,2025,40,2220201,'FALL','10:40:00','Tuesday'),
                           (3,101,2025,100,4460101,'FALL','13:40:00','Wednesday');