package com.mycompany.vmm_landingpage.gui.panels;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import com.mycompany.vmm_landingpage.gui.utils.ThemeManager;

/**
 * Landing panel that displays the main welcome screen
 */
public class Landing extends JPanel {
    private ThemeManager themeManager;
    private JButton getStartedButton;
    private JPanel mainPanel;
    private JLabel titleLabel;
    private JLabel subtitleLabel;
    private JLabel descriptionLabel;
    
    public Landing() {
        this.themeManager = ThemeManager.getInstance();
        initializeUI();
    }
    
    private void initializeUI() {
        setLayout(new BorderLayout());
        
        // Create main content panel with padding
        mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(new EmptyBorder(50, 100, 100, 100));
        mainPanel.setOpaque(false);
        
        // Title with VMM_Green color
        titleLabel = new JLabel("<html>Welcome to <span style='color:#" + 
            String.format("%06X", themeManager.getVmmGreen().getRGB() & 0x00FFFFFF) + 
            "'>Mission Possible</span></html>");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 45));
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        titleLabel.setForeground(themeManager.getForegroundColor());
        
        // Subtitle
        subtitleLabel = new JLabel("<html>Your time.<br>Your goals.<br>You're the boss.</html>");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        subtitleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        subtitleLabel.setForeground(themeManager.getTextSecondary());
        subtitleLabel.setBorder(new EmptyBorder(10, 0, 30, 0));
        
        // Description
        descriptionLabel = new JLabel("Start and stop whenever you want.");
        descriptionLabel.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        descriptionLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        descriptionLabel.setForeground(themeManager.getTextSecondary());
        descriptionLabel.setBorder(new EmptyBorder(10, 0, 30, 0));
        
        // Button
        getStartedButton = new JButton("Get Started");
        getStartedButton.setFont(new Font("Segoe UI", Font.BOLD, 16));
        getStartedButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        getStartedButton.setBackground(themeManager.getButtonBackground());
        getStartedButton.setForeground(themeManager.getButtonForeground());
        getStartedButton.setBorderPainted(false);
        getStartedButton.setFocusPainted(false);
        getStartedButton.setPreferredSize(new Dimension(150, 45));
        getStartedButton.setMaximumSize(new Dimension(150, 45));
        
        getStartedButton.addActionListener(e -> {
            System.out.println("Get Started button clicked!");
        });
        
        mainPanel.add(titleLabel);
        mainPanel.add(subtitleLabel);
        mainPanel.add(descriptionLabel);
        mainPanel.add(getStartedButton);
        
        add(mainPanel, BorderLayout.CENTER);
        
        updateTheme();
    }
    
    /**
     * Updates the UI components to match the current theme
     */
    public void updateTheme() {
        if (mainPanel != null) {
            mainPanel.setBackground(themeManager.getBackgroundColor());
            
            // Update button colors
            if (getStartedButton != null) {
                getStartedButton.setBackground(themeManager.getButtonBackground());
                getStartedButton.setForeground(themeManager.getButtonForeground());
            }
            
            // Update text colors
            titleLabel.setForeground(themeManager.getForegroundColor());
            subtitleLabel.setForeground(themeManager.getTextSecondary());
            descriptionLabel.setForeground(themeManager.getTextSecondary());
        }
    }
}
