package org.example;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MyCoursesFrame extends JFrame {

    // Giriş yapmış olan öğrencinin ID bilgisi
    private final int studentId;

    // Ders ve kayıt bilgilerini veritabanından almak için servis katmanı
    private final StudentService studentService;

    // Derslerin listeleneceği tablo bileşeni
    private JTable table;

    // Tablo satır ve sütun verilerini tutan model
    private DefaultTableModel tableModel;

    // Constructor
    public MyCoursesFrame(int studentId) {
        this.studentId = studentId;
        this.studentService = new StudentService();

        initComponents(); // Arayüz bileşenlerini oluştur
        loadCourses();    // Öğrencinin derslerini tabloya yükle
    }

    private void initComponents() {
        // Frame temel ayarları
        setTitle("My Courses - Student ID: " + studentId);
        setSize(1000, 600);
        setLocationRelativeTo(null); // Pencereyi ekranın ortasına yerleştir
        setDefaultCloseOperation(DISPOSE_ON_CLOSE); // Sadece bu pencereyi kapat

        // Tablo sütun başlıkları
        String[] columnNames = {
                "Enrollment ID",
                "Section ID",
                "Course Name",
                "Credit",
                "Instructor",
                "Instructor Email",
                "Office",
                "Day",
                "Time",
                "Semester"
        };

        // Tablo modeli
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Tablo sadece okunabilir
            }
        };

        // JTable oluştur ve scroll pane içine ekle
        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);

        // Sayfa başlığı
        JLabel titleLabel = new JLabel("My Courses", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));

        JButton refreshButton = new JButton("Refresh");
        refreshButton.addActionListener(e -> loadCourses());

        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> dispose());

        // Alt panel
        JPanel bottomPanel = new JPanel();
        bottomPanel.add(refreshButton);
        bottomPanel.add(closeButton);

        // Genel yerleşim düzeni
        setLayout(new BorderLayout());
        add(titleLabel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void loadCourses() {
        // Mevcut satırları temizle
        tableModel.setRowCount(0);

        // Öğrencinin aldığı dersleri servis katmanından al
        List<StudentService.CourseEnrollment> list =
                studentService.getCoursesByStudentId(studentId);

        // Her dersi tabloya satır olarak ekle
        for (StudentService.CourseEnrollment ce : list) {
            Object[] row = {
                    ce.enrollmentId,
                    ce.sectionId,
                    ce.courseName,
                    ce.credit,
                    ce.instructorFullName,
                    ce.instructorEmail,
                    ce.office,
                    ce.day,
                    ce.time,
                    ce.semester
            };
            tableModel.addRow(row);
        }
    }
}
