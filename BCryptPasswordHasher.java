package com.vehicletracker;
import org.mindrot.jbcrypt.BCrypt;

/**
 * A simple Java application to demonstrate BCrypt password hashing and verification.
 *
 * This example requires the jbcrypt library.
 * You can add it to your project using Maven:
 * <dependency>
 * <groupId>org.mindrot</groupId>
 * <artifactId>jbcrypt</artifactId>
 * <version>0.4</version>
 * </dependency>
 *
 * Or download the JAR directly and add it to your classpath.
 */
public class BCryptPasswordHasher {

    public static void main(String[] args) {
        // Step 1: Define the plain-text passwords for your sample users
        String adminPassword = "admin123";
        String officerPassword = "officer123";
        String userPassword = "user123";

        // Step 2: Generate BCrypt hashes for each password.
        // BCrypt.hashpw() generates a new salt and hash on every call.
        System.out.println("Generating new hashes...");
        String adminHash = BCrypt.hashpw(adminPassword, BCrypt.gensalt());
        String officerHash = BCrypt.hashpw(officerPassword, BCrypt.gensalt());
        String userHash = BCrypt.hashpw(userPassword, BCrypt.gensalt());

        System.out.println("--- Hashes for your SQL script ---");
        System.out.println("admin: " + adminHash);
        System.out.println("officer1: " + officerHash);
        System.out.println("user1: " + userHash);
        System.out.println("----------------------------------");

        // Step 3: Demonstrate verification
        // You would use this logic in your login function.
        System.out.println("\nVerifying passwords...");
        boolean adminMatch = BCrypt.checkpw(adminPassword, adminHash);
        boolean officerMatch = BCrypt.checkpw(officerPassword, officerHash);
        boolean userMatch = BCrypt.checkpw(userPassword, userHash);

        System.out.println("Admin password matches stored hash: " + adminMatch);
        System.out.println("Officer password matches stored hash: " + officerMatch);
        System.out.println("User password matches stored hash: " + userMatch);

        // This will always be false, demonstrating that a new hash is generated each time.
        String newAdminHash = BCrypt.hashpw(adminPassword, BCrypt.gensalt());
        boolean differentHashes = (newAdminHash.equals(adminHash));
        System.out.println("\nA new hash for 'admin123' is different from the original: " + !differentHashes);
    }
}
