package com.mnegi05.config;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConfig {

    private static final String URL = System.getProperty("DATABASE_URL");
    private static final String USER = System.getProperty("DATABASE_USER");
    private static final String PASSWORD = System.getProperty("DATABASE_PASSWORD");

    public static Connection getConnection() throws Exception {
        if (URL == null || USER == null || PASSWORD == null) {
            throw new Exception("Database config missing. Use environment variables or system properties.");
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}