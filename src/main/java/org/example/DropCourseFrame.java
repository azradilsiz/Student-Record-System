package org.example;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class DropCourseFrame extends JFrame {

    // Öğrencinin ID bilgisi
    private final int studentId;

    // Öğrenci işlemlerini yöneten servis sınıfı
    private final StudentService studentService;

    // Derslerin listeleneceği tablo
    private JTable table;

    // Tablo için kullanılan model
    private DefaultTableModel tableModel;

    // Frame constructor'ı
    public DropCourseFrame(int studentId) {
        this.studentId = studentId;
        this.studentService = new StudentService();

        // Arayüz bileşenlerini oluştur
        initComponents();

        // Öğrencinin aldığı dersleri yükle
        loadCourses();
    }

    // Swing bileşenlerinin oluşturulduğu metot
    private void initComponents() {
        setTitle("Drop Course - Student ID: " + studentId);
        setSize(800, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        // Tablo kolon başlıkları
        String[] columnNames = {
                "Enrollment ID",
                "Section ID",
                "Course Name",
                "Instructor",
                "Day",
                "Time",
                "Semester"
        };

        // Tablo modeli
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        // Tablo ve scroll pane
        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);

        // Üst başlık etiketi
        JLabel titleLabel = new JLabel("Select a course to drop", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));

        // Seçili dersi bırakma butonu
        JButton btnDrop = new JButton("Drop Selected Course");
        btnDrop.addActionListener(e -> onDropSelectedCourse());

        // Ders listesini yenileme butonu
        JButton btnRefresh = new JButton("Refresh");
        btnRefresh.addActionListener(e -> loadCourses());

        // Pencereyi kapatma butonu
        JButton btnClose = new JButton("Close");
        btnClose.addActionListener(e -> dispose());

        // Alt panel
        JPanel bottomPanel = new JPanel();
        bottomPanel.add(btnDrop);
        bottomPanel.add(btnRefresh);
        bottomPanel.add(btnClose);

        // Ana yerleşim düzeni
        setLayout(new BorderLayout());
        add(titleLabel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    // Öğrencinin kayıtlı olduğu dersleri tabloya yükler
    private void loadCourses() {
        // Tabloyu temizle
        tableModel.setRowCount(0);

        // Öğrencinin aldığı dersleri servisten getir
        List<StudentService.CourseEnrollment> list =
                studentService.getCoursesByStudentId(studentId);

        // Dersleri tabloya ekle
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

    // Seçilen dersi bırakma işlemi
    private void onDropSelectedCourse() {
        int selectedRow = table.getSelectedRow();

        // Ders seçilmemişse uyarı ver
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select the course you wish to drop.",
                    "WARNING",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Seçilen dersin enrollment ID'sini al
        int enrollmentId = (int) tableModel.getValueAt(selectedRow, 0);

        // Kullanıcıdan onay al
        int confirm = JOptionPane.showConfirmDialog(this,
                "You are about to drop this course. Are you sure?",
                "Approve",
                JOptionPane.YES_NO_OPTION);

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        // Dersi bırakma işlemi
        boolean success = studentService.dropEnrollment(enrollmentId);

        // İşlem sonucuna göre mesaj göster
        if (success) {
            JOptionPane.showMessageDialog(this,
                    "The course was successfully completed.",
                    "Successful",
                    JOptionPane.INFORMATION_MESSAGE);

            // Tabloyu güncelle
            loadCourses();
        } else {
            JOptionPane.showMessageDialog(this,
                    "An error occurred while leaving the class.",
                    "ERROR",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}
