package com.rl.utils;

import com.github.javafaker.Faker;

import java.security.SecureRandom;

public class GenericUtils {
    private static String email = "";
    private static String password = "";
    public static String generateRandomEmail() {
        Faker faker = new Faker();
        long currentTimestamp = System.currentTimeMillis();
        email = "mobile-app-" + faker.name().firstName() + currentTimestamp + "@resume-library.com".toLowerCase();
        return email;
    }
    public static String generateRandomPassword() {
        // Define characters for password
        String upperCaseChars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String lowerCaseChars = "abcdefghijklmnopqrstuvwxyz";
        String digits = "0123456789";
        String specialChars = "!@#$%^&*()-_=+<>?";

        // Combine all characters into one string
        String allChars = upperCaseChars + lowerCaseChars + digits + specialChars;

        // Create a SecureRandom instance for better randomness
        SecureRandom rand = new SecureRandom();
        StringBuilder pass = new StringBuilder();

        // Generate password by randomly picking characters from the combined string
        for (int i = 0; i < 7; i++) {
            pass.append(allChars.charAt(rand.nextInt(allChars.length())));
        }

        password = pass.toString();
        return password;
    }
    public static String getRegisteredEmailId() {
        return email;}
    public static String getRegisteredPassword() {
        return password;}
}
