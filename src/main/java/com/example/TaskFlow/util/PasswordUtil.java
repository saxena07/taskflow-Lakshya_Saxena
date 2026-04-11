package com.example.TaskFlow.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Base64;

public class PasswordUtil {

    private static final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);

    public static String hashPassword(String password) {
        try {
            return encoder.encode(password);
        } catch (Exception e) {
            throw new RuntimeException("Error hashing password", e);
        }
    }

    public static Boolean verifyPassword(String password, String expectedHash) {
        return encoder.matches(password, expectedHash);
    }
}
