package com.hhj.dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtil {

    private static final String URL =
    		"jdbc:mysql://localhost:3306/comp3026?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";

    private static final String USER = "comp3026_w2026_hhj";
    private static final String PASS = "Class@123";

    public static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASS);
    }
}