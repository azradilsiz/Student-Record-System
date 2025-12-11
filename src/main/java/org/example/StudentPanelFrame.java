package org.example;

import javax.swing.*;
import java.awt.*;

public class StudentPanelFrame extends JFrame {

    private final int studentId;

    public StudentPanelFrame(int studentId) {
        this.studentId = studentId;
        initComponents();
    }

    private void initComponents() {
        setTitle("Student Panel - Student ID: " + studentId);
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Üst başlık
        JLabel lblTitle = new JLabel("Student Panel", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 22));

        // Alt bilgi
        JLabel lblInfo = new JLabel("Logged in as Student ID: " + studentId, SwingConstants.CENTER);

        // Butonlar
        JButton btnMyCourses = new JButton("My Courses");
        JButton btnAddCourse = new JButton("Add Course");
        JButton btnDropCourse = new JButton("Drop Course");
        JButton btnLogout    = new JButton("Logout");

        // Actionlar
        btnMyCourses.addActionListener(e -> openMyCourses());
        btnAddCourse.addActionListener(e -> openAddCourse());
        btnDropCourse.addActionListener(e -> openDropCourse());
        btnLogout.addActionListener(e -> logout());

        // BUTON BOYUTU
        Dimension buttonSize = new Dimension(200, 50);
        btnMyCourses.setMaximumSize(buttonSize);
        btnAddCourse.setMaximumSize(buttonSize);
        btnDropCourse.setMaximumSize(buttonSize);
        btnLogout.setMaximumSize(buttonSize);

        // Yatay ortalama
        btnMyCourses.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnAddCourse.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnDropCourse.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnLogout.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Dikey buton paneli
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
        buttonPanel.add(btnMyCourses);
        buttonPanel.add(Box.createVerticalStrut(10));
        buttonPanel.add(btnAddCourse);
        buttonPanel.add(Box.createVerticalStrut(10));
        buttonPanel.add(btnDropCourse);
        buttonPanel.add(Box.createVerticalStrut(10));
        buttonPanel.add(btnLogout);

        // --- BUTONLARI TAM ORTAYA ALAN PANEL ---
        JPanel centerPanel = new JPanel(new GridBagLayout());  // HEM yatay hem dikey ortalama
        centerPanel.add(buttonPanel);

// --- ANA LAYOUT ---
        setLayout(new BorderLayout(10, 10));
        add(lblTitle, BorderLayout.NORTH);   // ÜSTTE KALIR
        add(centerPanel, BorderLayout.CENTER); // ORTADA BUTONLAR
        add(lblInfo, BorderLayout.SOUTH);     // ALTTA KALIR
    }

    private void openMyCourses() {
        // Senin yazdığın MyCoursesFrame
        MyCoursesFrame frame = new MyCoursesFrame(studentId);
        frame.setVisible(true);
    }

    private void openAddCourse() {
        // Seçerek ekleme yaptığımız yeni AddCourseFrame
        AddCourseFrame frame = new AddCourseFrame(studentId);
        frame.setVisible(true);
    }

    private void openDropCourse() {
        // Tablo üzerinden ders bırakan DropCourseFrame
        DropCourseFrame frame = new DropCourseFrame(studentId);
        frame.setVisible(true);
    }

    private void logout() {
        // Şimdilik sadece paneli kapatıyoruz.
        // İstersen burada LoginFrame'i tekrar açabilirsin.
        dispose();
        // Örn:
        // new LoginFrame().setVisible(true);
    }

    // Test için tek başına çalıştırmak istersen:
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // Buraya test amaçlı id verdim, normalde Login'den gelecek
            StudentPanelFrame frame = new StudentPanelFrame(220444039);
            frame.setVisible(true);
        });
    }
}
