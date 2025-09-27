package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    // MySQL database URL, username & password
    private static final String URL = "jdbc:mysql://localhost:3306/cooperative_bank?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";          // Your MySQL username
    private static final String PASSWORD = "H4K3R..."; // Your MySQL password

    // Load JDBC driver (optional for newer versions)
    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("MySQL JDBC Driver Registered!");
        } catch (ClassNotFoundException e) {
            System.err.println("Error: MySQL JDBC Driver not found!");
            e.printStackTrace();
        }
    }

    // Get database connection
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // Test connection
    public static void main(String[] args) {
        try (Connection conn = DBConnection.getConnection()) {
            if (conn != null && !conn.isClosed()) {
                System.out.println("Connected to database successfully!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
