package org.example;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class AddCourseFrame extends JFrame {

    // Giriş yapmış öğrencinin ID bilgisi
    private final int studentId;

    // Veritabanı ile iletişim kurmak için kullanılan servis sınıfı
    private final StudentService studentService;

    private JTable table;
    private DefaultTableModel tableModel;

    public AddCourseFrame(int studentId) {
        this.studentId = studentId;
        this.studentService = new StudentService();

        initComponents();
        loadSections();
    }

    // Frame içindeki tüm arayüz bileşenlerini başlatır
    private void initComponents() {
        setTitle("Add Course");
        setSize(1000, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JLabel titleLabel = new JLabel("Select a Section to Enroll", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));

        // Tablo sütun başlıkları
        String[] columns = {
                "Section ID",
                "Course ID",
                "Course Name",
                "Credit",
                "Capacity",
                "Instructor",
                "Day",
                "Time",
                "Semester"
        };

        // Kullanıcının hücreleri düzenleyemeyeceği tablo modeli
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };

        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);

        JButton btnAdd = new JButton("Add Selected Course");
        JButton btnRefresh = new JButton("Refresh");
        JButton btnClose = new JButton("Close");

        btnAdd.addActionListener(e -> onAddSelectedCourse());
        btnRefresh.addActionListener(e -> loadSections());
        btnClose.addActionListener(e -> dispose());

        JPanel bottom = new JPanel();
        bottom.add(btnAdd);
        bottom.add(btnRefresh);
        bottom.add(btnClose);

        setLayout(new BorderLayout());
        add(titleLabel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);
    }

    // Veritabanındaki tüm uygun ders şubelerini tabloya yükler
    private void loadSections() {
        tableModel.setRowCount(0);

        List<StudentService.SectionInfo> list = studentService.getAllSections();

        for (StudentService.SectionInfo s : list) {
            tableModel.addRow(new Object[]{
                    s.sectionId,
                    s.courseId,
                    s.courseName,
                    s.credit,
                    s.capacity,
                    s.instructorFullName,
                    s.day,
                    s.time,
                    s.semester
            });
        }
    }

    // Seçilen ders şubesi için kayıt (enrollment) işlemini gerçekleştirir
    private void onAddSelectedCourse() {
        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "You must select a course first.");
            return;
        }

        int sectionId = (int) tableModel.getValueAt(row, 0);
        String semester = (String) tableModel.getValueAt(row, 8);

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "You are about to enroll in this course. Do you want to continue?",
                "Confirmation",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) return;

        boolean success = studentService.enrollStudentToSection(studentId, sectionId, semester);

        if (success) {
            JOptionPane.showMessageDialog(this, "Course successfully added.");
        } else if (studentService.getLastEnrollStatus()
                == StudentService.EnrollStatus.ALREADY_ENROLLED) {
            JOptionPane.showMessageDialog(
                    this,
                    "You are already enrolled in this course.",
                    "Warning",
                    JOptionPane.WARNING_MESSAGE
            );
        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "An error occurred while enrolling in the course.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
