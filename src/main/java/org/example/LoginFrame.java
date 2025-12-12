package org.example;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField idField;
    private JPasswordField passwordField;
    private StudentService service = new StudentService();

    public interface LoginSuccessListener {
        void onLoginSuccess(int studentId);
    }


    private LoginSuccessListener loginSuccessListener;


    public void setLoginSuccessListener(LoginSuccessListener listener) {
        this.loginSuccessListener = listener;
    }

    public LoginFrame() {
        setTitle("Student Login");
        setSize(500,400 );
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new GridLayout(3, 2, 10, 10));

        setLayout(new GridBagLayout());
        GridBagConstraints root = new GridBagConstraints();

        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(15, 7, 15, 7);
        gbc.fill = GridBagConstraints.HORIZONTAL;

// TITLE
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;

        JLabel lblTitle = new JLabel("UTAA STUDENT RECORD SYSTEM", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
        formPanel.add(lblTitle, gbc);

        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;

//Student ID
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;
        formPanel.add(new JLabel("Student ID:"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 1;
        idField = new JTextField(15);
        formPanel.add(idField, gbc);

//Password
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0;
        formPanel.add(new JLabel("Password:"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.weightx = 1;
        passwordField = new JPasswordField(15);
        formPanel.add(passwordField, gbc);

//Login Button
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;

        JButton loginButton = new JButton("Login");
        formPanel.add(loginButton, gbc);

// Place the FormPanel exactly in the center of the frame
        root.gridx = 0;
        root.gridy = 0;
        add(formPanel, root);



        // Call loginAction when the button is clicked
        loginButton.addActionListener(e -> loginAction());
    }

    private void loginAction() {
        try {
            int id = Integer.parseInt(idField.getText().trim());
            String password = new String(passwordField.getPassword());

            int result = service.login(id, password);

            if (result != -1) {
                JOptionPane.showMessageDialog(this, "Login successful!");

                // 🔹 4) Başarılı login → listener'a haber ver
                if (loginSuccessListener != null) {
                    loginSuccessListener.onLoginSuccess(result);
                }

            } else {
                JOptionPane.showMessageDialog(this, "Invalid ID or password!");
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Student ID must be a number.");
        }
    }
}
