package org.example;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MyCoursesFrame extends JFrame {

    private final int studentId;               // Logged-in student's ID (used to fetch their enrollments)
    private final StudentService studentService; // Service layer for pulling course/enrollment data from DB
    private JTable table;                      // Table UI component
    private DefaultTableModel tableModel;      // Table model that holds row/column data

    public MyCoursesFrame(int studentId) {
        this.studentId = studentId;
        this.studentService = new StudentService();

        initComponents(); // Build UI components (table, buttons, layout)
        loadCourses();    // Load student's courses into the table initially
    }

    private void initComponents() {
        // Basic frame settings
        setTitle("My Courses - Student ID: " + studentId);
        setSize(800, 400);
        setLocationRelativeTo(null); // Center the window on screen
        setDefaultCloseOperation(DISPOSE_ON_CLOSE); // Close only this window (do not exit the whole app)

        // Column names for the table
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

        // Create table model (0 rows at start), and make the table read-only
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Table is read-only
            }
        };

        // Create JTable and attach it to a scroll pane
        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);

        // Page title label
        JLabel titleLabel = new JLabel("My Courses", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));

        // Refresh button re-fetches the data and re-fills the table
        JButton refreshButton = new JButton("Refresh");
        refreshButton.addActionListener(e -> loadCourses());

        // Close button just closes this frame
        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> dispose());

        // Bottom panel for buttons
        JPanel bottomPanel = new JPanel();
        bottomPanel.add(refreshButton);
        bottomPanel.add(closeButton);

        // Layout setup
        setLayout(new BorderLayout());
        add(titleLabel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void loadCourses() {
        // Clear existing rows before reloading (prevents duplicates)
        tableModel.setRowCount(0);

        // Get course enrollments for this student from the service layer
        List<StudentService.CourseEnrollment> list =
                studentService.getCoursesByStudentId(studentId);

        // Add each enrollment as a row in the table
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