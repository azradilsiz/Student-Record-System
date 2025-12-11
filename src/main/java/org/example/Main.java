package org.example;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {

            LoginFrame loginFrame = new LoginFrame();

            // LoginFrame'in içinde bir callback tanımlarız:
            loginFrame.setLoginSuccessListener(studentId -> {

                // Login başarılı olduğunda çalışacak kod
                StudentPanelFrame panel = new StudentPanelFrame(studentId);
                panel.setVisible(true);

                loginFrame.dispose();
            });

            loginFrame.setVisible(true);
        });
    }
}
