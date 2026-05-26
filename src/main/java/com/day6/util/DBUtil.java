package com.day6.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtil {

    private static final String URL =
            "jdbc:mysql://localhost:3306/bugtracker";

    private static final String USER = "root";

    private static final String PASSWORD = "root@123";

    public static Connection getConnection() {

        Connection conn = null;

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            conn = DriverManager.getConnection(
                    URL,
                    USER,
                    PASSWORD);

            System.out.println("Database Connected");

        } catch (Exception e) {

            System.out.println("Connection Failed");
            e.printStackTrace();
        }

        return conn;
    }
}