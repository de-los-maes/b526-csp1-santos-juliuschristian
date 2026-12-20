package com.joysistvi.recordingapp.service;

import com.joysistvi.recordingapp.model.User;
import com.joysistvi.recordingapp.repository.UserRepository;
import org.mindrot.jbcrypt.BCrypt;

import java.sql.SQLException;
import java.util.Optional;

public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public boolean register(String username, String password, String email, String role) {
        String cleanUsername = username == null ? "" : username.trim();
        String cleanEmail = email == null ? "" : email.trim();
        String cleanRawPassword = password == null ? "" : password.trim();
        String cleanRole = (role == null || role.trim().isEmpty()) ? "USER" : role.trim().toUpperCase();

        // Guard clauses / early exit
        if (cleanUsername.isEmpty()) {
            System.out.println("\nValidation Error: Username is required.");
            return false;
        }
        if (cleanEmail.isEmpty() || !cleanEmail.contains("@")) {
            System.out.println("\nValidation Error: Valid email is required.");
            return false;
        }
        if (cleanRawPassword.length() < 6) {
            System.out.println("\nValidation Error: Password must be at least 6 characters.");
            return false;
        }

        try {
            if (userRepository.findByUsername(cleanUsername).isPresent()) {
                System.out.println("\nValidation Error: Username already exists.");
                return false;
            }

            String hashedPassword = BCrypt.hashpw(cleanRawPassword, BCrypt.gensalt());
            User newUser = new User(cleanUsername, hashedPassword, cleanEmail, cleanRole);
            return userRepository.save(newUser);
        } catch (SQLException e) {
            System.out.println("Service Error (register): " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean createUser(String username, String password, String email) {
        return false;
    }

    @Override
    public Optional<User> login(String username, String password) {
        String cleanUsername = username == null ? "" : username.trim();
        String cleanRawPassword = password == null ? "" : password.trim();

        if (cleanUsername.isEmpty() || cleanRawPassword.isEmpty()) {
            System.out.println("\nValidation Error: Username and password are required.");
            return Optional.empty();
        }

        try {
            Optional<User> found = userRepository.findByUsername(cleanUsername);
            if (found.isEmpty()) {
                System.out.println("\nInvalid username or password.");
                return Optional.empty();
            }

            User user = found.get();
            if (BCrypt.checkpw(cleanRawPassword, user.getPassword())) {
                return Optional.of(user);
            }

            System.out.println("\nInvalid username or password.");
            return Optional.empty();
        } catch (SQLException e) {
            System.out.println("Service Error (login): " + e.getMessage());
            return Optional.empty();
        }
    }

    @Override
    public Optional<User> findByUsername(String username) {
        String cleanUsername = username == null ? "" : username.trim();
        if (cleanUsername.isEmpty()) {
            System.out.println("Validation Error: Username cannot be blank.");
            return Optional.empty();
        }

        try {
            return userRepository.findByUsername(cleanUsername);
        } catch (SQLException e) {
            System.out.println("Service Error (findByUsername): " + e.getMessage());
            return Optional.empty();
        }
    }
}
