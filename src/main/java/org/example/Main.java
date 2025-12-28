package org.example;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {

            LoginFrame loginFrame = new LoginFrame();

            // LoginFrame içinde bir callback tanımlarız
            loginFrame.setLoginSuccessListener(studentId -> {

                // Giriş başarılıysa bu kod çalışır
                StudentPanelFrame panel = new StudentPanelFrame(studentId);
                panel.setVisible(true);

                // Login ekranını kapat
                loginFrame.dispose();
            });

            // Login ekranını göster
            loginFrame.setVisible(true);
        });
    }
}

