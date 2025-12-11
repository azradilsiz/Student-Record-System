package org.example;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class DropCourseFrame extends JFrame {

    private final int studentId;
    private final StudentService studentService;

    private JTable table;
    private DefaultTableModel tableModel;

    public DropCourseFrame(int studentId) {
        this.studentId = studentId;
        this.studentService = new StudentService();

        initComponents();
        loadCourses();
    }

    private void initComponents() {
        setTitle("Drop Course - Student ID: " + studentId);
        setSize(800, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        String[] columnNames = {
                "Enrollment ID",
                "Section ID",
                "Course Name",
                "Instructor",
                "Day",
                "Time",
                "Semester"
        };

        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;   // sadece okunur
            }
        };

        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);

        JLabel titleLabel = new JLabel("Select a course to drop", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));

        JButton btnDrop = new JButton("Drop Selected Course");
        btnDrop.addActionListener(e -> onDropSelectedCourse());

        JButton btnRefresh = new JButton("Refresh");
        btnRefresh.addActionListener(e -> loadCourses());

        JButton btnClose = new JButton("Close");
        btnClose.addActionListener(e -> dispose());

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(btnDrop);
        bottomPanel.add(btnRefresh);
        bottomPanel.add(btnClose);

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
                    ce.instructorFullName,
                    ce.day,
                    ce.time,
                    ce.semester
            };
            tableModel.addRow(row);
        }
    }

    private void onDropSelectedCourse() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select the course you wish to drop.",
                    "WARNING",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        // İlk kolon: Enrollment ID
        int enrollmentId = (int) tableModel.getValueAt(selectedRow, 0);

        int confirm = JOptionPane.showConfirmDialog(this,
                "You are about to drop this course. Are you sure?",
                "Onay",
                JOptionPane.YES_NO_OPTION);

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        boolean success = studentService.dropEnrollment(enrollmentId);

        if (success) {
            JOptionPane.showMessageDialog(this,
                    "The course was successfully completed.",
                    "Successful",
                    JOptionPane.INFORMATION_MESSAGE);
            loadCourses();  // tabloyu yenile
        } else {
            JOptionPane.showMessageDialog(this,
                    "An error occurred while leaving the class.",
                    "ERROR",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // Test için:
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            DropCourseFrame frame = new DropCourseFrame(220444039);
            frame.setVisible(true);
        });
    }
}
