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

        //Header
        JLabel lblTitle = new JLabel("Student Panel", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 22));

        //Footer
        JLabel lblInfo = new JLabel("Logged in as Student ID: " + studentId, SwingConstants.CENTER);

        //Buttons
        JButton btnMyCourses = new JButton("My Courses");
        JButton btnAddCourse = new JButton("Add Course");
        JButton btnDropCourse = new JButton("Drop Course");
        JButton btnLogout    = new JButton("Logout");

        //Actions
        btnMyCourses.addActionListener(e -> openMyCourses());
        btnAddCourse.addActionListener(e -> openAddCourse());
        btnDropCourse.addActionListener(e -> openDropCourse());
        btnLogout.addActionListener(e -> logout());

        //Button Size
        Dimension buttonSize = new Dimension(250, 50);
        btnMyCourses.setPreferredSize(buttonSize);
        btnAddCourse.setPreferredSize(buttonSize);
        btnDropCourse.setPreferredSize(buttonSize);
        btnLogout.setPreferredSize(buttonSize);

        btnMyCourses.setMaximumSize(buttonSize);
        btnAddCourse.setMaximumSize(buttonSize);
        btnDropCourse.setMaximumSize(buttonSize);
        btnLogout.setMaximumSize(buttonSize);

        // Horizontal Button
        btnMyCourses.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnAddCourse.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnDropCourse.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnLogout.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Vertical Button
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
        buttonPanel.add(btnMyCourses);
        buttonPanel.add(Box.createVerticalStrut(10));
        buttonPanel.add(btnAddCourse);
        buttonPanel.add(Box.createVerticalStrut(10));
        buttonPanel.add(btnDropCourse);
        buttonPanel.add(Box.createVerticalStrut(10));
        buttonPanel.add(btnLogout);

        // Center Panel that Centers The Buttons both Horizontally and Vertically
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.add(buttonPanel);

        // Text and Button Positions
        setLayout(new BorderLayout(10, 10));
        add(lblTitle, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
        add(lblInfo, BorderLayout.SOUTH);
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
        dispose();

    }
}
