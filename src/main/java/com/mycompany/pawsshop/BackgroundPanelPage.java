package com.mycompany.pawsshop;
import javax.swing.*;
import java.awt.*;

class BackgroundPanelPage extends JPanel {
    private Image backgroundImage;

    public BackgroundPanelPage(String imagePath) {
        // Load the image
        backgroundImage = new ImageIcon(imagePath).getImage();
        setLayout(new BorderLayout()); // Use BorderLayout to place components easily
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        // Draw the background image
        g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
    }
}
