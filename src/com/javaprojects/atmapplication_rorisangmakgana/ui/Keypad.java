package com.javaprojects.atmapplication_rorisangmakgana.ui;
import java.util.*;
import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;

public class Keypad {
    private Scanner input;
    private String userInput;
    public static JButton B1, B2, B3, B4, B5;
    public JButton B6, B7, B8, B9, B0, BClear, BEnter;
    
    // Color scheme
    private final Color BUTTON_COLOR = new Color(66, 66, 66);
    private final Color BUTTON_HOVER_COLOR = new Color(97, 97, 97);
    private final Color SPECIAL_BUTTON_COLOR = new Color(244, 67, 54);
    private final Color ENTER_BUTTON_COLOR = new Color(76, 175, 80);
    
    public Keypad(){
        input = new Scanner(System.in);
    }
    
    public int getInput() throws NullPointerException{
        return input.nextInt();
    }
    
    public void setButtons(){
        Font buttonFont = new Font("Segoe UI", Font.BOLD, 18);
        Dimension buttonSize = new Dimension(80, 60);
        
        B1 = createNumberButton("1", buttonFont, buttonSize);
        B2 = createNumberButton("2", buttonFont, buttonSize);
        B3 = createNumberButton("3", buttonFont, buttonSize);
        B4 = createNumberButton("4", buttonFont, buttonSize);
        B5 = createNumberButton("5", buttonFont, buttonSize);
        B6 = createNumberButton("6", buttonFont, buttonSize);
        B7 = createNumberButton("7", buttonFont, buttonSize);
        B8 = createNumberButton("8", buttonFont, buttonSize);
        B9 = createNumberButton("9", buttonFont, buttonSize);
        B0 = createNumberButton("0", buttonFont, buttonSize);
        
        BClear = createSpecialButton("Clear", buttonFont, new Dimension(170, 60));
        BEnter = createEnterButton("Enter", buttonFont, new Dimension(170, 60));
    }
    
    private JButton createNumberButton(String text, Font font, Dimension size) {
        JButton button = new JButton(text);
        button.setFont(font);
        button.setPreferredSize(size);
        button.setBackground(BUTTON_COLOR);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(33, 33, 33), 1),
            BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(BUTTON_HOVER_COLOR);
            }
            
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(BUTTON_COLOR);
            }
            
            public void mousePressed(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(158, 158, 158));
            }
            
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                button.setBackground(BUTTON_HOVER_COLOR);
            }
        });
        
        return button;
    }
    
    private JButton createSpecialButton(String text, Font font, Dimension size) {
        JButton button = new JButton(text);
        button.setFont(font);
        button.setPreferredSize(size);
        button.setBackground(SPECIAL_BUTTON_COLOR);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(198, 40, 40), 1),
            BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(SPECIAL_BUTTON_COLOR.darker());
            }
            
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(SPECIAL_BUTTON_COLOR);
            }
        });
        
        return button;
    }
    
    private JButton createEnterButton(String text, Font font, Dimension size) {
        JButton button = new JButton(text);
        button.setFont(font);
        button.setPreferredSize(size);
        button.setBackground(ENTER_BUTTON_COLOR);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(56, 142, 60), 1),
            BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(ENTER_BUTTON_COLOR.darker());
            }
            
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(ENTER_BUTTON_COLOR);
            }
        });
        
        return button;
    }
    
    public JPanel addKeypad(){
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.setBackground(new Color(245, 245, 245));
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                "Keypad",
                TitledBorder.CENTER,
                TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 12),
                new Color(100, 100, 100)
            ),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        // Row 1: 1, 2, 3
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(B1, gbc);
        gbc.gridx = 1;
        panel.add(B2, gbc);
        gbc.gridx = 2;
        panel.add(B3, gbc);
        
        // Row 2: 4, 5, 6
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(B4, gbc);
        gbc.gridx = 1;
        panel.add(B5, gbc);
        gbc.gridx = 2;
        panel.add(B6, gbc);
        
        // Row 3: 7, 8, 9
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(B7, gbc);
        gbc.gridx = 1;
        panel.add(B8, gbc);
        gbc.gridx = 2;
        panel.add(B9, gbc);
        
        // Row 4: Clear, 0, Enter
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(BClear, gbc);
        
        gbc.gridx = 1; gbc.gridy = 3;
        panel.add(B0, gbc);
        
        gbc.gridx = 2; gbc.gridy = 3;
        panel.add(BEnter, gbc);
        
        return panel;
    }
    
    public String userInput(){
        return userInput();
    }
    
    public void resetUserInput(){
        userInput = "";
    }
}
