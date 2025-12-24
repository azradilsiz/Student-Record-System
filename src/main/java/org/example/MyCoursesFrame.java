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

    private void initComponents() {
        setTitle("My Courses - Student ID: " + studentId);
        setSize(800, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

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

        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // tablo sadece okunur
            }
        };

        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);

        JLabel titleLabel = new JLabel("My Courses", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));

        JButton refreshButton = new JButton("Refresh");
        refreshButton.addActionListener(e -> loadCourses());

        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> dispose());

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(refreshButton);
        bottomPanel.add(closeButton);

        setLayout(new BorderLayout());
        add(titleLabel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void loadCourses() {
        tableModel.setRowCount(0);

        List<StudentService.CourseEnrollment> list =
                studentService.getCoursesByStudentId(studentId);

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
