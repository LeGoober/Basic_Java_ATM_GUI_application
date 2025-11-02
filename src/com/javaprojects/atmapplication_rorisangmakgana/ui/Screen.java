package com.javaprojects.atmapplication_rorisangmakgana.ui;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;

public class Screen extends JFrame{
    public JFrame Mainframe;
    public static JTextField inputField1, inputField2, inputField3, inputField4;
    public JLabel messageJLabel, messageJLabel2, messageJLabel3, messageJLabel4, messageJLabel5, messageJLabel6, messageJLabel7, messageJLabel8, messageJLabel9, messageJLabel10;
    public JButton button1, button2, button3, button4, button5, Exit, loginButton;
    public int accNum = 0;
    public int Pin = 0;
    
    // Color scheme
    private final Color PRIMARY_COLOR = new Color(25, 118, 210);
    private final Color SECONDARY_COLOR = new Color(30, 136, 229);
    private final Color BACKGROUND_COLOR = new Color(245, 245, 245);
    private final Color CARD_COLOR = Color.WHITE;
    private final Color TEXT_COLOR = new Color(33, 33, 33);
    private final Color SUCCESS_COLOR = new Color(46, 125, 50);
    private final Color ERROR_COLOR = new Color(211, 47, 47);
    
    // Fonts
    private final Font TITLE_FONT = new Font("Segoe UI", Font.BOLD, 24);
    private final Font HEADER_FONT = new Font("Segoe UI", Font.BOLD, 18);
    private final Font NORMAL_FONT = new Font("Segoe UI", Font.PLAIN, 14);
    private final Font BUTTON_FONT = new Font("Segoe UI", Font.BOLD, 14);
    
    public void displayMessage(String message){
        System.out.println(message);
    }
    
    public void displayRandAmount(double amount){
        System.out.printf("R%,.2f", amount);
    }
    
    public void createLogin(){
        Mainframe = new JFrame("ATM - Login");
        Mainframe.setLayout(new BorderLayout(10, 10));
        Mainframe.getContentPane().setBackground(BACKGROUND_COLOR);
        
        // Header Panel
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(PRIMARY_COLOR);
        headerPanel.setPreferredSize(new Dimension(500, 80));
        headerPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 20));
        
        JLabel titleLabel = new JLabel("ATM System");
        titleLabel.setFont(TITLE_FONT);
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel);
        
        // Main Content Panel
        JPanel contentPanel = new JPanel();
        contentPanel.setBackground(BACKGROUND_COLOR);
        contentPanel.setLayout(new GridBagLayout());
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Card Panel
        JPanel cardPanel = new JPanel();
        cardPanel.setBackground(CARD_COLOR);
        cardPanel.setLayout(new GridBagLayout());
        cardPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(30, 40, 30, 40)
        ));
        
        GridBagConstraints cardGbc = new GridBagConstraints();
        cardGbc.insets = new Insets(8, 5, 8, 5);
        cardGbc.fill = GridBagConstraints.HORIZONTAL;
        cardGbc.gridx = 0;
        
        messageJLabel4 = new JLabel("Please insert your card and enter PIN");
        messageJLabel4.setFont(NORMAL_FONT);
        messageJLabel4.setForeground(TEXT_COLOR);
        cardGbc.gridy = 0;
        cardGbc.gridwidth = 2;
        cardPanel.add(messageJLabel4, cardGbc);
        
        messageJLabel = new JLabel("PIN Number:");
        messageJLabel.setFont(HEADER_FONT);
        messageJLabel.setForeground(TEXT_COLOR);
        cardGbc.gridy = 1;
        cardGbc.gridwidth = 2;
        cardPanel.add(messageJLabel, cardGbc);
        
        inputField2 = new JTextField(15);
        inputField2.setEditable(false);
        inputField2.setFont(new Font("Segoe UI", Font.BOLD, 20));
        inputField2.setPreferredSize(new Dimension(250, 40));
        inputField2.setHorizontalAlignment(JTextField.CENTER);
        inputField2.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 2),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        cardGbc.gridy = 2;
        cardPanel.add(inputField2, cardGbc);
        
        messageJLabel3 = new JLabel("");
        messageJLabel3.setFont(NORMAL_FONT);
        messageJLabel3.setForeground(ERROR_COLOR);
        cardGbc.gridy = 3;
        cardPanel.add(messageJLabel3, cardGbc);
        
        gbc.gridx = 0;
        gbc.gridy = 0;
        contentPanel.add(cardPanel, gbc);
        
        Mainframe.add(headerPanel, BorderLayout.NORTH);
        Mainframe.add(contentPanel, BorderLayout.CENTER);
        Mainframe.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Mainframe.setSize(500, 500);
        Mainframe.setLocationRelativeTo(null);
        Mainframe.setResizable(false);
    }
    
    public void createMenu(){
        Mainframe.getContentPane().removeAll();
        Mainframe.setLayout(new BorderLayout(10, 10));
        Mainframe.getContentPane().setBackground(BACKGROUND_COLOR);
        
        // Header Panel
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(PRIMARY_COLOR);
        headerPanel.setPreferredSize(new Dimension(500, 80));
        headerPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 20));
        
        messageJLabel = new JLabel("Welcome");
        messageJLabel.setFont(TITLE_FONT);
        messageJLabel.setForeground(Color.WHITE);
        headerPanel.add(messageJLabel);
        
        // Menu Panel
        JPanel menuPanel = new JPanel();
        menuPanel.setBackground(BACKGROUND_COLOR);
        menuPanel.setLayout(new GridBagLayout());
        menuPanel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        
        JLabel instructionLabel = new JLabel("Please select a transaction:");
        instructionLabel.setFont(HEADER_FONT);
        instructionLabel.setForeground(TEXT_COLOR);
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        menuPanel.add(instructionLabel, gbc);
        
        // Transaction options
        String[] options = {"1 - Balance Inquiry", "2 - Withdrawal", "3 - Deposit", "4 - Exit"};
        messageJLabel2 = new JLabel(options[0]);
        messageJLabel3 = new JLabel(options[1]);
        messageJLabel4 = new JLabel(options[2]);
        messageJLabel5 = new JLabel(options[3]);
        
        JLabel[] labels = {messageJLabel2, messageJLabel3, messageJLabel4, messageJLabel5};
        
        for (int i = 0; i < labels.length; i++) {
            JPanel optionPanel = new JPanel();
            optionPanel.setBackground(CARD_COLOR);
            optionPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 15));
            optionPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
            ));
            optionPanel.setPreferredSize(new Dimension(350, 50));
            
            labels[i].setFont(NORMAL_FONT);
            labels[i].setForeground(TEXT_COLOR);
            optionPanel.add(labels[i]);
            
            gbc.gridy = i + 1;
            gbc.gridwidth = 2;
            menuPanel.add(optionPanel, gbc);
        }
        
        Mainframe.add(headerPanel, BorderLayout.NORTH);
        Mainframe.add(menuPanel, BorderLayout.CENTER);
        Mainframe.repaint();
    }
    
    public void createBalanceLogin(){
        Mainframe.getContentPane().removeAll();
        Mainframe.setLayout(new BorderLayout(10, 10));
        Mainframe.getContentPane().setBackground(BACKGROUND_COLOR);
        
        // Header Panel
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(PRIMARY_COLOR);
        headerPanel.setPreferredSize(new Dimension(500, 80));
        headerPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 20));
        
        messageJLabel = new JLabel("Balance Information");
        messageJLabel.setFont(TITLE_FONT);
        messageJLabel.setForeground(Color.WHITE);
        headerPanel.add(messageJLabel);
        
        // Content Panel
        JPanel contentPanel = new JPanel();
        contentPanel.setBackground(BACKGROUND_COLOR);
        contentPanel.setLayout(new GridBagLayout());
        contentPanel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 10, 15, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        
        // Balance Card
        JPanel balanceCard = new JPanel();
        balanceCard.setBackground(CARD_COLOR);
        balanceCard.setLayout(new GridBagLayout());
        balanceCard.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(30, 40, 30, 40)
        ));
        
        GridBagConstraints cardGbc = new GridBagConstraints();
        cardGbc.insets = new Insets(10, 5, 10, 5);
        cardGbc.fill = GridBagConstraints.HORIZONTAL;
        cardGbc.gridx = 0;
        
        messageJLabel2 = new JLabel("Available Balance: R");
        messageJLabel2.setFont(HEADER_FONT);
        messageJLabel2.setForeground(SUCCESS_COLOR);
        cardGbc.gridy = 0;
        balanceCard.add(messageJLabel2, cardGbc);
        
        messageJLabel3 = new JLabel("Total Balance: R");
        messageJLabel3.setFont(HEADER_FONT);
        messageJLabel3.setForeground(TEXT_COLOR);
        cardGbc.gridy = 1;
        balanceCard.add(messageJLabel3, cardGbc);
        
        gbc.gridy = 0;
        contentPanel.add(balanceCard, gbc);
        
        // Back Button
        Exit = createStyledButton("Back to Menu", SECONDARY_COLOR);
        gbc.gridy = 1;
        gbc.insets = new Insets(20, 10, 10, 10);
        contentPanel.add(Exit, gbc);
        
        Mainframe.add(headerPanel, BorderLayout.NORTH);
        Mainframe.add(contentPanel, BorderLayout.CENTER);
        Mainframe.repaint();
    }
    
    public void createWithdrawl(){
        Mainframe.getContentPane().removeAll();
        Mainframe.setLayout(new BorderLayout(10, 10));
        Mainframe.getContentPane().setBackground(BACKGROUND_COLOR);
        
        // Header Panel
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(PRIMARY_COLOR);
        headerPanel.setPreferredSize(new Dimension(500, 80));
        headerPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 20));
        
        JLabel titleLabel = new JLabel("Cash Withdrawal");
        titleLabel.setFont(TITLE_FONT);
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel);
        
        // Content Panel
        JPanel contentPanel = new JPanel();
        contentPanel.setBackground(BACKGROUND_COLOR);
        contentPanel.setLayout(new GridBagLayout());
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        messageJLabel5 = new JLabel("Choose an amount to withdraw:");
        messageJLabel5.setFont(HEADER_FONT);
        messageJLabel5.setForeground(TEXT_COLOR);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        contentPanel.add(messageJLabel5, gbc);
        
        // Amount options
        String[] amounts = {"1: R20", "2: R50", "3: R100", "4: R200"};
        messageJLabel = new JLabel(amounts[0]);
        messageJLabel2 = new JLabel(amounts[1]);
        messageJLabel3 = new JLabel(amounts[2]);
        messageJLabel4 = new JLabel(amounts[3]);
        
        JLabel[] labels = {messageJLabel, messageJLabel2, messageJLabel3, messageJLabel4};
        
        for (int i = 0; i < labels.length; i++) {
            JPanel optionPanel = new JPanel();
            optionPanel.setBackground(CARD_COLOR);
            optionPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 15));
            optionPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
            ));
            optionPanel.setPreferredSize(new Dimension(350, 50));
            
            labels[i].setFont(NORMAL_FONT);
            labels[i].setForeground(TEXT_COLOR);
            optionPanel.add(labels[i]);
            
            gbc.gridx = 0;
            gbc.gridy = i + 1;
            gbc.gridwidth = 2;
            contentPanel.add(optionPanel, gbc);
        }
        
        messageJLabel7 = new JLabel("");
        messageJLabel7.setFont(NORMAL_FONT);
        messageJLabel7.setForeground(SUCCESS_COLOR);
        gbc.gridy = 5;
        contentPanel.add(messageJLabel7, gbc);
        
        Exit = createStyledButton("Cancel", ERROR_COLOR);
        gbc.gridy = 6;
        gbc.insets = new Insets(20, 10, 10, 10);
        contentPanel.add(Exit, gbc);
        
        Mainframe.add(headerPanel, BorderLayout.NORTH);
        Mainframe.add(contentPanel, BorderLayout.CENTER);
        Mainframe.repaint();
    }
    
    public void depositGUI(){
        Mainframe.getContentPane().removeAll();
        Mainframe.setLayout(new BorderLayout(10, 10));
        Mainframe.getContentPane().setBackground(BACKGROUND_COLOR);
        
        // Header Panel
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(PRIMARY_COLOR);
        headerPanel.setPreferredSize(new Dimension(500, 80));
        headerPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 20));
        
        JLabel titleLabel = new JLabel("Deposit Funds");
        titleLabel.setFont(TITLE_FONT);
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel);
        
        // Content Panel
        JPanel contentPanel = new JPanel();
        contentPanel.setBackground(BACKGROUND_COLOR);
        contentPanel.setLayout(new GridBagLayout());
        contentPanel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 10, 15, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        
        JPanel depositCard = new JPanel();
        depositCard.setBackground(CARD_COLOR);
        depositCard.setLayout(new GridBagLayout());
        depositCard.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(30, 40, 30, 40)
        ));
        
        GridBagConstraints cardGbc = new GridBagConstraints();
        cardGbc.insets = new Insets(10, 5, 10, 5);
        cardGbc.fill = GridBagConstraints.HORIZONTAL;
        cardGbc.gridx = 0;
        
        messageJLabel2 = new JLabel("Enter deposit amount (in cents):");
        messageJLabel2.setFont(HEADER_FONT);
        messageJLabel2.setForeground(TEXT_COLOR);
        cardGbc.gridy = 0;
        depositCard.add(messageJLabel2, cardGbc);
        
        inputField2 = new JTextField(15);
        inputField2.setEditable(false);
        inputField2.setFont(new Font("Segoe UI", Font.BOLD, 20));
        inputField2.setPreferredSize(new Dimension(250, 40));
        inputField2.setHorizontalAlignment(JTextField.CENTER);
        inputField2.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 2),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        cardGbc.gridy = 1;
        depositCard.add(inputField2, cardGbc);
        
        messageJLabel3 = new JLabel("");
        messageJLabel3.setFont(NORMAL_FONT);
        messageJLabel3.setForeground(SUCCESS_COLOR);
        cardGbc.gridy = 2;
        depositCard.add(messageJLabel3, cardGbc);
        
        gbc.gridy = 0;
        contentPanel.add(depositCard, gbc);
        
        Exit = createStyledButton("Cancel", ERROR_COLOR);
        gbc.gridy = 1;
        gbc.insets = new Insets(20, 10, 10, 10);
        contentPanel.add(Exit, gbc);
        
        Mainframe.add(headerPanel, BorderLayout.NORTH);
        Mainframe.add(contentPanel, BorderLayout.CENTER);
        Mainframe.repaint();
    }
    
    public void setGUI(){
        repaint();
    }
    
    public void createAdminPage(){
        Mainframe.getContentPane().removeAll();
        Mainframe.setLayout(new BorderLayout(10, 10));
        Mainframe.getContentPane().setBackground(BACKGROUND_COLOR);
        
        // Header Panel
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(156, 39, 176));
        headerPanel.setPreferredSize(new Dimension(600, 80));
        headerPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 20));
        
        JLabel titleLabel = new JLabel("Admin Panel");
        titleLabel.setFont(TITLE_FONT);
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel);
        
        // Main Content
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(10, 10));
        mainPanel.setBackground(BACKGROUND_COLOR);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // View Users Panel
        JPanel viewPanel = new JPanel();
        viewPanel.setBackground(CARD_COLOR);
        viewPanel.setLayout(new GridBagLayout());
        viewPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                "View Users",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                HEADER_FONT,
                TEXT_COLOR
            ),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 5, 8, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        
        messageJLabel2 = new JLabel("Account Number: ");
        messageJLabel2.setFont(NORMAL_FONT);
        gbc.gridy = 0;
        viewPanel.add(messageJLabel2, gbc);
        
        messageJLabel3 = new JLabel("Available Balance: R");
        messageJLabel3.setFont(NORMAL_FONT);
        gbc.gridy = 1;
        viewPanel.add(messageJLabel3, gbc);
        
        messageJLabel4 = new JLabel("Total Balance: R");
        messageJLabel4.setFont(NORMAL_FONT);
        gbc.gridy = 2;
        viewPanel.add(messageJLabel4, gbc);
        
        JPanel navPanel = new JPanel();
        navPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));
        navPanel.setBackground(CARD_COLOR);
        
        button4 = createStyledButton("Previous", SECONDARY_COLOR);
        button1 = createStyledButton("Next", SECONDARY_COLOR);
        button3 = createStyledButton("Delete User", ERROR_COLOR);
        
        navPanel.add(button4);
        navPanel.add(button1);
        navPanel.add(button3);
        
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        viewPanel.add(navPanel, gbc);
        
        // Add User Panel
        JPanel addPanel = new JPanel();
        addPanel.setBackground(CARD_COLOR);
        addPanel.setLayout(new GridBagLayout());
        addPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                "Add New User",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                HEADER_FONT,
                TEXT_COLOR
            ),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        
        GridBagConstraints addGbc = new GridBagConstraints();
        addGbc.insets = new Insets(8, 5, 8, 5);
        addGbc.fill = GridBagConstraints.HORIZONTAL;
        
        messageJLabel7 = new JLabel("User Name:");
        messageJLabel7.setFont(NORMAL_FONT);
        addGbc.gridx = 0;
        addGbc.gridy = 0;
        addPanel.add(messageJLabel7, addGbc);
        
        inputField1 = new JTextField(20);
        inputField1.setFont(NORMAL_FONT);
        addGbc.gridx = 1;
        addPanel.add(inputField1, addGbc);
        
        messageJLabel8 = new JLabel("Account Number:");
        messageJLabel8.setFont(NORMAL_FONT);
        addGbc.gridx = 0;
        addGbc.gridy = 1;
        addPanel.add(messageJLabel8, addGbc);
        
        inputField2 = new JTextField(20);
        inputField2.setFont(NORMAL_FONT);
        addGbc.gridx = 1;
        addPanel.add(inputField2, addGbc);
        
        messageJLabel10 = new JLabel("PIN:");
        messageJLabel10.setFont(NORMAL_FONT);
        addGbc.gridx = 0;
        addGbc.gridy = 2;
        addPanel.add(messageJLabel10, addGbc);
        
        inputField4 = new JTextField(20);
        inputField4.setFont(NORMAL_FONT);
        addGbc.gridx = 1;
        addPanel.add(inputField4, addGbc);
        
        messageJLabel9 = new JLabel("Balance (R):");
        messageJLabel9.setFont(NORMAL_FONT);
        addGbc.gridx = 0;
        addGbc.gridy = 3;
        addPanel.add(messageJLabel9, addGbc);
        
        inputField3 = new JTextField(20);
        inputField3.setFont(NORMAL_FONT);
        addGbc.gridx = 1;
        addPanel.add(inputField3, addGbc);
        
        button2 = createStyledButton("Add User", SUCCESS_COLOR);
        addGbc.gridx = 0;
        addGbc.gridy = 4;
        addGbc.gridwidth = 2;
        addGbc.insets = new Insets(15, 5, 5, 5);
        addPanel.add(button2, addGbc);
        
        // Assemble panels
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new GridLayout(2, 1, 10, 10));
        contentPanel.setBackground(BACKGROUND_COLOR);
        contentPanel.add(viewPanel);
        contentPanel.add(addPanel);
        
        mainPanel.add(contentPanel, BorderLayout.CENTER);
        
        // Exit button
        Exit = createStyledButton("Back to Login", SECONDARY_COLOR);
        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(BACKGROUND_COLOR);
        bottomPanel.add(Exit);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);
        
        Mainframe.add(headerPanel, BorderLayout.NORTH);
        Mainframe.add(mainPanel, BorderLayout.CENTER);
        Mainframe.setSize(600, 700);
        Mainframe.repaint();
    }
    
    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(BUTTON_FONT);
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(150, 40));
        
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(bgColor.darker());
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(bgColor);
            }
        });
        
        return button;
    }
}
