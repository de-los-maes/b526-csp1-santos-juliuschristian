package com.joysistvi.recordingapp.cliview;

import com.joysistvi.recordingapp.model.User;
import com.joysistvi.recordingapp.service.UserService;
import java.util.Optional;
import java.util.Scanner;

public class UserView {
    private final UserService userService;
    private final Scanner scanner;

    public UserView(UserService userService, Scanner scanner) {
        this.userService = userService;
        this.scanner = scanner;
    }

    public Optional<User> handleAuthMenu() {
        while (true) {
            System.out.println("\n=== AUTHENTICATION ===");
            System.out.println("1. Login");
            System.out.println("2. Register");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> {
                    Optional<User> user = promptLogin();
                    if (user.isPresent()) {
                        return user;
                    }
                }
                case "2" -> promptCreateUser();
                case "0" -> {
                    return Optional.empty();
                }
                default -> System.out.println("Invalid option. Please try again.");
            }
        }
    }

    public Optional<User> promptLogin() {
        System.out.println("\n=== Login ===");
        System.out.print("Enter username: ");
        String username = scanner.nextLine();

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        Optional<User> user = userService.login(username, password);
        if (user.isPresent()) {
            User loggedIn = user.get();
            System.out.println("Welcome, " + loggedIn.getUsername() + "!");
        } else {
            System.out.println("Invalid username or password.");
        }
        return user;
    }

    private void promptCreateUser() {
        System.out.println("\n=== Register User ===");
        System.out.print("Enter username: ");
        String username = scanner.nextLine();

        System.out.print("Enter password (min 6 chars): ");
        String password = scanner.nextLine();

        System.out.print("Enter email: ");
        String email = scanner.nextLine();

        boolean created = userService.createUser(username, password, email);
        if (created) {
            System.out.println("User '" + username.trim() + "' registered successfully!");
        } else {
            System.out.println("Failed to register user.");
        }
    }
}