package com.demo.configs;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnect {
	private static final String serverName = "DESKTOP-FB0Q68I\\MSSQLSERVER2022";
	private static final int portNumber = 1433;
	private static final String dbName = "LTWUTE";
	private static final String userID = "sa";
	private static final String password = "123";

    public static Connection getConnection() {
        Connection conn = null;
        try {
            // Register the JDBC driver for SQL Server
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            
            // Construct the database connection URL
            String url = "jdbc:sqlserver://" + serverName + ":" + portNumber + ";databaseName=" + dbName + ";encrypt=true;trustServerCertificate=true;";

            // Establish the connection
            conn = DriverManager.getConnection(url, userID, password);

        } catch (ClassNotFoundException e) {
            System.err.println("SQL Server JDBC Driver not found.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("Database connection failed. Check your URL, username, and password.");
            e.printStackTrace();
        }
        return conn;
    }

    public static void main(String[] args) {
        // Test the database connection
        try (Connection conn = getConnection()) {
            if (conn != null) {
                System.out.println("Kết nối đến SQL Server thành công!");
            } else {
                System.out.println("Kết nối thất bại.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}