package org.example;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField idField;
    private JPasswordField passwordField;
    private StudentService service = new StudentService();

    // 🔹 1) Listener interface (iç class)
    public interface LoginSuccessListener {
        void onLoginSuccess(int studentId);
    }

    // 🔹 2) Listener field
    private LoginSuccessListener loginSuccessListener;

    // 🔹 3) Setter metodu
    public void setLoginSuccessListener(LoginSuccessListener listener) {
        this.loginSuccessListener = listener;
    }

    public LoginFrame() {
        setTitle("Student Login");
        setSize(350, 180);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new GridLayout(3, 2, 5, 5));

        // 1. satır: Student ID
        add(new JLabel("Student ID:"));
        idField = new JTextField();
        add(idField);

        // 2. satır: Password
        add(new JLabel("Password:"));
        passwordField = new JPasswordField();
        add(passwordField);

        // 3. satır: boşluk + Login butonu
        add(new JLabel()); // boşluk için
        JButton loginButton = new JButton("Login");
        add(loginButton);

        // Butona tıklanınca loginAction çağrılsın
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
