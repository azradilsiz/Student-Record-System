package org.example;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class AddCourseFrame extends JFrame {

    // Logged-in student's ID
    private final int studentId;

    // Service class used to communicate with the database
    private final StudentService studentService;

    private JTable table;
    private DefaultTableModel tableModel;

    public AddCourseFrame(int studentId) {
        this.studentId = studentId;
        this.studentService = new StudentService();

        initComponents();
        loadSections();
    }

    // Initializes all UI components of the frame
    private void initComponents() {
        setTitle("Add Course");
        setSize(1000, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JLabel titleLabel = new JLabel("Select a Section to Enroll", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));

        // Table column headers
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

        // Table model where cells are not editable by the user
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

    // Loads all available sections from the database into the table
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

    // Handles the course enrollment process for the selected section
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