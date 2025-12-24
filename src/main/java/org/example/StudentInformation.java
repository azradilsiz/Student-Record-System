package org.example;

import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;

public class StudentInformation extends JFrame {

    private final int studentId;
    private final StudentService studentService;
    private JLabel lblDepartmentValue;

    private JLabel lblNameValue;
    private JLabel lblSurnameValue;
    private JLabel lblEmailValue;
    private JLabel lblBirthdateValue;
    private JLabel lblEnrollmentYearValue;

    public StudentInformation(int studentId) {
        this.studentId = studentId;
        this.studentService = new StudentService();

        initComponents();
        loadStudentInfo();
    }

    private void initComponents() {
        setTitle("Student Information - ID: " + studentId);
        setSize(500, 320);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JLabel title = new JLabel("Student Information", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));

        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;

        // Labels (left)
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


        // Values (right)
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


        JButton btnClose = new JButton("Close");
        btnClose.addActionListener(e -> dispose());

        JPanel bottom = new JPanel();
        bottom.add(btnClose);

        setLayout(new BorderLayout());
        add(title, BorderLayout.NORTH);
        add(form, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);
    }

    private void loadStudentInfo() {
        StudentService.StudentInfo info = studentService.getStudentInfoById(studentId);

        if (info == null) {
            JOptionPane.showMessageDialog(this, "Student information could not be loaded.", "ERROR", JOptionPane.ERROR_MESSAGE);
            return;
        }

        lblNameValue.setText(info.name != null ? info.name : "-");
        lblSurnameValue.setText(info.surname != null ? info.surname : "-");
        lblEmailValue.setText(info.email != null ? info.email : "-");
        lblDepartmentValue.setText(info.departmentName != null ? info.departmentName : "-");


        if (info.birthdate != null) {
            // İstersen formatı değiştir: dd.MM.yyyy
            SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy");
            lblBirthdateValue.setText(sdf.format(info.birthdate));
        } else {
            lblBirthdateValue.setText("-");
        }

        lblEnrollmentYearValue.setText(info.enrollmentYear != null ? String.valueOf(info.enrollmentYear) : "-");
    }
}
