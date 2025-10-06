
package com.vehicletracker.gui.admin;
import com.vehicletracker.gui.public_user.VehicleDetailsFrame;
import com.vehicletracker.dao.UserDAO;
import com.vehicletracker.dao.VehicleDAO;
import com.vehicletracker.model.User;
import com.vehicletracker.model.Vehicle;
import com.vehicletracker.gui.LoginFrame;
import java.time.LocalDate;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Dashboard for System Administrators
 */
public class AdminDashboard extends JFrame {
    private User currentUser;
    private UserDAO userDAO;
    private VehicleDAO vehicleDAO;
    
    private JTabbedPane tabbedPane;
    private JTable usersTable;
    private JTable vehiclesTable;
    private DefaultTableModel usersModel;
    private DefaultTableModel vehiclesModel;
    
    private JButton addUserButton;
    private JButton editUserButton;
    private JButton deleteUserButton;
    private JButton generateReportButton;
    private JButton systemSettingsButton;
    private JButton logoutButton;
    
    public AdminDashboard(User user) {
        this.currentUser = user;
        this.userDAO = new UserDAO();
        this.vehicleDAO = new VehicleDAO();
        
        initializeComponents();
        setupLayout();
        setupEventListeners();
        loadData();
    }
    
    private void initializeComponents() {
        setTitle("System Administrator Dashboard - " + currentUser.getFullName());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        
        // Create tabbed pane
        tabbedPane = new JTabbedPane();
        
        // Users table
        String[] userColumnNames = {
            "User ID", "Username", "Full Name", "Email", "User Type", "Phone", "Created Date"
        };
        
        usersModel = new DefaultTableModel(userColumnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        usersTable = new JTable(usersModel);
        setupTable(usersTable);
        
        // Vehicles table
        String[] vehicleColumnNames = {
            "Vehicle No.", "Owner", "Type", "Make", "Model", "Year", 
            "Registration Date", "Status"
        };
        
        vehiclesModel = new DefaultTableModel(vehicleColumnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        vehiclesTable = new JTable(vehiclesModel);
        setupTable(vehiclesTable);
        
        // Create buttons
        addUserButton = createStyledButton("Add User", new Color(46, 204, 113));
        editUserButton = createStyledButton("Edit User", new Color(52, 152, 219));
        deleteUserButton = createStyledButton("Delete User", new Color(231, 76, 60));
        generateReportButton = createStyledButton("Generate Report", new Color(155, 89, 182));
        systemSettingsButton = createStyledButton("System Settings", new Color(149, 165, 166));
        logoutButton = createStyledButton("Logout", new Color(127, 140, 141));
        
        // Initially disable action buttons
        editUserButton.setEnabled(false);
        deleteUserButton.setEnabled(false);
    }
    
    private void setupTable(JTable table) {
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setRowHeight(25);
        table.getTableHeader().setReorderingAllowed(false);
        table.setGridColor(Color.LIGHT_GRAY);
        table.setShowGrid(true);
        table.setIntercellSpacing(new Dimension(1, 1));
    }
    
    private JButton createStyledButton(String text, Color backgroundColor) {
        JButton button = new JButton(text);
        button.setBackground(backgroundColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setFont(new Font("Segoe UI", Font.BOLD, 11));
        button.setPreferredSize(new Dimension(130, 35));
        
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
                    0, 0, new Color(142, 68, 173),
                    0, getHeight(), new Color(109, 33, 119)
                );
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        headerPanel.setLayout(new BorderLayout());
        headerPanel.setPreferredSize(new Dimension(0, 80));
        
        // Title
        JLabel titleLabel = new JLabel("System Administrator Dashboard");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 0));
        
        // Welcome label
        JLabel welcomeLabel = new JLabel("Admin: " + currentUser.getFullName());
        welcomeLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        welcomeLabel.setForeground(Color.WHITE);
        welcomeLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 30));
        
        headerPanel.add(titleLabel, BorderLayout.WEST);
        headerPanel.add(welcomeLabel, BorderLayout.EAST);
        
        // Create tabs
        setupUsersTab();
        setupVehiclesTab();
        setupDashboardTab();
        
        // Action panel
        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        actionPanel.setBackground(new Color(236, 240, 241));
        actionPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        actionPanel.add(addUserButton);
        actionPanel.add(editUserButton);
        actionPanel.add(deleteUserButton);
        actionPanel.add(generateReportButton);
        actionPanel.add(systemSettingsButton);
        actionPanel.add(Box.createHorizontalGlue());
        actionPanel.add(logoutButton);
        
        add(headerPanel, BorderLayout.NORTH);
        add(tabbedPane, BorderLayout.CENTER);
        add(actionPanel, BorderLayout.SOUTH);
    }
    
    private void setupUsersTab() {
        JPanel usersPanel = new JPanel(new BorderLayout());
        usersPanel.setBackground(Color.WHITE);
        usersPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JScrollPane usersScrollPane = new JScrollPane(usersTable);
        usersScrollPane.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createEtchedBorder(),
            "System Users",
            0, 0,
            new Font("Segoe UI", Font.BOLD, 14),
            new Color(52, 73, 94)
        ));
        
        // Stats panel
        JPanel userStatsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        userStatsPanel.setBackground(Color.WHITE);
        
        JLabel userCountLabel = new JLabel("Total Users: 0");
        userCountLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        userCountLabel.setForeground(new Color(52, 73, 94));
        userStatsPanel.add(userCountLabel);
        
        usersPanel.add(usersScrollPane, BorderLayout.CENTER);
        usersPanel.add(userStatsPanel, BorderLayout.SOUTH);
        
        tabbedPane.addTab("Users", usersPanel);
    }
    
    private void setupVehiclesTab() {
        JPanel vehiclesPanel = new JPanel(new BorderLayout());
        vehiclesPanel.setBackground(Color.WHITE);
        vehiclesPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JScrollPane vehiclesScrollPane = new JScrollPane(vehiclesTable);
        vehiclesScrollPane.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createEtchedBorder(),
            "All Vehicles",
            0, 0,
            new Font("Segoe UI", Font.BOLD, 14),
            new Color(52, 73, 94)
        ));
        
        // Stats panel
        JPanel vehicleStatsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        vehicleStatsPanel.setBackground(Color.WHITE);
        
        JLabel vehicleCountLabel = new JLabel("Total Vehicles: 0");
        vehicleCountLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        vehicleCountLabel.setForeground(new Color(52, 73, 94));
        vehicleStatsPanel.add(vehicleCountLabel);
        
        vehiclesPanel.add(vehiclesScrollPane, BorderLayout.CENTER);
        vehiclesPanel.add(vehicleStatsPanel, BorderLayout.SOUTH);
        
        tabbedPane.addTab("Vehicles", vehiclesPanel);
    }
    
    private void setupDashboardTab() {
        JPanel dashboardPanel = new JPanel(new GridLayout(2, 2, 20, 20));
        dashboardPanel.setBackground(Color.WHITE);
        dashboardPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        
        // Create dashboard cards
        JPanel usersCard = createDashboardCard("Total Users", "0", new Color(52, 152, 219));
        JPanel vehiclesCard = createDashboardCard("Total Vehicles", "0", new Color(46, 204, 113));
        JPanel activeCard = createDashboardCard("Active Registrations", "0", new Color(241, 196, 15));
        JPanel expiredCard = createDashboardCard("Expiring Soon", "0", new Color(231, 76, 60));
        
        dashboardPanel.add(usersCard);
        dashboardPanel.add(vehiclesCard);
        dashboardPanel.add(activeCard);
        dashboardPanel.add(expiredCard);
        
        tabbedPane.addTab("Dashboard", dashboardPanel);
    }
    
    private JPanel createDashboardCard(String title, String value, Color color) {
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Gradient background
                GradientPaint gradient = new GradientPaint(
                    0, 0, color,
                    0, getHeight(), color.darker()
                );
                g2d.setPaint(gradient);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
            }
        };
        
        card.setLayout(new BorderLayout());
        card.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 36));
        valueLabel.setForeground(Color.WHITE);
        valueLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);
        
        return card;
    }
    
    private void setupEventListeners() {
        addUserButton.addActionListener(e -> addNewUser());
        editUserButton.addActionListener(e -> editSelectedUser());
        deleteUserButton.addActionListener(e -> deleteSelectedUser());
        generateReportButton.addActionListener(e -> generateReport());
        systemSettingsButton.addActionListener(e -> openSystemSettings());
        logoutButton.addActionListener(e -> logout());
        
        // Selection listeners
        usersTable.getSelectionModel().addListSelectionListener(e -> {
            boolean hasSelection = usersTable.getSelectedRow() != -1;
            editUserButton.setEnabled(hasSelection);
            deleteUserButton.setEnabled(hasSelection);
        });
        
        // Double-click listeners
        usersTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                if (evt.getClickCount() == 2) {
                    editSelectedUser();
                }
            }
        });
        
        vehiclesTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                if (evt.getClickCount() == 2) {
                    viewVehicleDetails();
                }
            }
        });
    }
    
    private void loadData() {
        loadUsers();
        loadVehicles();
        updateDashboardStats();
    }
    
    private void loadUsers() {
        SwingWorker<List<User>, Void> worker = new SwingWorker<List<User>, Void>() {
            @Override
            protected List<User> doInBackground() throws Exception {
                return userDAO.getAllUsers();
            }
            
            @Override
            protected void done() {
                try {
                    List<User> users = get();
                    updateUsersTable(users);
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(AdminDashboard.this,
                        "Error loading users: " + ex.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                }
            }
        };
        
        worker.execute();
    }
    
    private void loadVehicles() {
        SwingWorker<List<Vehicle>, Void> worker = new SwingWorker<List<Vehicle>, Void>() {
            @Override
            protected List<Vehicle> doInBackground() throws Exception {
                return vehicleDAO.getAllVehicles();
            }
            
            @Override
            protected void done() {
                try {
                    List<Vehicle> vehicles = get();
                    updateVehiclesTable(vehicles);
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(AdminDashboard.this,
                        "Error loading vehicles: " + ex.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                }
            }
        };
        
        worker.execute();
    }
    
    private void updateUsersTable(List<User> users) {
        usersModel.setRowCount(0);
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        
        for (User user : users) {
            Object[] rowData = {
                user.getUserId(),
                user.getUsername(),
                user.getFullName(),
                user.getEmail(),
                user.getUserType().name(),
                user.getPhone() != null ? user.getPhone() : "N/A",
                user.getCreatedAt() != null ? user.getCreatedAt().format(dateFormatter) : "N/A"
            };
            usersModel.addRow(rowData);
        }
        
        updateUserStats(users.size());
    }
    
    private void updateVehiclesTable(List<Vehicle> vehicles) {
        vehiclesModel.setRowCount(0);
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
                vehicle.getStatus().name()
            };
            vehiclesModel.addRow(rowData);
        }
        
        updateVehicleStats(vehicles.size());
    }
    
    private void updateUserStats(int count) {
        updateStatsLabel(0, "Total Users: " + count);
    }
    
    private void updateVehicleStats(int count) {
        updateStatsLabel(1, "Total Vehicles: " + count);
    }
    
    private void updateStatsLabel(int tabIndex, String text) {
        Component comp = tabbedPane.getComponentAt(tabIndex);
        if (comp instanceof JPanel) {
            JPanel panel = (JPanel) comp;
            Component statsComp = panel.getComponent(1);
            if (statsComp instanceof JPanel) {
                JPanel statsPanel = (JPanel) statsComp;
                if (statsPanel.getComponentCount() > 0) {
                    JLabel statsLabel = (JLabel) statsPanel.getComponent(0);
                    statsLabel.setText(text);
                }
            }
        }
    }
    
    private void updateDashboardStats() {
        SwingWorker<int[], Void> worker = new SwingWorker<int[], Void>() {
            @Override
            protected int[] doInBackground() throws Exception {
                // Get actual counts from database
                int userCount = userDAO.getAllUsers().size();
                int vehicleCount = vehicleDAO.getAllVehicles().size();
                
                // Count active vehicles
                int activeCount = 0;
                List<Vehicle> allVehicles = vehicleDAO.getAllVehicles();
                for (Vehicle v : allVehicles) {
                    if (v.getStatus() == Vehicle.VehicleStatus.ACTIVE) {
                        activeCount++;
                    }
                }
                
                // Count vehicles expiring within 30 days
                int expiringCount = 0;
                LocalDate thirtyDaysFromNow = LocalDate.now().plusDays(30);
                for (Vehicle v : allVehicles) {
                    if (v.getRegistrationValidity().isBefore(thirtyDaysFromNow)) {
                        expiringCount++;
                    }
                }
                
                return new int[]{userCount, vehicleCount, activeCount, expiringCount};
            }
            
            @Override
            protected void done() {
                try {
                    int[] stats = get();
                    updateDashboardCards(stats[0], stats[1], stats[2], stats[3]);
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        };
        
        worker.execute();
    }
    
    private void addNewUser() {
        JOptionPane.showMessageDialog(this,
            "Add User functionality would be implemented here.",
            "Feature Coming Soon",
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void editSelectedUser() {
        int selectedRow = usersTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a user to edit.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        JOptionPane.showMessageDialog(this,
            "Edit User functionality would be implemented here.",
            "Feature Coming Soon",
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void deleteSelectedUser() {
        int selectedRow = usersTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a user to delete.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String username = (String) usersModel.getValueAt(selectedRow, 1);
        int result = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to delete user: " + username + "?\nThis action cannot be undone.",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);
        
        if (result == JOptionPane.YES_OPTION) {
            JOptionPane.showMessageDialog(this,
                "Delete User functionality would be implemented here.",
                "Feature Coming Soon",
                JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void generateReport() {
        JOptionPane.showMessageDialog(this,
            "Report generation functionality would be implemented here.",
            "Feature Coming Soon",
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void openSystemSettings() {
        JOptionPane.showMessageDialog(this,
            "System Settings functionality would be implemented here.",
            "Feature Coming Soon",
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void viewVehicleDetails() {
        int selectedRow = vehiclesTable.getSelectedRow();
        if (selectedRow == -1) return;
        
        String vehicleNumber = (String) vehiclesModel.getValueAt(selectedRow, 0);
        Vehicle vehicle = vehicleDAO.getVehicleByNumber(vehicleNumber);
        
        if (vehicle != null) {
            new VehicleDetailsFrame(vehicle).setVisible(true);
        }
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
        
        private void updateDashboardCards(int userCount, int vehicleCount, int activeCount, int expiringCount) {
            // Update dashboard tab (index 2)
            Component dashboardTab = tabbedPane.getComponentAt(2);
            if (dashboardTab instanceof JPanel) {
                JPanel dashboard = (JPanel) dashboardTab;
                Component[] cards = dashboard.getComponents();
                
                updateCardValue(cards[0], String.valueOf(userCount));      // Total Users
                updateCardValue(cards[1], String.valueOf(vehicleCount));   // Total Vehicles  
                updateCardValue(cards[2], String.valueOf(activeCount));    // Active Registrations
                updateCardValue(cards[3], String.valueOf(expiringCount));  // Expiring Soon
            }
        }

        private void updateCardValue(Component card, String value) {
            if (card instanceof JPanel) {
                JPanel cardPanel = (JPanel) card;
                Component[] components = cardPanel.getComponents();
                for (Component comp : components) {
                    if (comp instanceof JLabel) {
                        JLabel label = (JLabel) comp;
                        if (label.getFont().getSize() == 36) { // This is the value label
                            label.setText(value);
                            break;
                        }
                    }
                }
            }
    }
}