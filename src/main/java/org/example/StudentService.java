package org.example;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentService {

    // Doğru girişte student_id döner, yanlışsa -1
    public int login(int studentId, String password) {

        String sql = "SELECT student_id FROM Student " +
                "WHERE student_id = ? AND student_password = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, studentId);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("student_id");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return -1;
    }

    // DTO for "My Courses" table
    public static class CourseEnrollment {
        public int enrollmentId;
        public int sectionId;
        public String courseName;
        public String instructorFullName;
        public String day;
        public String time;
        public String semester;

        public CourseEnrollment(int enrollmentId,
                                int sectionId,
                                String courseName,
                                String instructorFullName,
                                String day,
                                String time,
                                String semester) {
            this.enrollmentId = enrollmentId;
            this.sectionId = sectionId;
            this.courseName = courseName;
            this.instructorFullName = instructorFullName;
            this.day = day;
            this.time = time;
            this.semester = semester;
        }
    }

    // ✅ YENİ EKLEDİĞİMİZ DTO — Section listesi için
    public static class SectionInfo {
        public int sectionId;
        public String courseName;
        public String instructorFullName;
        public String day;
        public String time;
        public String semester;

        public SectionInfo(int sectionId,
                           String courseName,
                           String instructorFullName,
                           String day,
                           String time,
                           String semester) {
            this.sectionId = sectionId;
            this.courseName = courseName;
            this.instructorFullName = instructorFullName;
            this.day = day;
            this.time = time;
            this.semester = semester;
        }
    }

    // Öğrencinin aldığı dersler
    public List<CourseEnrollment> getCoursesByStudentId(int studentId) {
        List<CourseEnrollment> list = new ArrayList<>();

        String sql =
                "SELECT e.enrollment_id, " +
                        "sec.section_id, " +
                        "c.course_name, " +
                        "(i.instructor_name + ' ' + i.instructor_surname) AS instructor_fullname, " +
                        "sec.section_day, " +
                        "CONVERT(varchar(5), sec.section_time, 108) AS section_time, " +
                        "sec.section_semester " +
                        "FROM Enrollment e " +
                        "JOIN Section sec ON e.section_id = sec.section_id " +
                        "JOIN Course c ON sec.course_id = c.course_id " +
                        "JOIN Instructor i ON sec.instructor_id = i.instructor_id " +
                        "WHERE e.student_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new CourseEnrollment(
                        rs.getInt("enrollment_id"),
                        rs.getInt("section_id"),
                        rs.getString("course_name"),
                        rs.getString("instructor_fullname"),
                        rs.getString("section_day"),
                        rs.getString("section_time"),
                        rs.getString("section_semester")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // ✅ YENİ EKLENEN METOT — AddCourseFrame için section listesi
    public List<SectionInfo> getAllSections() {
        List<SectionInfo> list = new ArrayList<>();

        String sql =
                "SELECT sec.section_id, " +
                        "c.course_name, " +
                        "(i.instructor_name + ' ' + i.instructor_surname) AS instructor_fullname, " +
                        "sec.section_day, " +
                        "CONVERT(varchar(5), sec.section_time, 108) AS section_time, " +
                        "sec.section_semester " +
                        "FROM Section sec " +
                        "JOIN Course c ON sec.course_id = c.course_id " +
                        "JOIN Instructor i ON sec.instructor_id = i.instructor_id";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new SectionInfo(
                        rs.getInt("section_id"),
                        rs.getString("course_name"),
                        rs.getString("instructor_fullname"),
                        rs.getString("section_day"),
                        rs.getString("section_time"),
                        rs.getString("section_semester")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // Öğrenci → Section ekleme
    public boolean enrollStudentToSection(int studentId, int sectionId, String semester) {
        String sql =
                "INSERT INTO Enrollment (student_id, section_id, grade, enrollment_semester) " +
                        "VALUES (?, ?, NULL, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, studentId);
            ps.setInt(2, sectionId);
            ps.setString(3, semester);

            return ps.executeUpdate() == 1;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Ders bırakma
    public boolean dropEnrollment(int enrollmentId) {
        String sql = "DELETE FROM Enrollment WHERE enrollment_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, enrollmentId);
            return ps.executeUpdate() == 1;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}

