/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.vmm_landingpage.gui.panels;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

/**
 *
 * @author lenovo
 */
public class Menu extends JFrame{
    // Singleton instance
    private static Menu instance;
    
    // UI Constants
    private static final Color VMM_GREEN = new Color(0x2E8B57);
    private static final Color VMM_BEIGE = new Color(0xF5DEB3);
    private static final Color VMM_RED = new Color(0xFF4500);
    private static final Color VMM_GREY = new Color(0xD3D3D3);
    
    // UI Components
    private JPanel centerPanel;
    private JPanel leftPanel;
    private JPanel rightPanel;
    
    /**
     * Private constructor for singleton pattern
     */
    private Menu() {
        initializeFrame();
        initializeComponents();
        setupUI();
    }
    
    /**
     * Gets the singleton instance of Menu
     * @return Menu instance
     */
    public static synchronized Menu getInstance() {
        if (instance == null) {
            instance = new Menu();
        }
        return instance;
    }
    
    /**
     * Initializes the frame properties
     */
    private void initializeFrame() {
        setTitle("VMM_LandingPage");
        setSize(1280, 720);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        getContentPane().setBackground(VMM_GREY);
        setLayout(new BorderLayout(0, 0));
        setLocationRelativeTo(null);
    }
    
    /**
     * Initializes all UI components
     */
    private void initializeComponents() {
        centerPanel = new JPanel(new GridLayout(1, 2));
        leftPanel = createLeftPanel();
        rightPanel = createRightPanel();
    }
    
    /**
     * Sets up the main UI layout
     */
    private void setupUI() {
        // Add panels to center
        centerPanel.add(leftPanel);
        centerPanel.add(rightPanel);
        
        // Add main panels to frame
        add(centerPanel, BorderLayout.CENTER);
        add(createHeaderPanel(), BorderLayout.NORTH);
        add(createFooterPanel(), BorderLayout.SOUTH);
    }
    
    /**
     * Creates the left panel with the main message
     */
    private JPanel createLeftPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(VMM_BEIGE);
        
        JLabel label = new JLabel("Note taking beyond knowledge.");
        label.setForeground(Color.BLACK);
        label.setOpaque(false);
        label.setFont(new Font("Helvetica Bold", Font.BOLD, 30));
        label.setVerticalAlignment(JLabel.CENTER);
        label.setHorizontalAlignment(JLabel.CENTER);
        panel.add(label, BorderLayout.CENTER);
        
        return panel;
    }
    
    /**
     * Creates the right panel with the signup form
     */
    private JPanel createRightPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        panel.setBorder(new EmptyBorder(60, 40, 60, 40));
        
        JLabel titleLabel = createStyledLabel("Your time. \nYour goals. \nYou're the boss.", 36, Font.BOLD);
        JLabel subtitleLabel = createSubtitleLabel("Start and stop when you want");
        JButton getStartedButton = createGetStartedButton();
        JLabel agreementLabel = createAgreementLabel();
        JButton signedUpButton = createSignedUpButton();
        
        // Add components with proper spacing
        panel.add(titleLabel);
        panel.add(Box.createVerticalStrut(20));
        panel.add(subtitleLabel);
        panel.add(Box.createVerticalStrut(30));
        panel.add(getStartedButton);
        panel.add(Box.createVerticalStrut(30));
        panel.add(agreementLabel);
        panel.add(Box.createVerticalStrut(25));
        panel.add(signedUpButton);
        
        return panel;
    }
    
    /**
     * Creates a styled subtitle label
     */
    private JLabel createSubtitleLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.PLAIN, 16));
        label.setForeground(VMM_GREEN);
        label.setAlignmentX(JLabel.LEFT_ALIGNMENT);
        return label;
    }
    
    /**
     * Creates the Get Started button
     */
    private JButton createGetStartedButton() {
        JButton button = new JButton("Get Started");
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setForeground(Color.WHITE);
        button.setBackground(VMM_RED);
        button.setPreferredSize(new Dimension(150, 75));
        button.setMaximumSize(new Dimension(150, 75));
        button.setMinimumSize(new Dimension(150, 75));
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.addActionListener(e -> {
            System.out.println("Get Started button clicked!");
            // TODO: Add navigation logic here
        });
        return button;
    }
    
    /**
     * Creates the agreement label with HTML formatting
     */
    private JLabel createAgreementLabel() {
        JLabel label = new JLabel("<html>By clicking \"Get Started,\" I agree to the <u>License Agreement</u> and have<br>read the <u>VMM Privacy Policy</u></html>");
        label.setFont(new Font("Arial", Font.PLAIN, 12));
        label.setForeground(VMM_GREY);
        label.setAlignmentX(JLabel.LEFT_ALIGNMENT);
        return label;
    }
    
    /**
     * Creates the "Already signed up?" button with hover effects
     */
    private JButton createSignedUpButton() {
        JButton button = new JButton("<html><span style='text-decoration:none;'>Already signed up?</span></html>");
        button.setFont(new Font("Arial", Font.PLAIN, 14));
        button.setForeground(new Color(0xBB0000));
        button.setAlignmentX(JButton.LEFT_ALIGNMENT);
        button.setBackground(Color.WHITE);
        button.setPreferredSize(new Dimension(200, 25));
        button.setMaximumSize(new Dimension(200, 25));
        button.setMinimumSize(new Dimension(200, 25));
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setContentAreaFilled(false);
        button.setHorizontalAlignment(JButton.LEFT);
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setText("<html><span style='text-decoration:underline;'>Already signed up?</span></html>");
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setText("<html><span style='text-decoration:none;'>Already signed up?</span></html>");
            }
        });
        return button;
    }
    
    /**
     * Creates the header panel
     */
    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel();
        panel.setPreferredSize(new Dimension(100, 100));
        panel.setBackground(Color.WHITE);
        return panel;
    }
    
    /**
     * Creates the footer panel
     */
    private JPanel createFooterPanel() {
        JPanel panel = new JPanel();
        panel.setPreferredSize(new Dimension(100, 100));
        panel.setBackground(Color.WHITE);
        return panel;
    }
    
    private JLabel createStyledLabel(String text, int size, int style) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", style, size));
        label.setForeground(Color.BLACK);
        label.setAlignmentX(JLabel.LEFT_ALIGNMENT);
        return label;
    }
}
