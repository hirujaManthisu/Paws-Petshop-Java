package com.mycompany.pawsshop;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class CashierAccountPage extends JFrame {

    private JTextField usernameField;
    private JTextField emailField;
    private JTextField addressField;
    private JPasswordField passwordField;
    private static final String USER_TYPE = "cashier";

    public CashierAccountPage() {
        // Set frame properties
        setTitle("Create Cashier Account");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // Gradient background panel
        JPanel gradientPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;

                // Gradient paint: Blue to white
                GradientPaint gradientPaint = new GradientPaint(0, 0, new Color(135, 206, 235), 0, getHeight(), Color.WHITE);
                g2d.setPaint(gradientPaint);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        gradientPanel.setLayout(new BorderLayout());

        // Title label
        JLabel titleLabel = new JLabel("Create Cashier Account", JLabel.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 24));
        titleLabel.setForeground(new Color(60, 60, 60));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        gradientPanel.add(titleLabel, BorderLayout.NORTH);

        // Input panel
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        inputPanel.setOpaque(false);

        // Labels and fields
        JLabel usernameLabel = createStyledLabel("Username:");
        usernameField = createStyledTextField();

        JLabel emailLabel = createStyledLabel("Email:");
        emailField = createStyledTextField();

        JLabel addressLabel = createStyledLabel("Address:");
        addressField = createStyledTextField();

        JLabel passwordLabel = createStyledLabel("Password:");
        passwordField = new JPasswordField(20);
        passwordField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        passwordField.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));

        // Add components to the input panel
        inputPanel.add(usernameLabel);
        inputPanel.add(usernameField);
        inputPanel.add(emailLabel);
        inputPanel.add(emailField);
        inputPanel.add(addressLabel);
        inputPanel.add(addressField);
        inputPanel.add(passwordLabel);
        inputPanel.add(passwordField);

        // Button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER));

        JButton createButton = new JButton("Create Account");
        createButton.setFont(new Font("SansSerif", Font.BOLD, 16));
        createButton.setBackground(new Color(72, 201, 176));
        createButton.setForeground(Color.BLUE);
        createButton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        createButton.setFocusPainted(false);

        // Hover effect for the button
        createButton.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                createButton.setBackground(new Color(26, 188, 156));
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                createButton.setBackground(new Color(72, 201, 176));
            }
        });

        // Add action listener for the button
        createButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                createCashierAccount();
            }
        });

        buttonPanel.add(createButton);

        // Add panels to gradient panel
        gradientPanel.add(inputPanel, BorderLayout.CENTER);
        gradientPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Set content pane and make the frame visible
        setContentPane(gradientPanel);
        setVisible(true);
    }

    private JLabel createStyledLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("SansSerif", Font.BOLD, 14));
        label.setForeground(new Color(60, 60, 60));
        return label;
    }

    private JTextField createStyledTextField() {
        JTextField textField = new JTextField(20);
        textField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        textField.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));
        return textField;
    }

    private void createCashierAccount() {
        String username = usernameField.getText().trim();
        String email = emailField.getText().trim();
        String address = addressField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();

        if (username.isEmpty() || password.isEmpty() || email.isEmpty() || address.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields must be filled!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("users.txt", true))) {
            writer.write(username + "," + password + "," + email + "," + address + "," + USER_TYPE);
            writer.newLine();
            JOptionPane.showMessageDialog(this, "Cashier account created successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            clearFields();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error saving user data!", "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    private void clearFields() {
        usernameField.setText("");
        emailField.setText("");
        addressField.setText("");
        passwordField.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(CashierAccountPage::new);
    }
}
