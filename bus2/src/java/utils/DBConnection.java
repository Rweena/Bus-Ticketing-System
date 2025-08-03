/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static Connection connection = null;
    
    // JDBC connection parameters (update these with your actual credentials)
    private static final String JDBC_URL = "jdbc:oracle:thin:@localhost:1521:XE";
    private static final String USERNAME = "system";
    private static final String PASSWORD = "myoraclepassword"; // Replace with your actual password

    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            try {
                // Load Oracle JDBC driver
                Class.forName("oracle.jdbc.driver.OracleDriver");
                
                // Establish connection
                connection = DriverManager.getConnection(JDBC_URL, USERNAME, PASSWORD);
                
                // Test connection
                connection.setAutoCommit(false);
                System.out.println("Database connection established successfully");
                
            } catch (ClassNotFoundException e) {
                throw new SQLException("Oracle JDBC Driver not found. Add ojdbc8.jar to your WEB-INF/lib folder", e);
            } catch (SQLException e) {
                throw new SQLException("Failed to connect to database: " + e.getMessage(), e);
            }
        }
        return connection;
    }
    
    public static void closeConnection() {
        if (connection != null) {
            try {
                if (!connection.isClosed()) {
                    connection.close();
                    System.out.println("Database connection closed");
                }
            } catch (SQLException e) {
                System.err.println("Error closing connection: " + e.getMessage());
            }
        }
    }
    
    // Optional: Test connection
    public static void main(String[] args) {
        try {
            Connection testConn = DBConnection.getConnection();
            if (testConn != null) {
                System.out.println("Connection test successful!");
                DBConnection.closeConnection();
            }
        } catch (SQLException e) {
            System.err.println("Connection test failed: " + e.getMessage());
        }
    }
}