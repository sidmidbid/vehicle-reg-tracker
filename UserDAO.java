package com.vehicletracker.dao;

import com.vehicletracker.database.DatabaseConnection;
import com.vehicletracker.model.User;
import org.mindrot.jbcrypt.BCrypt;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for User operations
 */
public class UserDAO {
    
    /**
     * Create a new user
     */
    public boolean createUser(User user) {
        String query = "INSERT INTO users (username, password, email, user_type, full_name, phone, address) VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, user.getUsername());
            pstmt.setString(2, BCrypt.hashpw(user.getPassword(), BCrypt.gensalt()));
            pstmt.setString(3, user.getEmail());
            pstmt.setString(4, user.getUserType().getValue());
            pstmt.setString(5, user.getFullName());
            pstmt.setString(6, user.getPhone());
            pstmt.setString(7, user.getAddress());
            
            int affectedRows = pstmt.executeUpdate();
            
            if (affectedRows > 0) {
                ResultSet generatedKeys = pstmt.getGeneratedKeys();
                if (generatedKeys.next()) {
                    user.setUserId(generatedKeys.getInt(1));
                }
                return true;
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return false;
    }
    
    /**
     * Authenticate user login
     */
    public User authenticateUser(String username, String password) {
        System.out.println("=== LOGIN DEBUG START ===");
        System.out.println("Input username: '" + username + "'");
        System.out.println("Input password: '" + password + "'");
        System.out.println("Username length: " + username.length());
        System.out.println("Password length: " + password.length());
        
        String query = "SELECT user_id, username, password, email, user_type, full_name, phone, address FROM users WHERE username = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, username);
            System.out.println("Executing query for username: " + username);
            
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                String storedPassword = rs.getString("password");
                String storedUsername = rs.getString("username");
                
                System.out.println("FOUND USER in database:");
                System.out.println("Stored username: '" + storedUsername + "'");
                System.out.println("Stored password: '" + storedPassword + "'");
                System.out.println("Stored password length: " + storedPassword.length());
                
                try {
                    boolean bcryptResult = BCrypt.checkpw(password, storedPassword);
                    System.out.println("BCrypt.checkpw result: " + bcryptResult);
                    
                    if (bcryptResult) {
                        System.out.println("PASSWORD MATCH! Creating user object...");
                        
                        User user = new User();
                        user.setUserId(rs.getInt("user_id"));
                        user.setUsername(rs.getString("username"));
                        user.setEmail(rs.getString("email"));
                        user.setUserType(User.UserType.fromString(rs.getString("user_type")));
                        user.setFullName(rs.getString("full_name"));
                        user.setPhone(rs.getString("phone"));
                        user.setAddress(rs.getString("address"));
                        
                        System.out.println("User object created successfully");
                        System.out.println("=== LOGIN DEBUG END (SUCCESS) ===");
                        return user;
                    } else {
                        System.out.println("PASSWORD MISMATCH!");
                    }
                    
                } catch (Exception bcryptEx) {
                    System.out.println("BCrypt exception: " + bcryptEx.getMessage());
                    bcryptEx.printStackTrace();
                }
                
            } else {
                System.out.println("NO USER FOUND in database with username: '" + username + "'");
                
                // Let's see what users actually exist
                String debugQuery = "SELECT username FROM users";
                try (PreparedStatement debugStmt = conn.prepareStatement(debugQuery);
                     ResultSet debugRs = debugStmt.executeQuery()) {
                    
                    System.out.println("Users that exist in database:");
                    while (debugRs.next()) {
                        System.out.println("- '" + debugRs.getString("username") + "'");
                    }
                }
            }
            
        } catch (SQLException e) {
            System.out.println("SQL Exception during authentication:");
            e.printStackTrace();
        }
        
        System.out.println("=== LOGIN DEBUG END (FAILED) ===");
        return null;
    }
    
    /**
     * Get user by ID
     */
    public User getUserById(int userId) {
        String query = "SELECT user_id, username, email, user_type, full_name, phone, address, created_at, updated_at FROM users WHERE user_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, userId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                User user = new User();
                user.setUserId(rs.getInt("user_id"));
                user.setUsername(rs.getString("username"));
                user.setEmail(rs.getString("email"));
                user.setUserType(User.UserType.fromString(rs.getString("user_type")));
                user.setFullName(rs.getString("full_name"));
                user.setPhone(rs.getString("phone"));
                user.setAddress(rs.getString("address"));
                
                Timestamp createdTimestamp = rs.getTimestamp("created_at");
                if (createdTimestamp != null) {
                    user.setCreatedAt(createdTimestamp.toLocalDateTime());
                }
                
                Timestamp updatedTimestamp = rs.getTimestamp("updated_at");
                if (updatedTimestamp != null) {
                    user.setUpdatedAt(updatedTimestamp.toLocalDateTime());
                }
                
                return user;
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return null;
    }
    
    /**
     * Get user by username
     */
    public User getUserByUsername(String username) {
        String query = "SELECT user_id, username, email, user_type, full_name, phone, address FROM users WHERE username = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, username);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                User user = new User();
                user.setUserId(rs.getInt("user_id"));
                user.setUsername(rs.getString("username"));
                user.setEmail(rs.getString("email"));
                user.setUserType(User.UserType.fromString(rs.getString("user_type")));
                user.setFullName(rs.getString("full_name"));
                user.setPhone(rs.getString("phone"));
                user.setAddress(rs.getString("address"));
                
                return user;
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return null;
    }
    
    /**
     * Update user profile
     */
    public boolean updateUser(User user) {
        String query = "UPDATE users SET email = ?, full_name = ?, phone = ?, address = ?, updated_at = CURRENT_TIMESTAMP WHERE user_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, user.getEmail());
            pstmt.setString(2, user.getFullName());
            pstmt.setString(3, user.getPhone());
            pstmt.setString(4, user.getAddress());
            pstmt.setInt(5, user.getUserId());
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return false;
    }
    
    /**
     * Get all users (for admin)
     */
    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        String query = "SELECT user_id, username, email, user_type, full_name, phone, address, created_at FROM users ORDER BY created_at DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                User user = new User();
                user.setUserId(rs.getInt("user_id"));
                user.setUsername(rs.getString("username"));
                user.setEmail(rs.getString("email"));
                user.setUserType(User.UserType.fromString(rs.getString("user_type")));
                user.setFullName(rs.getString("full_name"));
                user.setPhone(rs.getString("phone"));
                user.setAddress(rs.getString("address"));
                
                Timestamp createdTimestamp = rs.getTimestamp("created_at");
                if (createdTimestamp != null) {
                    user.setCreatedAt(createdTimestamp.toLocalDateTime());
                }
                
                users.add(user);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return users;
    }
    
    /**
     * Check if username exists
     */
    public boolean usernameExists(String username) {
        String query = "SELECT COUNT(*) FROM users WHERE username = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, username);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return false;
    }
    
    /**
     * Check if email exists
     */
    public boolean emailExists(String email) {
        String query = "SELECT COUNT(*) FROM users WHERE email = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, email);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return false;
    }
}