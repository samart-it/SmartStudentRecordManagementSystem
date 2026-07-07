package com.smartstudent.records.service;

import com.smartstudent.records.exception.InvalidInputException;

public class AuthService {
    public boolean login(String username, String password) throws InvalidInputException {
        if (username == null || username.trim().isEmpty()) {
            throw new InvalidInputException("Username is required.");
        }
        if (password == null || password.trim().isEmpty()) {
            throw new InvalidInputException("Password is required.");
        }
        if (!"manager".equalsIgnoreCase(username.trim()) || !"2026".equals(password.trim())) {
            throw new InvalidInputException("Invalid username or password.");
        }
        return true;
    }
}
