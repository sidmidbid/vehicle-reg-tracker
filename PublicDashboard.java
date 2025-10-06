package com.vehicletracker.gui.public_user;

import com.vehicletracker.dao.VehicleDAO;
import com.vehicletracker.model.User;
import com.vehicletracker.model.Vehicle;
import com.vehicletracker.gui.LoginFrame;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Dashboard for public users
 */
public class PublicDashboard extends JFrame {
    private User currentUser;
    private VehicleDAO vehicleDAO;
    
    private JTable vehicleTable;
    private DefaultTableModel tableModel;
    private JButton addVehicleButton;
    private JButton editVehicleButton;
    private JButton renewButton;
    private JButton profileButton;
    private JButton logoutButton;
    
    public PublicDashboard(User user) {
        this.currentUser = user;
        this.vehicleDAO = new VehicleDAO();
        
        initializeComponents();
        setupLayout();
        setupEventListeners();
        loadUserVehicles();
    }
    
    private void initializeComponents() {
        setTitle("Vehicle Registration Tracker - Dashboard (" + currentUser.getFullName() + ")");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        
        // Create table
        String[] columnNames = {
            "Vehicle No.", "Type", "Make", "Model", "Year", 
            "Registration Validity", "Insurance Validity", "Status"
        };
        
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        vehicleTable = new JTable(tableModel);
        vehicleTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        vehicleTable.setRowHeight(25);
        vehicleTable.getTableHeader().setReorderingAllowed(false);
        
        // Style table
        vehicleTable.setGridColor(Color.LIGHT_GRAY);
        vehicleTable.setShowGrid(true);
        vehicleTable.setIntercellSpacing(new Dimension(1, 1));
        
        // Create buttons
        addVehicleButton = createStyledButton("Register New Vehicle", new Color(46, 204, 113));
        editVehicleButton = createStyledButton("Edit Vehicle", new Color(52, 152, 219));
        renewButton = createStyledButton("Renew Registration", new Color(241, 196, 15));
        profileButton = createStyledButton("My Profile", new Color(155, 89, 182));
        logoutButton = createStyledButton("Logout", new Color(231, 76, 60));
    }
    
    private JButton createStyledButton(String text, Color backgroundColor) {
        JButton button = new JButton(text);
        button.setBackground(backgroundColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setPreferredSize(new Dimension(160, 35));
        
        // Add hover effect
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            Color originalColor = backgroundColor;
            Color hoverColor = backgroundColor.brighter();
            
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(hoverColor);
            }
            
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(originalColor);
            }
        });
        
        return button;
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        
        // Header panel
        JPanel headerPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                GradientPaint gradient = new GradientPaint(
                    0, 0, new Color(41, 128, 185),
                    0, getHeight(), new Color(52, 152, 219)
                );
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        headerPanel.setLayout(new BorderLayout());
        headerPanel.setPreferredSize(new Dimension(0, 80));
        
        // Title
        JLabel titleLabel = new JLabel("My Vehicle Dashboard");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 0));
        
        // Welcome label
        JLabel welcomeLabel = new JLabel("Welcome, " + currentUser.getFullName());
        welcomeLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        welcomeLabel.setForeground(Color.WHITE);
        welcomeLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 30));
        
        headerPanel.add(titleLabel, BorderLayout.WEST);
        headerPanel.add(welcomeLabel, BorderLayout.EAST);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        buttonPanel.setBackground(new Color(236, 240, 241));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        buttonPanel.add(addVehicleButton);
        buttonPanel.add(editVehicleButton);
        buttonPanel.add(renewButton);
        buttonPanel.add(profileButton);
        buttonPanel.add(Box.createHorizontalGlue());
        buttonPanel.add(logoutButton);
        
        // Main content panel
        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(Color.WHITE);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Table panel
        JScrollPane scrollPane = new JScrollPane(vehicleTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createEtchedBorder(),
            "My Registered Vehicles",
            0, 0,
            new Font("Segoe UI", Font.BOLD, 14),
            new Color(52, 73, 94)
        ));
        
        contentPanel.add(scrollPane, BorderLayout.CENTER);
        
        // Status panel
        JPanel statusPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        statusPanel.setBackground(Color.WHITE);
        statusPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
        
        JLabel statusLabel = new JLabel("Total Vehicles: 0");
        statusLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        statusLabel.setForeground(new Color(52, 73, 94));
        statusPanel.add(statusLabel);
        
        contentPanel.add(statusPanel, BorderLayout.SOUTH);
        
        add(headerPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);
        add(contentPanel, BorderLayout.SOUTH);
    }
    
    private void setupEventListeners() {
        addVehicleButton.addActionListener(e -> openVehicleRegistrationForm());
        editVehicleButton.addActionListener(e -> editSelectedVehicle());
        renewButton.addActionListener(e -> renewSelectedVehicle());
        profileButton.addActionListener(e -> openProfileEditor());
        logoutButton.addActionListener(e -> logout());
        
        // Double-click to view vehicle details
        vehicleTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                if (evt.getClickCount() == 2) {
                    viewVehicleDetails();
                }
            }
        });
        
        // Selection listener for enabling/disabling buttons
        vehicleTable.getSelectionModel().addListSelectionListener(e -> {
            boolean hasSelection = vehicleTable.getSelectedRow() != -1;
            editVehicleButton.setEnabled(hasSelection);
            renewButton.setEnabled(hasSelection);
        });
    }
    
    private void loadUserVehicles() {
        SwingWorker<List<Vehicle>, Void> worker = new SwingWorker<List<Vehicle>, Void>() {
            @Override
            protected List<Vehicle> doInBackground() throws Exception {
                return vehicleDAO.getVehiclesByOwnerId(currentUser.getUserId());
            }
            
            @Override
            protected void done() {
                try {
                    List<Vehicle> vehicles = get();
                    updateVehicleTable(vehicles);
                    updateStatusLabel(vehicles.size());
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(PublicDashboard.this,
                        "Error loading vehicles: " + ex.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                }
            }
        };
        
        worker.execute();
    }
    
    private void updateVehicleTable(List<Vehicle> vehicles) {
        tableModel.setRowCount(0);
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        
        for (Vehicle vehicle : vehicles) {
            Object[] rowData = {
                vehicle.getVehicleNumber(),
                vehicle.getVehicleType().name(),
                vehicle.getMake(),
                vehicle.getModel(),
                vehicle.getYearOfManufacture(),
                vehicle.getRegistrationValidity().format(dateFormatter),
                vehicle.getInsuranceValidity() != null ? 
                    vehicle.getInsuranceValidity().format(dateFormatter) : "N/A",
                vehicle.getStatus().name()
            };
            tableModel.addRow(rowData);
        }
    }
    
    private void updateStatusLabel(int count) {
        Component[] components = ((JPanel) getContentPane().getComponent(2)).getComponents();
        if (components.length > 0 && components[1] instanceof JPanel) {
            JPanel statusPanel = (JPanel) components[1];
            if (statusPanel.getComponentCount() > 0 && statusPanel.getComponent(0) instanceof JLabel) {
                JLabel statusLabel = (JLabel) statusPanel.getComponent(0);
                statusLabel.setText("Total Vehicles: " + count);
            }
        }
    }
    
    private void openVehicleRegistrationForm() {
        new VehicleRegistrationFrame(this, currentUser).setVisible(true);
    }
    
    private void editSelectedVehicle() {
        int selectedRow = vehicleTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a vehicle to edit.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String vehicleNumber = (String) tableModel.getValueAt(selectedRow, 0);
        Vehicle vehicle = vehicleDAO.getVehicleByNumber(vehicleNumber);
        
        if (vehicle != null) {
            new VehicleEditFrame(this, vehicle).setVisible(true);
        }
    }
    
    private void renewSelectedVehicle() {
        int selectedRow = vehicleTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a vehicle to renew.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Implementation for renewal would go here
        JOptionPane.showMessageDialog(this, 
            "Vehicle renewal feature will be implemented here.", 
            "Feature Coming Soon", 
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void viewVehicleDetails() {
        int selectedRow = vehicleTable.getSelectedRow();
        if (selectedRow == -1) return;
        
        String vehicleNumber = (String) tableModel.getValueAt(selectedRow, 0);
        Vehicle vehicle = vehicleDAO.getVehicleByNumber(vehicleNumber);
        
        if (vehicle != null) {
            new VehicleDetailsFrame(vehicle).setVisible(true);
        }
    }
    
    private void openProfileEditor() {
        new UserProfileFrame(this, currentUser).setVisible(true);
    }
    
    private void logout() {
        int result = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to logout?",
            "Confirm Logout",
            JOptionPane.YES_NO_OPTION);
        
        if (result == JOptionPane.YES_OPTION) {
            this.dispose();
            new LoginFrame().setVisible(true);
        }
    }
    
    public void refreshVehicleData() {
        loadUserVehicles();
    }
}