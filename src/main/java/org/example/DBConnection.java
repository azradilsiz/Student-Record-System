package org.example;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static final String URL = "jdbc:sqlserver://localhost:1433;databaseName=StudentRecordSystem;encrypt=false;";
    private static final String USER = "sa"; // kendi SQL Server login adın
    private static final String PASSWORD = "oyku123"; // kendi SQL Server şifren

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void main(String[] args) {
        try (Connection conn = getConnection()) {
            if (conn != null) {
                System.out.println("Java → SQL Server bağlantısı BAŞARILI!");
            } else {
                System.out.println("Bağlantı BAŞARISIZ!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}