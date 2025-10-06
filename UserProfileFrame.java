package com.vehicletracker.gui.public_user;

import com.vehicletracker.model.User;

import javax.swing.*;
import java.awt.*;

/**
 * Frame for editing user profile (placeholder implementation)
 */
public class UserProfileFrame extends JFrame {
    
    public UserProfileFrame(PublicDashboard parent, User user) {
        setTitle("My Profile - " + user.getFullName());
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(parent);
        setResizable(false);
        
        initializeComponents();
    }
    
    private void initializeComponents() {
        setLayout(new BorderLayout());
        
        // Main panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridBagLayout());
        mainPanel.setBackground(new Color(236, 240, 241));
        
        // Content panel
        JPanel contentPanel = new JPanel();
        contentPanel.setBackground(Color.WHITE);
        contentPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createRaisedBevelBorder(),
            BorderFactory.createEmptyBorder(40, 40, 40, 40)
        ));
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        
        // Icon
        JLabel iconLabel = new JLabel("👤");
        iconLabel.setFont(new Font("Segoe UI", Font.PLAIN, 48));
        iconLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Message
        JLabel messageLabel = new JLabel("Profile Management");
        messageLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        messageLabel.setForeground(new Color(155, 89, 182));
        messageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel subMessageLabel = new JLabel("Profile editing feature will be implemented soon");
        subMessageLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subMessageLabel.setForeground(new Color(127, 140, 141));
        subMessageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Close button
        JButton closeButton = new JButton("Close");
        closeButton.setBackground(new Color(149, 165, 166));
        closeButton.setForeground(Color.WHITE);
        closeButton.setFocusPainted(false);
        closeButton.setBorderPainted(false);
        closeButton.setPreferredSize(new Dimension(100, 35));
        closeButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        closeButton.addActionListener(e -> dispose());
        
        // Add components
        contentPanel.add(iconLabel);
        contentPanel.add(Box.createVerticalStrut(10));
        contentPanel.add(messageLabel);
        contentPanel.add(Box.createVerticalStrut(5));
        contentPanel.add(subMessageLabel);
        contentPanel.add(Box.createVerticalStrut(20));
        contentPanel.add(closeButton);
        
        mainPanel.add(contentPanel);
        add(mainPanel, BorderLayout.CENTER);
    }
}