package org.example;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {

            LoginFrame loginFrame = new LoginFrame();

            // We define a callback inside the LoginFrame
            loginFrame.setLoginSuccessListener(studentId -> {

                // If Login is success, the code will run
                StudentPanelFrame panel = new StudentPanelFrame(studentId);
                panel.setVisible(true);

                loginFrame.dispose();
            });

            loginFrame.setVisible(true);
        });
    }
}
