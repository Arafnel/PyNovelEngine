package org.example.pytales.services;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseService {
    private static final String URL = "jdbc:postgresql://localhost:5432/pytales";
    private static final String USER = "postgres";
    private static final String PASSWORD = "password";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void testConnection() {
        try (Connection conn = getConnection()) {
            if (conn != null) {
                System.out.println("Connected to the database!");
            }
        } catch (SQLException e) {
            System.err.println("Database connection failed: " + e.getMessage());
        }
    }

    public static void saveResult(String character, int score) {
        String sql = "INSERT INTO game_results (character_name, score) VALUES (?, ?)";
        try (Connection conn = getConnection();
             java.sql.PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, character);
            pstmt.setInt(2, score);
            pstmt.executeUpdate();
            System.out.println("Result saved to database.");
        } catch (SQLException e) {
            System.err.println("Could not save result to DB: " + e.getMessage());
        }
    }
}
