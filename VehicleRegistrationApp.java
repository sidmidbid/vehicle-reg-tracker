package com.vehicletracker;

import com.vehicletracker.gui.LoginFrame;
import com.vehicletracker.database.DatabaseConnection;

import javax.swing.*;
import java.awt.*;

/**
 * Main application class for Vehicle Registration Tracker
 */
public class VehicleRegistrationApp {
    
    public static void main(String[] args) {
    	
        // Set system look and feel
        try {
        	UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Set custom UI properties for better appearance
        setupUIProperties();
        
        // Test database connection
        if (!DatabaseConnection.testConnection()) {
            JOptionPane.showMessageDialog(null, 
                "Failed to connect to database!\nPlease check your database configuration.", 
                "Database Error", 
                JOptionPane.ERROR_MESSAGE);
            System.exit(1);
        }
        
        // Launch application
        SwingUtilities.invokeLater(() -> {
            new LoginFrame().setVisible(true);
        });
    }
    
    /**
     * Setup UI properties for better appearance
     */
    private static void setupUIProperties() {
        // Set custom fonts and colors
        Font defaultFont = new Font("Segoe UI", Font.PLAIN, 12);
        Font headingFont = new Font("Segoe UI", Font.BOLD, 14);
        
        UIManager.put("Label.font", defaultFont);
        UIManager.put("Button.font", defaultFont);
        UIManager.put("TextField.font", defaultFont);
        UIManager.put("TextArea.font", defaultFont);
        UIManager.put("ComboBox.font", defaultFont);
        UIManager.put("Table.font", defaultFont);
        UIManager.put("TableHeader.font", headingFont);
        UIManager.put("TitledBorder.font", headingFont);
        
        // Table properties
        UIManager.put("Table.selectionBackground", new Color(52, 152, 219));
        UIManager.put("Table.selectionForeground", Color.WHITE);
        UIManager.put("Table.gridColor", Color.LIGHT_GRAY);
        
        // Enable anti-aliasing
        System.setProperty("awt.useSystemAAFontSettings", "on");
        System.setProperty("swing.aatext", "true");
    }
}