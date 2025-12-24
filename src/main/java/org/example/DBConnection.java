package org.example;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static final String URL = "jdbc:sqlserver://localhost:1433;databaseName=StudentRecordSystem;encrypt=false;";
    private static final String USER = "sa";
    private static final String PASSWORD = "oyku123";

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
                System.out.println("Java → SQL Server connection SUCCESSFUL!");
            } else {
                System.out.println("Connection FAILED!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}