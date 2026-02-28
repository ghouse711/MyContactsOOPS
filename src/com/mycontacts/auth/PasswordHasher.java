package com.mycontacts.auth;

import java.security.MessageDigest;
import java.util.Base64;
import java.nio.charset.StandardCharsets;

// Hashes password, throws exception for passwords that cause issues in hashing

public class PasswordHasher {

    public static String hashPassword(String password) {
        if (password == null) {
            throw new IllegalArgumentException("password cannot be null");
        }
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] digest = md.digest(password.getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(digest);
        } catch (Exception e) {
            throw new RuntimeException("Unable to hash password", e);
        }
    }
}