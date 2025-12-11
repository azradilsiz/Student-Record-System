package org.example;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MyCoursesFrame extends JFrame {

    private final int studentId;
    private final StudentService studentService;
    private JTable table;
    private DefaultTableModel tableModel;

    public MyCoursesFrame(int studentId) {
        this.studentId = studentId;
        this.studentService = new StudentService();

        initComponents();
        loadCourses();
    }

    // =============== EKRAN BİLEŞENLERİ ===============
    private void initComponents() {
        setTitle("My Courses - Student ID: " + studentId);
        setSize(800, 400);
        setLocationRelativeTo(null);               // ekran ortası
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        // Tablo sütunları
        String[] columnNames = {
                "Enrollment ID",
                "Section ID",
                "Course Name",
                "Instructor",
                "Day",
                "Time",
                "Semester"
        };

        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;   // tabloyu sadece okunur yap
            }
        };

        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);

        // Üst başlık
        JLabel titleLabel = new JLabel("My Courses", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));

        // Alt butonlar
        JButton refreshButton = new JButton("Refresh");
        refreshButton.addActionListener(e -> loadCourses());

        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> dispose());

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(refreshButton);
        bottomPanel.add(closeButton);

        // Layout
        setLayout(new BorderLayout());
        add(titleLabel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    // =============== TABLOYU DB'DEN DOLDUR ===============
    private void loadCourses() {
        tableModel.setRowCount(0); // eski satırları sil

        List<StudentService.CourseEnrollment> list =
                studentService.getCoursesByStudentId(studentId);

        for (StudentService.CourseEnrollment ce : list) {
            Object[] row = {
                    ce.enrollmentId,
                    ce.sectionId,
                    ce.courseName,
                    ce.instructorFullName,
                    ce.day,
                    ce.time,
                    ce.semester
            };
            tableModel.addRow(row);
        }
    }

    // =============== SADECE TEST İÇİN MAIN ===============
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // BURAYA kendi student_id'ni yazdım
            MyCoursesFrame frame = new MyCoursesFrame(220444039);
            frame.setVisible(true);
        });
    }
}
