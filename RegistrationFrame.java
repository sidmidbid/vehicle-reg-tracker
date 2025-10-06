package com.vehicletracker.gui;

import com.vehicletracker.dao.UserDAO;
import com.vehicletracker.model.User;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Registration frame for new user registration
 */
public class RegistrationFrame extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JPasswordField confirmPasswordField;
    private JTextField emailField;
    private JTextField fullNameField;
    private JTextField phoneField;
    private JTextArea addressArea;
    private JComboBox<String> userTypeCombo;
    private JButton registerButton;
    private JButton cancelButton;
    
    private UserDAO userDAO;
    private LoginFrame parentFrame;
    
    public RegistrationFrame(LoginFrame parent) {
        this.parentFrame = parent;
        this.userDAO = new UserDAO();
        
        initializeComponents();
        setupLayout();
        setupEventListeners();
    }
    
    private void initializeComponents() {
        setTitle("New User Registration");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
        
        // Create components
        usernameField = new JTextField(20);
        passwordField = new JPasswordField(20);
        confirmPasswordField = new JPasswordField(20);
        emailField = new JTextField(20);
        fullNameField = new JTextField(20);
        phoneField = new JTextField(20);
        addressArea = new JTextArea(3, 20);
        
        String[] userTypes = {"Public User", "RTO Officer"};
        userTypeCombo = new JComboBox<>(userTypes);
        
        registerButton = new JButton("Register");
        cancelButton = new JButton("Cancel");
        
        // Style components
        Color primaryColor = new Color(46, 204, 113);
        Color secondaryColor = new Color(149, 165, 166);
        
        registerButton.setBackground(primaryColor);
        registerButton.setForeground(Color.WHITE);
        registerButton.setFocusPainted(false);
        registerButton.setBorderPainted(false);
        registerButton.setPreferredSize(new Dimension(100, 35));
        
        cancelButton.setBackground(secondaryColor);
        cancelButton.setForeground(Color.WHITE);
        cancelButton.setFocusPainted(false);
        cancelButton.setBorderPainted(false);
        cancelButton.setPreferredSize(new Dimension(100, 35));
        
        // Setup address area
        addressArea.setWrapStyleWord(true);
        addressArea.setLineWrap(true);
        addressArea.setBorder(BorderFactory.createLoweredBevelBorder());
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
        
        // Registration panel
        JPanel regPanel = new JPanel();
        regPanel.setBackground(Color.WHITE);
        regPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createRaisedBevelBorder(),
            BorderFactory.createEmptyBorder(20, 30, 20, 30)
        ));
        regPanel.setLayout(new GridBagLayout());
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;
        
        // Title
        JLabel titleLabel = new JLabel("Create New Account");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLabel.setForeground(new Color(46, 204, 113));
        gbc.gridx = 0; gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        regPanel.add(titleLabel, gbc);
        
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;
        
        // Form fields
        addFormField(regPanel, gbc, "Username:", usernameField, 1);
        addFormField(regPanel, gbc, "Password:", passwordField, 2);
        addFormField(regPanel, gbc, "Confirm Password:", confirmPasswordField, 3);
        addFormField(regPanel, gbc, "Email:", emailField, 4);
        addFormField(regPanel, gbc, "Full Name:", fullNameField, 5);
        addFormField(regPanel, gbc, "Phone:", phoneField, 6);
        addFormField(regPanel, gbc, "User Type:", userTypeCombo, 7);
        
        // Address field (special handling)
        JLabel addressLabel = new JLabel("Address:");
        addressLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        gbc.gridx = 0; gbc.gridy = 8;
        regPanel.add(addressLabel, gbc);
        
        JScrollPane addressScroll = new JScrollPane(addressArea);
        addressScroll.setPreferredSize(new Dimension(250, 60));
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        regPanel.add(addressScroll, gbc);
        
        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.add(registerButton);
        buttonPanel.add(cancelButton);
        
        gbc.gridx = 0; gbc.gridy = 9;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(15, 8, 8, 8);
        regPanel.add(buttonPanel, gbc);
        
        mainPanel.add(regPanel);
        add(mainPanel, BorderLayout.CENTER);
        
        setSize(450, 550);
        setLocationRelativeTo(parentFrame);
    }
    
    private void addFormField(JPanel parent, GridBagConstraints gbc, String labelText, JComponent field, int row) {
        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Segoe UI", Font.BOLD, 12));
        
        gbc.gridx = 0; gbc.gridy = row;
        gbc.fill = GridBagConstraints.NONE;
        parent.add(label, gbc);
        
        if (field instanceof JTextField || field instanceof JPasswordField) {
            field.setPreferredSize(new Dimension(250, 30));
        } else if (field instanceof JComboBox) {
            field.setPreferredSize(new Dimension(250, 30));
        }
        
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
                    User user = createUserFromInput();
                    return userDAO.createUser(user);
                }
                
                @Override
                protected void done() {
                    setCursor(Cursor.getDefaultCursor());
                    registerButton.setEnabled(true);
                    
                    try {
                        Boolean success = get();
                        if (success) {
                            JOptionPane.showMessageDialog(RegistrationFrame.this,
                                "Registration successful! You can now login.",
                                "Success",
                                JOptionPane.INFORMATION_MESSAGE);
                            dispose();
                        } else {
                            JOptionPane.showMessageDialog(RegistrationFrame.this,
                                "Registration failed! Username or email might already exist.",
                                "Registration Error",
                                JOptionPane.ERROR_MESSAGE);
                        }
                    } catch (Exception ex) {
                        ex.printStackTrace();
                        JOptionPane.showMessageDialog(RegistrationFrame.this,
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
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        String confirmPassword = new String(confirmPasswordField.getPassword());
        String email = emailField.getText().trim();
        String fullName = fullNameField.getText().trim();
        
        if (username.isEmpty() || password.isEmpty() || email.isEmpty() || fullName.isEmpty()) {
            showError("Please fill in all required fields!");
            return false;
        }
        
        if (username.length() < 3) {
            showError("Username must be at least 3 characters long!");
            return false;
        }
        
        if (password.length() < 6) {
            showError("Password must be at least 6 characters long!");
            return false;
        }
        
        if (!password.equals(confirmPassword)) {
            showError("Passwords do not match!");
            return false;
        }
        
        if (!email.contains("@") || !email.contains(".")) {
            showError("Please enter a valid email address!");
            return false;
        }
        
        return true;
    }
    
    private User createUserFromInput() {
        User user = new User();
        user.setUsername(usernameField.getText().trim());
        user.setPassword(new String(passwordField.getPassword()));
        user.setEmail(emailField.getText().trim());
        user.setFullName(fullNameField.getText().trim());
        user.setPhone(phoneField.getText().trim());
        user.setAddress(addressArea.getText().trim());
        
        // Set user type
        String selectedType = (String) userTypeCombo.getSelectedItem();
        if ("RTO Officer".equals(selectedType)) {
            user.setUserType(User.UserType.RTO_OFFICER);
        } else {
            user.setUserType(User.UserType.PUBLIC);
        }
        
        return user;
    }
    
    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Input Error", JOptionPane.WARNING_MESSAGE);
    }
}