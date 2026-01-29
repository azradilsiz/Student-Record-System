package org.example;

import javax.swing.*;
import java.awt.*;

public class StudentPanelFrame extends JFrame {

    // Giriş yapmış olan öğrencinin ID bilgisi
    private final int studentId;

    // Constructor
    public StudentPanelFrame(int studentId) {
        this.studentId = studentId;
        initComponents(); // Tüm arayüz bileşenlerini başlat
    }

    private void initComponents() {
        setTitle("Student Panel - ID: " + studentId);
        setSize(500, 400);
        setLocationRelativeTo(null); // Pencereyi ekranın ortasına yerleştir
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        //ÜST BAŞLIK
        JLabel lblTitle = new JLabel("Student Panel", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 22));

        //ALT BİLGİ
        // Giriş yapan öğrencinin ID bilgisini gösterir
        JLabel lblInfo = new JLabel("Logged in as Student ID: " + studentId, SwingConstants.CENTER);

        JButton btnStudentInfo = new JButton("Student Information");
        JButton btnMyCourses = new JButton("My Courses");
        JButton btnAddCourse = new JButton("Add Course");
        JButton btnDropCourse = new JButton("Drop Course");
        JButton btnLogout = new JButton("Logout");

        //Buton aksiyonları
        // Öğrenci bilgileri ekranını açar
        btnStudentInfo.addActionListener(e ->
                new StudentInformation(studentId).setVisible(true)
        );

        // Diğer ekranları açan butonlar
        btnMyCourses.addActionListener(e -> openMyCourses());
        btnAddCourse.addActionListener(e -> openAddCourse());
        btnDropCourse.addActionListener(e -> openDropCourse());
        btnLogout.addActionListener(e -> logout());

        //Buton boyutlarını sabitle
        Dimension buttonSize = new Dimension(250, 50);
        JButton[] buttons = {
                btnStudentInfo, btnMyCourses, btnAddCourse, btnDropCourse, btnLogout
        };

        for (JButton button : buttons) {
            button.setPreferredSize(buttonSize);
            button.setMaximumSize(buttonSize);
            button.setAlignmentX(Component.CENTER_ALIGNMENT);
        }

        //Buton için dikey düzen
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));

        buttonPanel.add(btnStudentInfo);
        buttonPanel.add(Box.createVerticalStrut(10));
        buttonPanel.add(btnMyCourses);
        buttonPanel.add(Box.createVerticalStrut(10));
        buttonPanel.add(btnAddCourse);
        buttonPanel.add(Box.createVerticalStrut(10));
        buttonPanel.add(btnDropCourse);
        buttonPanel.add(Box.createVerticalStrut(10));
        buttonPanel.add(btnLogout);

        //BUTONLARI ORTALAYAN PANEL
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.add(buttonPanel);

        setLayout(new BorderLayout(10, 10));
        add(lblTitle, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
        add(lblInfo, BorderLayout.SOUTH);
    }

    //My Courses ekranını açar
    private void openMyCourses() {
        new MyCoursesFrame(studentId).setVisible(true);
    }

    //Add Course ekranını açar
    private void openAddCourse() {
        new AddCourseFrame(studentId).setVisible(true);
    }

    //Drop Course ekranını açar
    private void openDropCourse() {
        new DropCourseFrame(studentId).setVisible(true);
    }

    //Çıkış işlemi
    private void logout() {
        // Öğrenci panelini kapat
        dispose();

    }
}
