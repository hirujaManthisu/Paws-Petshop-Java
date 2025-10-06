package com.mycompany.pawsshop;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class MainPage extends JFrame {

    public MainPage() {
        // Set up the frame
        setTitle("Main Page");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Gradient background panel
        JPanel gradientPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;

                // Create a gradient from top to bottom
                GradientPaint gradient = new GradientPaint(
                        0, 0, new Color(59, 126, 186), // Light Blue
                        0, getHeight(), new Color(44, 62, 80) // Dark Gray-Blue
                );
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        setContentPane(gradientPanel);
        gradientPanel.setLayout(new BorderLayout());

        // Title label
        JLabel titleLabel = new JLabel("Welcome to The Paws Shop", JLabel.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 32));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0)); // Add padding
        gradientPanel.add(titleLabel, BorderLayout.NORTH);

        // Panel for buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(2, 2, 30, 30)); // Grid layout for uniform spacing
        buttonPanel.setOpaque(false); // Transparent panel

        // Create buttons
        JButton viewSuppliersButton = createModernButton("View Suppliers");
        viewSuppliersButton.addActionListener(e -> new SupplierManagementPage());

        JButton addSupplierButton = createModernButton("Add Supplies");
        addSupplierButton.addActionListener(e -> new AddSupplier());

        if ("manager".equalsIgnoreCase(DataManager.usertype)) {
            JButton createCashierButton = createModernButton("Create Cashier");
            createCashierButton.addActionListener(e -> new CashierAccountPage());
            buttonPanel.add(createCashierButton);
        }

        JButton logoutButton = createModernButton("Logout");
        logoutButton.addActionListener(e -> {
            dispose();
            new LoginPage();
        });

        // Add buttons to the panel
        buttonPanel.add(viewSuppliersButton);
        buttonPanel.add(addSupplierButton);
        buttonPanel.add(logoutButton);

        // Center the button panel
        JPanel centerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        centerPanel.setOpaque(false);
        centerPanel.add(buttonPanel);

        gradientPanel.add(centerPanel, BorderLayout.CENTER);

        // Make the frame visible
        setVisible(true);
    }

    private JButton createModernButton(String text) {
        JButton button = new JButton(text);
        button.setPreferredSize(new Dimension(150, 50));
        button.setFont(new Font("SansSerif", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(new Color(72, 201, 176)); // Light Green
        button.setOpaque(true);
        button.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        button.setFocusPainted(false);

        // Add hover effect
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(new Color(26, 188, 156)); // Darker Green on hover
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(new Color(72, 201, 176)); // Original Green
            }
        });

        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)); // Hand cursor on hover
        return button;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainPage::new);
    }
}
