package com.mycompany.pawsshop;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

public class SupplierManagementPage extends JFrame {
    private JTable suppliersTable;
    private DefaultTableModel tableModel;
    private JComboBox<String> categoryComboBox;

    public SupplierManagementPage() {
        setTitle("Supplier Management");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Only dispose this frame, don't exit the application
        setLocationRelativeTo(null);

        // Gradient background panel
        JPanel gradientPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gradientPaint = new GradientPaint(0, 0, new Color(148, 187, 233), 0, getHeight(), Color.WHITE);
                g2d.setPaint(gradientPaint);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        gradientPanel.setLayout(new BorderLayout());

        // Title Label
        JLabel titleLabel = new JLabel("Supplier Management", JLabel.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 28));
        titleLabel.setForeground(new Color(60, 60, 60));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0)); // Padding
        gradientPanel.add(titleLabel, BorderLayout.NORTH);

        // Search Panel
        JPanel searchPanel = new JPanel();
        searchPanel.setOpaque(false); // Transparent background
        searchPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));
        
        JLabel categoryLabel = new JLabel("Select Category:");
        categoryLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        categoryComboBox = new JComboBox<>(loadCategoriesFromSuppliersList());
        categoryComboBox.setFont(new Font("SansSerif", Font.PLAIN, 14));
        
        JButton searchButton = new JButton("Search");
        styleButton(searchButton);

        searchPanel.add(categoryLabel);
        searchPanel.add(categoryComboBox);
        searchPanel.add(searchButton);

        // Table to display suppliers
        String[] columnNames = {"Name", "Category", "Price"};
        tableModel = new DefaultTableModel(columnNames, 0);
        suppliersTable = new JTable(tableModel);

        // Style the table
        suppliersTable.setFont(new Font("SansSerif", Font.PLAIN, 14));
        suppliersTable.setRowHeight(30);
        suppliersTable.setSelectionBackground(new Color(148, 187, 233));
        suppliersTable.setSelectionForeground(Color.WHITE);

        JTableHeader tableHeader = suppliersTable.getTableHeader();
        tableHeader.setFont(new Font("SansSerif", Font.BOLD, 16));
        tableHeader.setBackground(new Color(72, 201, 176));
        tableHeader.setForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(suppliersTable);

        // Add components to the main panel
        gradientPanel.add(searchPanel, BorderLayout.NORTH);
        gradientPanel.add(scrollPane, BorderLayout.CENTER);

        // Load all suppliers initially
        loadSuppliers("suppliersList.txt", null);

        // Search button action
        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String selectedCategory = (String) categoryComboBox.getSelectedItem();
                if (selectedCategory != null) {
                    loadSuppliers("suppliersList.txt", selectedCategory.equals("All") ? null : selectedCategory);
                }
            }
        });

        // Set content pane and make the frame visible
        setContentPane(gradientPanel);
        setVisible(true);
    }

    private void styleButton(JButton button) {
        button.setFont(new Font("SansSerif", Font.BOLD, 14));
        button.setBackground(new Color(72, 201, 176)); // Light green
        button.setForeground(Color.WHITE);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        button.setFocusPainted(false);

        // Hover effect
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(26, 188, 156)); // Darker green
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(72, 201, 176)); // Original green
            }
        });
    }

    private String[] loadCategoriesFromSuppliersList() {
        Set<String> categoriesSet = new HashSet<>(); // Use a Set to avoid duplicates
        categoriesSet.add("All"); // Add "All" as the first option

        try (BufferedReader br = new BufferedReader(new FileReader("suppliersList.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 3) { // Ensure the line has at least name, category, and price
                    String category = parts[1].trim();
                    categoriesSet.add(category); // Add the category to the set
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading categories: " + e.getMessage());
        }

        return categoriesSet.toArray(new String[0]);
    }

    private void loadSuppliers(String filePath, String category) {
        tableModel.setRowCount(0); // Clear existing data
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                String name = parts[0];
                String cat = parts[1];
                double price = Double.parseDouble(parts[2]);

                // Check if the category matches or show all
                if (category == null || category.equals(cat)) {
                    tableModel.addRow(new Object[]{name, cat, price});
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading suppliers: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SupplierManagementPage());
    }
}
