package org.example;

import javax.swing.*;
import java.awt.*;

public class StudentPanelFrame extends JFrame {

    private final int studentId; // ID of the currently logged-in student

    public StudentPanelFrame(int studentId) {
        this.studentId = studentId;
        initComponents(); // Initialize all UI components
    }

    private void initComponents() {
        // Frame settings
        setTitle("Student Panel - ID: " + studentId);
        setSize(500, 400);
        setLocationRelativeTo(null); // Center the window on screen
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Header title label
        JLabel lblTitle = new JLabel("Student Panel", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 22));

        // Footer label showing logged-in student information
        JLabel lblInfo = new JLabel("Logged in as Student ID: " + studentId, SwingConstants.CENTER);

        // Main action buttons
        JButton btnStudentInfo = new JButton("Student Information");
        JButton btnMyCourses = new JButton("My Courses");
        JButton btnAddCourse = new JButton("Add Course");
        JButton btnDropCourse = new JButton("Drop Course");
        JButton btnLogout = new JButton("Logout");

        // Button actions (open related screens)
        btnStudentInfo.addActionListener(e ->
                new StudentInformation(studentId).setVisible(true)
        );

        btnMyCourses.addActionListener(e -> openMyCourses());
        btnAddCourse.addActionListener(e -> openAddCourse());
        btnDropCourse.addActionListener(e -> openDropCourse());
        btnLogout.addActionListener(e -> logout());

        // Set consistent button size
        Dimension buttonSize = new Dimension(250, 50);
        JButton[] buttons = {
                btnStudentInfo, btnMyCourses, btnAddCourse, btnDropCourse, btnLogout
        };

        for (JButton button : buttons) {
            button.setPreferredSize(buttonSize);
            button.setMaximumSize(buttonSize);
            button.setAlignmentX(Component.CENTER_ALIGNMENT);
        }

        // Vertical layout for buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));

        buttonPanel.add(btnStudentInfo);
        buttonPanel.add(Box.createVerticalStrut(10));
        buttonPanel.add(btnMyCourses);
        buttonPanel.add(Box.createVerticalStrut(10));
        buttonPanel.add(btnAddCourse);
        buttonPanel.add(Box.createVerticalStrut(10));
        buttonPanel.add(btnDropCourse);
        buttonPanel.add(Box.createVerticalStrut(10));
        buttonPanel.add(btnLogout);

        // Center panel to keep buttons aligned
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.add(buttonPanel);

        // Frame layout
        setLayout(new BorderLayout(10, 10));
        add(lblTitle, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
        add(lblInfo, BorderLayout.SOUTH);
    }

    private void openMyCourses() {
        // Open "My Courses" screen
        new MyCoursesFrame(studentId).setVisible(true);
    }

    private void openAddCourse() {
        // Open "Add Course" screen
        new AddCourseFrame(studentId).setVisible(true);
    }

    private void openDropCourse() {
        // Open "Drop Course" screen
        new DropCourseFrame(studentId).setVisible(true);
    }

    private void logout() {
        // Close the student panel
        dispose();

        // Optional: redirect back to login screen
        // new LoginFrame().setVisible(true);
    }
}