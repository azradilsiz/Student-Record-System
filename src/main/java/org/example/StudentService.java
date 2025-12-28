package org.example;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentService {

    // UI tarafında mesaj göstermek için kayıt sonucunu tutar
    public enum EnrollStatus {
        SUCCESS,            // Başarılı
        ALREADY_ENROLLED,   // Daha önce kayıtlı
        ERROR               // Hata oluştu
    }

    // Son kayıt işleminin durumunu tutar
    private EnrollStatus lastEnrollStatus = EnrollStatus.SUCCESS;

    // Son kayıt durumunu döndürür
    public EnrollStatus getLastEnrollStatus() {
        return lastEnrollStatus;
    }

    //LOGIN
    public int login(int studentId, String password) {

        String sql = "SELECT student_id FROM Student " +
                "WHERE student_id = ? AND student_password = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // Parametreleri ayarla
            ps.setInt(1, studentId);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                // Eğer kayıt varsa öğrenci ID döndür
                if (rs.next()) {
                    return rs.getInt("student_id");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }

    //STUDENT INFORMATION
    public static class StudentInfo {
        public String name;
        public String surname;
        public String email;
        public Date birthdate;
        public Integer enrollmentYear;
        public String departmentName;

        public StudentInfo(String name, String surname, String email,
                           Date birthdate, Integer enrollmentYear, String departmentName) {
            this.name = name;
            this.surname = surname;
            this.email = email;
            this.birthdate = birthdate;
            this.enrollmentYear = enrollmentYear;
            this.departmentName = departmentName;
        }
    }

    // Öğrenci ID’ye göre öğrenci bilgilerini getirir
    public StudentInfo getStudentInfoById(int studentId) {
        String sql = "SELECT \n" +
                "    s.student_name,\n" +
                "    s.student_surname,\n" +
                "    s.student_email,\n" +
                "    s.birthdate,\n" +
                "    s.enrollment_year,\n" +
                "    d.department_name\n" +
                "FROM Student s\n" +
                "LEFT JOIN Department d ON s.department_id = d.department_id\n" +
                "WHERE s.student_id = ?\n";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            try (ResultSet rs = ps.executeQuery()) {
                // Kayıt bulunduysa StudentInfo nesnesi oluştur
                if (rs.next()) {
                    return new StudentInfo(
                            rs.getString("student_name"),
                            rs.getString("student_surname"),
                            rs.getString("student_email"),
                            rs.getDate("birthdate"),
                            (Integer) rs.getObject("enrollment_year"),
                            rs.getString("department_name")
                    );
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Öğrenci bulunamazsa
        return null;
    }

    // Öğrencinin aldığı ders bilgilerini tutan model
    public static class CourseEnrollment {
        public int enrollmentId;
        public int sectionId;
        public String courseName;
        public int credit;
        public String instructorFullName;
        public String instructorEmail;
        public String office;
        public String day;
        public String time;
        public String semester;

        public CourseEnrollment(int enrollmentId,
                                int sectionId,
                                String courseName,
                                int credit,
                                String instructorFullName,
                                String instructorEmail,
                                String office,
                                String day,
                                String time,
                                String semester) {
            this.enrollmentId = enrollmentId;
            this.sectionId = sectionId;
            this.courseName = courseName;
            this.credit = credit;
            this.instructorFullName = instructorFullName;
            this.instructorEmail = instructorEmail;
            this.office = office;
            this.day = day;
            this.time = time;
            this.semester = semester;
        }
    }

    // Ders section bilgilerini tutan model
    public static class SectionInfo {
        public int sectionId;
        public int courseId;
        public String courseName;
        public int credit;
        public int capacity;
        public String instructorFullName;
        public String day;
        public String time;
        public String semester;

        public SectionInfo(int sectionId,
                           int courseId,
                           String courseName,
                           int credit,
                           int capacity,
                           String instructorFullName,
                           String day,
                           String time,
                           String semester) {
            this.sectionId = sectionId;
            this.courseId = courseId;
            this.courseName = courseName;
            this.credit = credit;
            this.capacity = capacity;
            this.instructorFullName = instructorFullName;
            this.day = day;
            this.time = time;
            this.semester = semester;
        }
    }

    //MY COURSES
    public List<CourseEnrollment> getCoursesByStudentId(int studentId) {
        List<CourseEnrollment> list = new ArrayList<>();

        String sql =
                "SELECT " +
                        " e.enrollment_id, " +
                        " sec.section_id, " +
                        " c.course_name, " +
                        " c.credit, " +
                        " (i.instructor_name + ' ' + i.instructor_surname) AS instructor_fullname, " +
                        " i.instructor_email, " +
                        " i.office, " +
                        " sec.section_day, " +
                        " CONVERT(VARCHAR(5), sec.section_time, 108) AS section_time, " +
                        " sec.section_semester AS section_semester " +
                        "FROM Enrollment e " +
                        "JOIN Section sec ON e.section_id = sec.section_id " +
                        "JOIN Course c ON sec.course_id = c.course_id " +
                        "JOIN Instructor i ON sec.instructor_id = i.instructor_id " +
                        "WHERE e.student_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            try (ResultSet rs = ps.executeQuery()) {
                // Sonuçları listeye ekle
                while (rs.next()) {
                    CourseEnrollment ce = new CourseEnrollment(
                            rs.getInt("enrollment_id"),
                            rs.getInt("section_id"),
                            rs.getString("course_name"),
                            rs.getInt("credit"),
                            rs.getString("instructor_fullname"),
                            rs.getString("instructor_email"),
                            rs.getString("office"),
                            rs.getString("section_day"),
                            rs.getString("section_time"),
                            rs.getString("section_semester")
                    );
                    list.add(ce);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    //ADD COURSE
    public List<SectionInfo> getAllSections() {
        List<SectionInfo> list = new ArrayList<>();

        String sql =
                "SELECT " +
                        "    sec.section_id, " +
                        "    c.course_id, " +
                        "    c.course_name, " +
                        "    c.credit, " +
                        "    sec.capacity, " +
                        "    (i.instructor_name + ' ' + i.instructor_surname) AS instructor_fullname, " +
                        "    sec.section_day, " +
                        "    CONVERT(VARCHAR(5), sec.section_time, 108) AS section_time, " +
                        "    sec.section_semester " +
                        "FROM Section sec " +
                        "JOIN Course c      ON sec.course_id = c.course_id " +
                        "JOIN Instructor i  ON sec.instructor_id = i.instructor_id";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                SectionInfo s = new SectionInfo(
                        rs.getInt("section_id"),
                        rs.getInt("course_id"),
                        rs.getString("course_name"),
                        rs.getInt("credit"),
                        rs.getInt("capacity"),
                        rs.getString("instructor_fullname"),
                        rs.getString("section_day"),
                        rs.getString("section_time"),
                        rs.getString("section_semester")
                );
                list.add(s);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // Öğrenciyi seçilen section’a kaydeder
    public boolean enrollStudentToSection(int studentId, int sectionId, String semester) {
        String sql =
                "INSERT INTO Enrollment (student_id, section_id, grade, enrollment_semester) " +
                        "VALUES (?, ?, NULL, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, studentId);
            ps.setInt(2, sectionId);
            ps.setString(3, semester);

            int affected = ps.executeUpdate();
            if (affected == 1) {
                lastEnrollStatus = EnrollStatus.SUCCESS;
                return true;
            } else {
                lastEnrollStatus = EnrollStatus.ERROR;
                return false;
            }

        } catch (SQLException ex) {
            int code = ex.getErrorCode();
            // SQL Server UNIQUE ihlali:
            // 2627 (constraint) / 2601 (unique index)
            if (code == 2627 || code == 2601) {
                lastEnrollStatus = EnrollStatus.ALREADY_ENROLLED;
                return false;
            }

            ex.printStackTrace();
            lastEnrollStatus = EnrollStatus.ERROR;
            return false;

        } catch (Exception e) {
            e.printStackTrace();
            lastEnrollStatus = EnrollStatus.ERROR;
            return false;
        }
    }

    //DROP COURSE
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
