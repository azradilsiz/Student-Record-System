package org.example;

import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;

public class StudentInformation extends JFrame {

    // Seçilen öğrencinin ID bilgisi
    private final int studentId;

    // Öğrenci bilgilerini veritabanından almak için servis katmanı
    private final StudentService studentService;

    // Öğrenci bilgilerini göstermek için kullanılan label'lar
    private JLabel lblDepartmentValue;
    private JLabel lblNameValue;
    private JLabel lblSurnameValue;
    private JLabel lblEmailValue;
    private JLabel lblBirthdateValue;
    private JLabel lblEnrollmentYearValue;

    // Constructor
    public StudentInformation(int studentId) {
        this.studentId = studentId;
        this.studentService = new StudentService();

        initComponents();   // Arayüz bileşenlerini oluştur
        loadStudentInfo();  // Öğrenci bilgilerini yükle
    }

    private void initComponents() {
        // Frame ayarları
        setTitle("Student Information - ID: " + studentId);
        setSize(500, 320);
        setLocationRelativeTo(null); // Pencereyi ekranın ortasına yerleştir
        setDefaultCloseOperation(DISPOSE_ON_CLOSE); // Sadece bu pencereyi kapat

        // Sayfa başlığı
        JLabel title = new JLabel("Student Information", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));

        // Form paneli (GridBagLayout ile hizalama)
        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;

        // Sabit etiketler (sol sütun)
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

        // Dinamik değer etiketleri (sağ sütun)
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

        // Kapat butonu
        JButton btnClose = new JButton("Close");
        btnClose.addActionListener(e -> dispose());

        JPanel bottom = new JPanel();
        bottom.add(btnClose);

        // Genel yerleşim
        setLayout(new BorderLayout());
        add(title, BorderLayout.NORTH);
        add(form, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);
    }

    private void loadStudentInfo() {
        // Öğrenci bilgilerini servis katmanından al
        StudentService.StudentInfo info = studentService.getStudentInfoById(studentId);

        // Öğrenci bilgileri alınamazsa hata mesajı göster
        if (info == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Student information could not be loaded.",
                    "ERROR",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        // Değerleri güvenli şekilde ayarla (veri yoksa "-" göster)
        lblNameValue.setText(info.name != null ? info.name : "-");
        lblSurnameValue.setText(info.surname != null ? info.surname : "-");
        lblEmailValue.setText(info.email != null ? info.email : "-");
        lblDepartmentValue.setText(info.departmentName != null ? info.departmentName : "-");

        // Doğum tarihi varsa formatlayarak göster
        if (info.birthdate != null) {
            SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy");
            lblBirthdateValue.setText(sdf.format(info.birthdate));
        } else {
            lblBirthdateValue.setText("-");
        }

        // Kayıt yılı bilgisi
        lblEnrollmentYearValue.setText(
                info.enrollmentYear != null ? String.valueOf(info.enrollmentYear) : "-"
        );
    }
}
