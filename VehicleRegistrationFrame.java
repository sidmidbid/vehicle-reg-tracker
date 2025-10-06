package com.vehicletracker.gui.public_user;

import com.vehicletracker.dao.VehicleDAO;
import com.vehicletracker.model.User;
import com.vehicletracker.model.Vehicle;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;

/**
 * Vehicle registration form for public users
 */
public class VehicleRegistrationFrame extends JFrame {
    private PublicDashboard parentDashboard;
    private User currentUser;
    private VehicleDAO vehicleDAO;
    
    private JTextField vehicleNumberField;
    private JComboBox<String> vehicleTypeCombo;
    private JTextField makeField;
    private JTextField modelField;
    private JSpinner yearSpinner;
    private JTextField engineNumberField;
    private JTextField chassisNumberField;
    private JComboBox<String> fuelTypeCombo;
    private JTextField colorField;
    private JTextField insuranceNumberField;
    private JTextField pollutionCertField;
    private JButton registerButton;
    private JButton cancelButton;
    
    public VehicleRegistrationFrame(PublicDashboard parent, User user) {
        this.parentDashboard = parent;
        this.currentUser = user;
        this.vehicleDAO = new VehicleDAO();
        
        initializeComponents();
        setupLayout();
        setupEventListeners();
    }
    
    private void initializeComponents() {
        setTitle("Register New Vehicle");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
        
        // Create form fields
        vehicleNumberField = new JTextField(15);
        
        String[] vehicleTypes = {"CAR", "MOTORCYCLE", "TRUCK", "BUS", "AUTO", "OTHER"};
        vehicleTypeCombo = new JComboBox<>(vehicleTypes);
        
        makeField = new JTextField(15);
        modelField = new JTextField(15);
        
        yearSpinner = new JSpinner(new SpinnerNumberModel(LocalDate.now().getYear(), 1900, LocalDate.now().getYear(), 1));
        
        engineNumberField = new JTextField(15);
        chassisNumberField = new JTextField(15);
        
        String[] fuelTypes = {"PETROL", "DIESEL", "ELECTRIC", "HYBRID", "CNG"};
        fuelTypeCombo = new JComboBox<>(fuelTypes);
        
        colorField = new JTextField(15);
        insuranceNumberField = new JTextField(15);
        pollutionCertField = new JTextField(15);
        
        registerButton = new JButton("Register Vehicle");
        cancelButton = new JButton("Cancel");
        
        // Style components
        Color primaryColor = new Color(46, 204, 113);
        Color secondaryColor = new Color(149, 165, 166);
        
        registerButton.setBackground(primaryColor);
        registerButton.setForeground(Color.WHITE);
        registerButton.setFocusPainted(false);
        registerButton.setBorderPainted(false);
        registerButton.setPreferredSize(new Dimension(150, 35));
        
        cancelButton.setBackground(secondaryColor);
        cancelButton.setForeground(Color.WHITE);
        cancelButton.setFocusPainted(false);
        cancelButton.setBorderPainted(false);
        cancelButton.setPreferredSize(new Dimension(100, 35));
        
        // Set field sizes
        Dimension fieldSize = new Dimension(200, 30);
        vehicleNumberField.setPreferredSize(fieldSize);
        vehicleTypeCombo.setPreferredSize(fieldSize);
        makeField.setPreferredSize(fieldSize);
        modelField.setPreferredSize(fieldSize);
        yearSpinner.setPreferredSize(fieldSize);
        engineNumberField.setPreferredSize(fieldSize);
        chassisNumberField.setPreferredSize(fieldSize);
        fuelTypeCombo.setPreferredSize(fieldSize);
        colorField.setPreferredSize(fieldSize);
        insuranceNumberField.setPreferredSize(fieldSize);
        pollutionCertField.setPreferredSize(fieldSize);
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        
        // Main panel with gradient background
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                GradientPaint gradient = new GradientPaint(
                    0, 0, new Color(46, 204, 113),
                    0, getHeight(), new Color(39, 174, 96)
                );
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        mainPanel.setLayout(new GridBagLayout());
        
        // Form panel
        JPanel formPanel = new JPanel();
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createRaisedBevelBorder(),
            BorderFactory.createEmptyBorder(30, 40, 30, 40)
        ));
        formPanel.setLayout(new GridBagLayout());
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;
        
        // Title
        JLabel titleLabel = new JLabel("Vehicle Registration Form");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titleLabel.setForeground(new Color(46, 204, 113));
        gbc.gridx = 0; gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(titleLabel, gbc);
        
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;
        
        // Form fields
        addFormField(formPanel, gbc, "Vehicle Number:", vehicleNumberField, 1);
        addFormField(formPanel, gbc, "Vehicle Type:", vehicleTypeCombo, 2);
        addFormField(formPanel, gbc, "Make:", makeField, 3);
        addFormField(formPanel, gbc, "Model:", modelField, 4);
        addFormField(formPanel, gbc, "Year:", yearSpinner, 5);
        addFormField(formPanel, gbc, "Engine Number:", engineNumberField, 6);
        addFormField(formPanel, gbc, "Chassis Number:", chassisNumberField, 7);
        addFormField(formPanel, gbc, "Fuel Type:", fuelTypeCombo, 8);
        addFormField(formPanel, gbc, "Color:", colorField, 9);
        addFormField(formPanel, gbc, "Insurance Number:", insuranceNumberField, 10);
        addFormField(formPanel, gbc, "Pollution Cert No:", pollutionCertField, 11);
        
        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.add(registerButton);
        buttonPanel.add(cancelButton);
        
        gbc.gridx = 0; gbc.gridy = 12;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(20, 10, 10, 10);
        formPanel.add(buttonPanel, gbc);
        
        mainPanel.add(formPanel);
        add(mainPanel, BorderLayout.CENTER);
        
        setSize(500, 700);
        setLocationRelativeTo(parentDashboard);
    }
    
    private void addFormField(JPanel parent, GridBagConstraints gbc, String labelText, JComponent field, int row) {
        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Segoe UI", Font.BOLD, 12));
        
        gbc.gridx = 0; gbc.gridy = row;
        gbc.fill = GridBagConstraints.NONE;
        parent.add(label, gbc);
        
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        parent.add(field, gbc);
    }
    
    private void setupEventListeners() {
        registerButton.addActionListener(new RegisterActionListener());
        cancelButton.addActionListener(e -> dispose());
        
        // Hover effects
        registerButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                registerButton.setBackground(new Color(52, 231, 128));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                registerButton.setBackground(new Color(46, 204, 113));
            }
        });
    }
    
    private class RegisterActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (!validateInput()) {
                return;
            }
            
            setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            registerButton.setEnabled(false);
            
            SwingWorker<Boolean, Void> worker = new SwingWorker<Boolean, Void>() {
                @Override
                protected Boolean doInBackground() throws Exception {
                    Vehicle vehicle = createVehicleFromInput();
                    return vehicleDAO.createVehicle(vehicle);
                }
                
                @Override
                protected void done() {
                    setCursor(Cursor.getDefaultCursor());
                    registerButton.setEnabled(true);
                    
                    try {
                        Boolean success = get();
                        if (success) {
                            JOptionPane.showMessageDialog(VehicleRegistrationFrame.this,
                                "Vehicle registered successfully!",
                                "Success",
                                JOptionPane.INFORMATION_MESSAGE);
                            parentDashboard.refreshVehicleData();
                            dispose();
                        } else {
                            JOptionPane.showMessageDialog(VehicleRegistrationFrame.this,
                                "Registration failed! Vehicle number, engine number, or chassis number might already exist.",
                                "Registration Error",
                                JOptionPane.ERROR_MESSAGE);
                        }
                    } catch (Exception ex) {
                        ex.printStackTrace();
                        JOptionPane.showMessageDialog(VehicleRegistrationFrame.this,
                            "Registration failed due to system error!",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                    }
                }
            };
            
            worker.execute();
        }
    }
    
    private boolean validateInput() {
        String vehicleNumber = vehicleNumberField.getText().trim();
        String make = makeField.getText().trim();
        String model = modelField.getText().trim();
        String engineNumber = engineNumberField.getText().trim();
        String chassisNumber = chassisNumberField.getText().trim();
        String color = colorField.getText().trim();
        
        if (vehicleNumber.isEmpty() || make.isEmpty() || model.isEmpty() || 
            engineNumber.isEmpty() || chassisNumber.isEmpty() || color.isEmpty()) {
            showError("Please fill in all required fields!");
            return false;
        }
        
        // Validate vehicle number format (basic validation)
        if (!vehicleNumber.matches("^[A-Z]{2}-\\d{2}-[A-Z]{1,2}-\\d{1,4}$")) {
            showError("Please enter vehicle number in correct format (e.g., KL-01-AB-1234)!");
            return false;
        }
        
        return true;
    }
    
    private Vehicle createVehicleFromInput() {
        Vehicle vehicle = new Vehicle();
        vehicle.setOwnerId(currentUser.getUserId());
        vehicle.setVehicleNumber(vehicleNumberField.getText().trim().toUpperCase());
        vehicle.setVehicleType(Vehicle.VehicleType.fromString(
            ((String) vehicleTypeCombo.getSelectedItem()).toLowerCase()));
        vehicle.setMake(makeField.getText().trim());
        vehicle.setModel(modelField.getText().trim());
        vehicle.setYearOfManufacture((Integer) yearSpinner.getValue());
        vehicle.setEngineNumber(engineNumberField.getText().trim().toUpperCase());
        vehicle.setChassisNumber(chassisNumberField.getText().trim().toUpperCase());
        vehicle.setFuelType(Vehicle.FuelType.fromString(
            ((String) fuelTypeCombo.getSelectedItem()).toLowerCase()));
        vehicle.setColor(colorField.getText().trim());
        vehicle.setInsuranceNumber(insuranceNumberField.getText().trim());
        vehicle.setPollutionCertificateNumber(pollutionCertField.getText().trim());
        
        // Set registration dates
        LocalDate today = LocalDate.now();
        vehicle.setRegistrationDate(today);
        vehicle.setRegistrationValidity(today.plusYears(15)); // 15 years validity
        
        if (!insuranceNumberField.getText().trim().isEmpty()) {
            vehicle.setInsuranceValidity(today.plusYears(1)); // 1 year insurance validity
        }
        
        if (!pollutionCertField.getText().trim().isEmpty()) {
            vehicle.setPollutionValidity(today.plusMonths(6)); // 6 months pollution validity
        }
        
        vehicle.setStatus(Vehicle.VehicleStatus.ACTIVE);
        
        return vehicle;
    }
    
    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Input Error", JOptionPane.WARNING_MESSAGE);
    }
}