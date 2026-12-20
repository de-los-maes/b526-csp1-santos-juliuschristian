package com.joysistvi.recordingapp.repository;

import com.joysistvi.recordingapp.model.User;
import java.sql.SQLException;
import java.util.Optional;

public interface UserRepository {
    boolean save(User user) throws SQLException;
    Optional<User> findByUsername(String username) throws SQLException;
}