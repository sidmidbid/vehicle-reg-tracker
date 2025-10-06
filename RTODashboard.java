

package com.vehicletracker.gui.rto;
import com.vehicletracker.gui.public_user.VehicleDetailsFrame;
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
 * Dashboard for RTO Officers
 */
public class RTODashboard extends JFrame {
    private User currentUser;
    private VehicleDAO vehicleDAO;
    
    private JTabbedPane tabbedPane;
    private JTable allVehiclesTable;
    private JTable searchResultsTable;
    private DefaultTableModel allVehiclesModel;
    private DefaultTableModel searchResultsModel;
    private JTextField searchField;
    private JButton searchButton;
    private JButton approveButton;
    private JButton rejectButton;
    private JButton viewDetailsButton;
    private JButton logoutButton;
    
    public RTODashboard(User user) {
        this.currentUser = user;
        this.vehicleDAO = new VehicleDAO();
        
        initializeComponents();
        setupLayout();
        setupEventListeners();
        loadAllVehicles();
    }
    
    private void initializeComponents() {
        setTitle("RTO Officer Dashboard - " + currentUser.getFullName());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        
        // Create tabbed pane
        tabbedPane = new JTabbedPane();
        
        // Create tables
        String[] columnNames = {
            "Vehicle No.", "Owner", "Type", "Make", "Model", "Year", 
            "Registration Date", "Registration Validity", "Status"
        };
        
        allVehiclesModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        searchResultsModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        allVehiclesTable = new JTable(allVehiclesModel);
        searchResultsTable = new JTable(searchResultsModel);
        
        setupTable(allVehiclesTable);
        setupTable(searchResultsTable);
        
        // Create search components
        searchField = new JTextField(20);
        searchField.setPreferredSize(new Dimension(300, 30));
        
        // Create buttons
        searchButton = createStyledButton("Search", new Color(52, 152, 219));
        approveButton = createStyledButton("Approve Registration", new Color(46, 204, 113));
        rejectButton = createStyledButton("Reject Registration", new Color(231, 76, 60));
        viewDetailsButton = createStyledButton("View Details", new Color(155, 89, 182));
        logoutButton = createStyledButton("Logout", new Color(149, 165, 166));
        
        // Initially disable action buttons
        approveButton.setEnabled(false);
        rejectButton.setEnabled(false);
        viewDetailsButton.setEnabled(false);
    }
    
    private void setupTable(JTable table) {
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setRowHeight(25);
        table.getTableHeader().setReorderingAllowed(false);
        table.setGridColor(Color.LIGHT_GRAY);
        table.setShowGrid(true);
        table.setIntercellSpacing(new Dimension(1, 1));
        
        // Set column widths
        table.getColumnModel().getColumn(0).setPreferredWidth(100); // Vehicle No
        table.getColumnModel().getColumn(1).setPreferredWidth(150); // Owner
        table.getColumnModel().getColumn(2).setPreferredWidth(80);  // Type
        table.getColumnModel().getColumn(3).setPreferredWidth(100); // Make
        table.getColumnModel().getColumn(4).setPreferredWidth(100); // Model
        table.getColumnModel().getColumn(5).setPreferredWidth(60);  // Year
        table.getColumnModel().getColumn(6).setPreferredWidth(120); // Reg Date
        table.getColumnModel().getColumn(7).setPreferredWidth(120); // Validity
        table.getColumnModel().getColumn(8).setPreferredWidth(80);  // Status
    }
    
    private JButton createStyledButton(String text, Color backgroundColor) {
        JButton button = new JButton(text);
        button.setBackground(backgroundColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setFont(new Font("Segoe UI", Font.BOLD, 11));
        button.setPreferredSize(new Dimension(140, 35));
        
        // Add hover effect
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            Color originalColor = backgroundColor;
            Color hoverColor = backgroundColor.brighter();
            
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                if (button.isEnabled()) {
                    button.setBackground(hoverColor);
                }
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
                    0, 0, new Color(231, 76, 60),
                    0, getHeight(), new Color(192, 57, 43)
                );
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        headerPanel.setLayout(new BorderLayout());
        headerPanel.setPreferredSize(new Dimension(0, 80));
        
        // Title
        JLabel titleLabel = new JLabel("RTO Officer Dashboard");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 0));
        
        // Welcome label
        JLabel welcomeLabel = new JLabel("Officer: " + currentUser.getFullName());
        welcomeLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        welcomeLabel.setForeground(Color.WHITE);
        welcomeLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 30));
        
        headerPanel.add(titleLabel, BorderLayout.WEST);
        headerPanel.add(welcomeLabel, BorderLayout.EAST);
        
        // Create tabs
        setupAllVehiclesTab();
        setupSearchTab();
        
        // Action panel
        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        actionPanel.setBackground(new Color(236, 240, 241));
        actionPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        actionPanel.add(approveButton);
        actionPanel.add(rejectButton);
        actionPanel.add(viewDetailsButton);
        actionPanel.add(Box.createHorizontalGlue());
        actionPanel.add(logoutButton);
        
        add(headerPanel, BorderLayout.NORTH);
        add(tabbedPane, BorderLayout.CENTER);
        add(actionPanel, BorderLayout.SOUTH);
    }
    
    private void setupAllVehiclesTab() {
        JPanel allVehiclesPanel = new JPanel(new BorderLayout());
        allVehiclesPanel.setBackground(Color.WHITE);
        allVehiclesPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JScrollPane scrollPane = new JScrollPane(allVehiclesTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createEtchedBorder(),
            "All Registered Vehicles",
            0, 0,
            new Font("Segoe UI", Font.BOLD, 14),
            new Color(52, 73, 94)
        ));
        
        // Status panel
        JPanel statusPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        statusPanel.setBackground(Color.WHITE);
        
        JLabel statusLabel = new JLabel("Total Vehicles: 0");
        statusLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        statusLabel.setForeground(new Color(52, 73, 94));
        statusPanel.add(statusLabel);
        
        allVehiclesPanel.add(scrollPane, BorderLayout.CENTER);
        allVehiclesPanel.add(statusPanel, BorderLayout.SOUTH);
        
        tabbedPane.addTab("All Vehicles", allVehiclesPanel);
    }
    
    private void setupSearchTab() {
        JPanel searchPanel = new JPanel(new BorderLayout());
        searchPanel.setBackground(Color.WHITE);
        searchPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Search controls
        JPanel searchControlPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchControlPanel.setBackground(Color.WHITE);
        searchControlPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createEtchedBorder(),
            "Search Vehicles",
            0, 0,
            new Font("Segoe UI", Font.BOLD, 14),
            new Color(52, 73, 94)
        ));
        
        JLabel searchLabel = new JLabel("Search:");
        searchLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        
        searchControlPanel.add(searchLabel);
        searchControlPanel.add(searchField);
        searchControlPanel.add(searchButton);
        
        // Results table
        JScrollPane searchScrollPane = new JScrollPane(searchResultsTable);
        searchScrollPane.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createEtchedBorder(),
            "Search Results",
            0, 0,
            new Font("Segoe UI", Font.BOLD, 14),
            new Color(52, 73, 94)
        ));
        
        searchPanel.add(searchControlPanel, BorderLayout.NORTH);
        searchPanel.add(searchScrollPane, BorderLayout.CENTER);
        
        tabbedPane.addTab("Search", searchPanel);
    }
    
    private void setupEventListeners() {
        searchButton.addActionListener(e -> performSearch());
        approveButton.addActionListener(e -> approveVehicle());
        rejectButton.addActionListener(e -> rejectVehicle());
        viewDetailsButton.addActionListener(e -> viewVehicleDetails());
        logoutButton.addActionListener(e -> logout());
        
        // Search on Enter key
        searchField.addActionListener(e -> performSearch());
        
        // Selection listeners
        allVehiclesTable.getSelectionModel().addListSelectionListener(e -> {
            boolean hasSelection = allVehiclesTable.getSelectedRow() != -1;
            updateActionButtons(hasSelection);
        });
        
        searchResultsTable.getSelectionModel().addListSelectionListener(e -> {
            boolean hasSelection = searchResultsTable.getSelectedRow() != -1;
            updateActionButtons(hasSelection);
        });
        
        // Double-click to view details
        allVehiclesTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                if (evt.getClickCount() == 2) {
                    viewVehicleDetails();
                }
            }
        });
        
        searchResultsTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                if (evt.getClickCount() == 2) {
                    viewVehicleDetails();
                }
            }
        });
    }
    
    private void updateActionButtons(boolean hasSelection) {
        approveButton.setEnabled(hasSelection);
        rejectButton.setEnabled(hasSelection);
        viewDetailsButton.setEnabled(hasSelection);
    }
    
    private void loadAllVehicles() {
        SwingWorker<List<Vehicle>, Void> worker = new SwingWorker<List<Vehicle>, Void>() {
            @Override
            protected List<Vehicle> doInBackground() throws Exception {
                return vehicleDAO.getAllVehicles();
            }
            
            @Override
            protected void done() {
                try {
                    List<Vehicle> vehicles = get();
                    updateVehicleTable(allVehiclesModel, vehicles);
                    updateStatusLabel(vehicles.size());
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(RTODashboard.this,
                        "Error loading vehicles: " + ex.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                }
            }
        };
        
        worker.execute();
    }
    
    private void performSearch() {
        String searchTerm = searchField.getText().trim();
        if (searchTerm.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter search term!", "Search", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        SwingWorker<List<Vehicle>, Void> worker = new SwingWorker<List<Vehicle>, Void>() {
            @Override
            protected List<Vehicle> doInBackground() throws Exception {
                return vehicleDAO.searchVehicles(searchTerm);
            }
            
            @Override
            protected void done() {
                try {
                    List<Vehicle> vehicles = get();
                    updateVehicleTable(searchResultsModel, vehicles);
                    
                    if (vehicles.isEmpty()) {
                        JOptionPane.showMessageDialog(RTODashboard.this,
                            "No vehicles found matching the search criteria.",
                            "Search Results",
                            JOptionPane.INFORMATION_MESSAGE);
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(RTODashboard.this,
                        "Error performing search: " + ex.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                }
            }
        };
        
        worker.execute();
    }
    
    private void updateVehicleTable(DefaultTableModel model, List<Vehicle> vehicles) {
        model.setRowCount(0);
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        
        for (Vehicle vehicle : vehicles) {
            Object[] rowData = {
                vehicle.getVehicleNumber(),
                vehicle.getOwnerName(),
                vehicle.getVehicleType().name(),
                vehicle.getMake(),
                vehicle.getModel(),
                vehicle.getYearOfManufacture(),
                vehicle.getRegistrationDate().format(dateFormatter),
                vehicle.getRegistrationValidity().format(dateFormatter),
                vehicle.getStatus().name()
            };
            model.addRow(rowData);
        }
    }
    
    private void updateStatusLabel(int count) {
        // Update status label in All Vehicles tab
        Component comp = tabbedPane.getComponentAt(0);
        if (comp instanceof JPanel) {
            JPanel panel = (JPanel) comp;
            Component statusComp = panel.getComponent(1);
            if (statusComp instanceof JPanel) {
                JPanel statusPanel = (JPanel) statusComp;
                if (statusPanel.getComponentCount() > 0) {
                    JLabel statusLabel = (JLabel) statusPanel.getComponent(0);
                    statusLabel.setText("Total Vehicles: " + count);
                }
            }
        }
    }
    
    private void approveVehicle() {
        JTable activeTable = getActiveTable();
        int selectedRow = activeTable.getSelectedRow();
        if (selectedRow == -1) return;
        
        String vehicleNumber = (String) activeTable.getModel().getValueAt(selectedRow, 0);
        
        int result = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to approve registration for vehicle: " + vehicleNumber + "?",
            "Confirm Approval",
            JOptionPane.YES_NO_OPTION);
        
        if (result == JOptionPane.YES_OPTION) {
            // Implementation for approval would go here
            JOptionPane.showMessageDialog(this,
                "Vehicle registration approved successfully!",
                "Approved",
                JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void rejectVehicle() {
        JTable activeTable = getActiveTable();
        int selectedRow = activeTable.getSelectedRow();
        if (selectedRow == -1) return;
        
        String vehicleNumber = (String) activeTable.getModel().getValueAt(selectedRow, 0);
        
        String reason = JOptionPane.showInputDialog(this,
            "Please enter reason for rejection:",
            "Reject Registration",
            JOptionPane.QUESTION_MESSAGE);
        
        if (reason != null && !reason.trim().isEmpty()) {
            // Implementation for rejection would go here
            JOptionPane.showMessageDialog(this,
                "Vehicle registration rejected!",
                "Rejected",
                JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void viewVehicleDetails() {
        JTable activeTable = getActiveTable();
        int selectedRow = activeTable.getSelectedRow();
        if (selectedRow == -1) return;
        
        String vehicleNumber = (String) activeTable.getModel().getValueAt(selectedRow, 0);
        Vehicle vehicle = vehicleDAO.getVehicleByNumber(vehicleNumber);
        
        if (vehicle != null) {
            new VehicleDetailsFrame(vehicle).setVisible(true);
        }
    }
    
    private JTable getActiveTable() {
        int selectedTab = tabbedPane.getSelectedIndex();
        return selectedTab == 0 ? allVehiclesTable : searchResultsTable;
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
}