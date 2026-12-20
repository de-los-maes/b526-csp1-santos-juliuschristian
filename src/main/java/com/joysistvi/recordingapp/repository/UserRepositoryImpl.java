package com.joysistvi.recordingapp.repository;

import com.joysistvi.recordingapp.config.DbConnection;
import com.joysistvi.recordingapp.model.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

public class UserRepositoryImpl implements UserRepository {
    private final DbConnection db;

    public UserRepositoryImpl(DbConnection db) {
        this.db = db;
    }

    @Override
    public boolean save(User user) throws SQLException {
        String query = "INSERT INTO users (username, password, email, role) VALUES (?, ?, ?, ?)";
        try (Connection conn = db.connect();
             PreparedStatement prep = conn.prepareStatement(query)) {
            prep.setString(1, user.getUsername());
            prep.setString(2, user.getPassword());
            prep.setString(3, user.getEmail());
            prep.setString(4, user.getRole());

            int rowsAffected = prep.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("\nUser \"" + user.getUsername().trim() + "\" created successfully!");
                return true;
            }
            return false;
        } catch (SQLException e) {
            System.out.println("Create User Error: " + e.getMessage());
            throw e;
        }
    }

    @Override
    public Optional<User> findByUsername(String username) throws SQLException {
        String query = "SELECT id, username, password, email, role FROM users WHERE username = ?";
        try (Connection conn = db.connect();
             PreparedStatement prep = conn.prepareStatement(query)) {
            prep.setString(1, username);
            try (ResultSet res = prep.executeQuery()) {
                if (res.next()) {
                    return Optional.of(new User(
                            res.getInt("id"),
                            res.getString("username"),
                            res.getString("password"),
                            res.getString("email"),
                            res.getString("role")
                    ));
                }
                return Optional.empty();
            }
        }
    }
}