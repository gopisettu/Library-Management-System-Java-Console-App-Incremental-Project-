package com.examly.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// Day 11: Database connection utility class
public class DBConnection {

    private static final String URL      = "jdbc:mysql://localhost:3306/appdb";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "examly";

    // Returns a new JDBC connection to the MySQL database
    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL JDBC Driver not found: " + e.getMessage());
        }
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }
}
