package com.vehicletracker.gui.public_user;

import com.vehicletracker.model.Vehicle;

import javax.swing.*;
import java.awt.*;
import java.time.format.DateTimeFormatter;

/**
 * Frame to display vehicle details
 */
public class VehicleDetailsFrame extends JFrame {
    
    public VehicleDetailsFrame(Vehicle vehicle) {
        setTitle("Vehicle Details - " + vehicle.getVehicleNumber());
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(600, 500);
        setLocationRelativeTo(null);
        setResizable(false);
        
        initializeComponents(vehicle);
    }
    
    private void initializeComponents(Vehicle vehicle) {
        setLayout(new BorderLayout());
        
        // Main panel with gradient background
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                GradientPaint gradient = new GradientPaint(
                    0, 0, new Color(52, 152, 219),
                    0, getHeight(), new Color(41, 128, 185)
                );
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        mainPanel.setLayout(new GridBagLayout());
        
        // Details panel
        JPanel detailsPanel = new JPanel();
        detailsPanel.setBackground(Color.WHITE);
        detailsPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createRaisedBevelBorder(),
            BorderFactory.createEmptyBorder(30, 40, 30, 40)
        ));
        detailsPanel.setLayout(new GridBagLayout());
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;
        
        // Title
        JLabel titleLabel = new JLabel("Vehicle Information");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLabel.setForeground(new Color(52, 152, 219));
        gbc.gridx = 0; gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        detailsPanel.add(titleLabel, gbc);
        
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;
        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        
        // Add vehicle details
        addDetailRow(detailsPanel, gbc, "Vehicle Number:", vehicle.getVehicleNumber(), 1);
        addDetailRow(detailsPanel, gbc, "Owner:", vehicle.getOwnerName(), 2);
        addDetailRow(detailsPanel, gbc, "Type:", vehicle.getVehicleType().name(), 3);
        addDetailRow(detailsPanel, gbc, "Make:", vehicle.getMake(), 4);
        addDetailRow(detailsPanel, gbc, "Model:", vehicle.getModel(), 5);
        addDetailRow(detailsPanel, gbc, "Year:", String.valueOf(vehicle.getYearOfManufacture()), 6);
        addDetailRow(detailsPanel, gbc, "Engine Number:", vehicle.getEngineNumber(), 7);
        addDetailRow(detailsPanel, gbc, "Chassis Number:", vehicle.getChassisNumber(), 8);
        addDetailRow(detailsPanel, gbc, "Fuel Type:", vehicle.getFuelType().name(), 9);
        addDetailRow(detailsPanel, gbc, "Color:", vehicle.getColor(), 10);
        addDetailRow(detailsPanel, gbc, "Registration Date:", vehicle.getRegistrationDate().format(formatter), 11);
        addDetailRow(detailsPanel, gbc, "Registration Validity:", vehicle.getRegistrationValidity().format(formatter), 12);
        
        String insuranceInfo = vehicle.getInsuranceNumber() != null ? vehicle.getInsuranceNumber() : "Not Available";
        addDetailRow(detailsPanel, gbc, "Insurance Number:", insuranceInfo, 13);
        
        String insuranceValidity = vehicle.getInsuranceValidity() != null ? 
            vehicle.getInsuranceValidity().format(formatter) : "Not Available";
        addDetailRow(detailsPanel, gbc, "Insurance Validity:", insuranceValidity, 14);
        
        addDetailRow(detailsPanel, gbc, "Status:", vehicle.getStatus().name(), 15);
        
        // Close button
        JButton closeButton = new JButton("Close");
        closeButton.setBackground(new Color(149, 165, 166));
        closeButton.setForeground(Color.WHITE);
        closeButton.setFocusPainted(false);
        closeButton.setBorderPainted(false);
        closeButton.setPreferredSize(new Dimension(100, 35));
        closeButton.addActionListener(e -> dispose());
        
        gbc.gridx = 0; gbc.gridy = 16;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(20, 8, 8, 8);
        detailsPanel.add(closeButton, gbc);
        
        mainPanel.add(detailsPanel);
        add(mainPanel, BorderLayout.CENTER);
    }
    
    private void addDetailRow(JPanel panel, GridBagConstraints gbc, String label, String value, int row) {
        JLabel labelComp = new JLabel(label);
        labelComp.setFont(new Font("Segoe UI", Font.BOLD, 12));
        labelComp.setForeground(new Color(52, 73, 94));
        
        JLabel valueComp = new JLabel(value);
        valueComp.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        valueComp.setForeground(new Color(44, 62, 80));
        
        gbc.gridx = 0; gbc.gridy = row;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(5, 8, 5, 15);
        panel.add(labelComp, gbc);
        
        gbc.gridx = 1;
        gbc.insets = new Insets(5, 0, 5, 8);
        panel.add(valueComp, gbc);
    }
}