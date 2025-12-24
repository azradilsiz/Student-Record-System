package org.example;

import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;

public class StudentInformation extends JFrame {

    private final int studentId;                 // Selected student's ID
    private final StudentService studentService; // Service layer to fetch student info from database

    // Labels used to display student information values
    private JLabel lblDepartmentValue;
    private JLabel lblNameValue;
    private JLabel lblSurnameValue;
    private JLabel lblEmailValue;
    private JLabel lblBirthdateValue;
    private JLabel lblEnrollmentYearValue;

    public StudentInformation(int studentId) {
        this.studentId = studentId;
        this.studentService = new StudentService();

        initComponents();   // Initialize UI components
        loadStudentInfo();  // Load student data into labels
    }

    private void initComponents() {
        // Frame settings
        setTitle("Student Information - ID: " + studentId);
        setSize(500, 320);
        setLocationRelativeTo(null); // Center the window
        setDefaultCloseOperation(DISPOSE_ON_CLOSE); // Close only this frame

        // Page title
        JLabel title = new JLabel("Student Information", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));

        // Form panel using GridBagLayout for aligned rows
        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;

        // Static labels (left column)
        gbc.gridx = 0; gbc.gridy = 0;
        form.add(new JLabel("Name:"), gbc);

        gbc.gridy++;
        form.add(new JLabel("Surname:"), gbc);

        gbc.gridy++;
        form.add(new JLabel("Email:"), gbc);

        gbc.gridy++;
        form.add(new JLabel("Birthdate:"), gbc);

        gbc.gridy++;
        form.add(new JLabel("Enrollment Year:"), gbc);

        gbc.gridy++;
        form.add(new JLabel("Department:"), gbc);

        // Dynamic value labels (right column)
        gbc.gridx = 1; gbc.gridy = 0;
        lblNameValue = new JLabel("-");
        form.add(lblNameValue, gbc);

        gbc.gridy++;
        lblSurnameValue = new JLabel("-");
        form.add(lblSurnameValue, gbc);

        gbc.gridy++;
        lblEmailValue = new JLabel("-");
        form.add(lblEmailValue, gbc);

        gbc.gridy++;
        lblBirthdateValue = new JLabel("-");
        form.add(lblBirthdateValue, gbc);

        gbc.gridy++;
        lblEnrollmentYearValue = new JLabel("-");
        form.add(lblEnrollmentYearValue, gbc);

        gbc.gridy++;
        lblDepartmentValue = new JLabel("-");
        form.add(lblDepartmentValue, gbc);

        // Close button
        JButton btnClose = new JButton("Close");
        btnClose.addActionListener(e -> dispose());

        JPanel bottom = new JPanel();
        bottom.add(btnClose);

        // Layout setup
        setLayout(new BorderLayout());
        add(title, BorderLayout.NORTH);
        add(form, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);
    }

    private void loadStudentInfo() {
        // Fetch student information from service layer
        StudentService.StudentInfo info = studentService.getStudentInfoById(studentId);

        // If student data cannot be retrieved, show error message
        if (info == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Student information could not be loaded.",
                    "ERROR",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        // Safely set text values (use "-" if data is missing)
        lblNameValue.setText(info.name != null ? info.name : "-");
        lblSurnameValue.setText(info.surname != null ? info.surname : "-");
        lblEmailValue.setText(info.email != null ? info.email : "-");
        lblDepartmentValue.setText(info.departmentName != null ? info.departmentName : "-");

        // Format birthdate if it exists
        if (info.birthdate != null) {
            SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy");
            lblBirthdateValue.setText(sdf.format(info.birthdate));
        } else {
            lblBirthdateValue.setText("-");
        }

        // Enrollment year
        lblEnrollmentYearValue.setText(
                info.enrollmentYear != null ? String.valueOf(info.enrollmentYear) : "-"
        );
    }
}