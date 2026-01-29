package org.example;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    // Öğrenci ID giriş alanı
    private JTextField idField;

    // Şifre giriş alanı
    private JPasswordField passwordField;

    // Öğrenci servis sınıfı
    private StudentService service = new StudentService();

    // Giriş başarılı olduğunda çağrılacak listener arayüzü
    public interface LoginSuccessListener {
        void onLoginSuccess(int studentId);
    }

    // Login başarı dinleyicisi
    private LoginSuccessListener loginSuccessListener;

    // Login başarı dinleyicisini ayarlayan metot
    public void setLoginSuccessListener(LoginSuccessListener listener) {
        this.loginSuccessListener = listener;
    }

    // Login ekranı constructor'ı
    public LoginFrame() {
        setTitle("Student Login");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Ana layout ayarları
        setLayout(new GridLayout(3, 2, 10, 10));

        // GridBagLayout kullanımı
        setLayout(new GridBagLayout());
        GridBagConstraints root = new GridBagConstraints();

        // Form paneli
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(15, 7, 15, 7);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // ===== BAŞLIK =====
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;

        JLabel lblTitle = new JLabel("UTAA STUDENT RECORD SYSTEM", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
        formPanel.add(lblTitle, gbc);

        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;

        // ===== STUDENT ID =====
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;
        formPanel.add(new JLabel("Student ID:"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 1;
        idField = new JTextField(15);
        formPanel.add(idField, gbc);

        // ===== PASSWORD =====
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0;
        formPanel.add(new JLabel("Password:"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.weightx = 1;
        passwordField = new JPasswordField(15);
        formPanel.add(passwordField, gbc);

        // ===== LOGIN BUTONU =====
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;

        JButton loginButton = new JButton("Login");
        formPanel.add(loginButton, gbc);

        // Form panelini pencerenin tam ortasına yerleştir
        root.gridx = 0;
        root.gridy = 0;
        add(formPanel, root);

        // Login butonuna tıklanınca loginAction metodunu çağır
        loginButton.addActionListener(e -> loginAction());
    }

    // Kullanıcı giriş işlemlerini yöneten metot
    private void loginAction() {
        try {
            // Girilen öğrenci ID'sini al
            int id = Integer.parseInt(idField.getText().trim());

            // Girilen şifreyi al
            String password = new String(passwordField.getPassword());

            // Login kontrolü
            int result = service.login(id, password);

            // Giriş başarılıysa
            if (result != -1) {
                JOptionPane.showMessageDialog(this, "Login successful!");

                // Login başarı dinleyicisi varsa çağır
                if (loginSuccessListener != null) {
                    loginSuccessListener.onLoginSuccess(result);
                }

            } else {
                // Hatalı giriş
                JOptionPane.showMessageDialog(this, "Invalid ID or password!");
            }

        } catch (NumberFormatException ex) {
            // Öğrenci ID sayı değilse
            JOptionPane.showMessageDialog(this, "Student ID must be a number.");
        }
    }
}
