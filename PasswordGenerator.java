package Credentials;

import java.util.Random;

public class PasswordGenerator {
    public static String generatePassword() {
        String caps = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String smalls = "abcdefghijklmnopqrstuvwxyz";
        String numbers = "0123456789";
        String specials = "@#$%!&*";

        String combined = caps + smalls + numbers + specials;
        Random rand = new Random();
        StringBuilder password = new StringBuilder();

        // Ensure one character from each type
        password.append(caps.charAt(rand.nextInt(caps.length())));
        password.append(smalls.charAt(rand.nextInt(smalls.length())));
        password.append(numbers.charAt(rand.nextInt(numbers.length())));
        password.append(specials.charAt(rand.nextInt(specials.length())));

        // Add remaining characters
        for (int i = 0; i < 4; i++) {
            password.append(combined.charAt(rand.nextInt(combined.length())));
        }

        return password.toString();
    }
}
