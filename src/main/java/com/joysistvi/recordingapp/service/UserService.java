package com.joysistvi.recordingapp.service;

import com.joysistvi.recordingapp.model.User;
import java.util.Optional;

public interface UserService {
    boolean register(String username, String password, String email, String role);
    boolean createUser(String username, String password, String email);
    Optional<User> login(String username, String password);
    Optional<User> findByUsername(String username);
}