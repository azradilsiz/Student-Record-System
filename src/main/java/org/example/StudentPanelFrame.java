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
        setTitle("Student Panel - ID: " + studentId);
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

        // --- ACTIONLAR ---
        btnMyCourses.addActionListener(e -> openMyCourses());
        btnAddCourse.addActionListener(e -> openAddCourse());
        btnDropCourse.addActionListener(e -> openDropCourse());
        btnLogout.addActionListener(e -> logout());

        // --- BUTON BOYUTU ---
        Dimension buttonSize = new Dimension(250, 50);
        btnMyCourses.setPreferredSize(buttonSize);
        btnAddCourse.setPreferredSize(buttonSize);
        btnDropCourse.setPreferredSize(buttonSize);
        btnLogout.setPreferredSize(buttonSize);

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

        // Butonları hem yatay hem dikey ortalayan center panel
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.add(buttonPanel);

        // Ana layout
        setLayout(new BorderLayout(10, 10));
        add(lblTitle, BorderLayout.NORTH);      // üstte
        add(centerPanel, BorderLayout.CENTER);  // ortada butonlar
        add(lblInfo, BorderLayout.SOUTH);       // altta
    }

    private void openMyCourses() {
        new MyCoursesFrame(studentId).setVisible(true);
    }

    private void openAddCourse() {
        new AddCourseFrame(studentId).setVisible(true);
    }

    private void openDropCourse() {
        new DropCourseFrame(studentId).setVisible(true);
    }

    private void logout() {
        dispose();   // paneli kapat
        // istersen burada new LoginFrame().setVisible(true); diyebilirsin
    }
}
