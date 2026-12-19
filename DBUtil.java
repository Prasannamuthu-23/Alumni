package com.alumni;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtil {

    private static final String URL =
        "jdbc:mysql://localhost:3306/alumni_db?useSSL=false&serverTimezone=Asia/Kolkata";

    private static final String USER = "root";
    private static final String PASSWORD = "Welcome@123";

    public static Connection getConnection() throws Exception {

        Class.forName("com.mysql.cj.jdbc.Driver");

        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}