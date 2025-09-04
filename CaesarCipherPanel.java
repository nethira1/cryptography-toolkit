package com.crypto;

import javax.swing.*;
import java.awt.*;

public class CaesarCipherPanel extends JPanel {
    private JTextArea inputText;
    private JTextArea outputText;
    private JButton encryptBtn;
    private JButton decryptBtn;
    private JButton clearBtn;
    private JSpinner shiftSpinner;
    
    public CaesarCipherPanel() {
        setLayout(new BorderLayout(5, 5));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        initComponents();
    }
    
    private void initComponents() {
        // Input panel
        JPanel inputPanel = new JPanel(new BorderLayout(5, 5));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Input Text"));
        inputText = new JTextArea(5, 30);
        inputText.setLineWrap(true);
        inputPanel.add(new JScrollPane(inputText), BorderLayout.CENTER);
        
        // Output panel
        JPanel outputPanel = new JPanel(new BorderLayout(5, 5));
        outputPanel.setBorder(BorderFactory.createTitledBorder("Output Text"));
        outputText = new JTextArea(5, 30);
        outputText.setLineWrap(true);
        outputText.setEditable(false);
        outputPanel.add(new JScrollPane(outputText), BorderLayout.CENTER);
        
        // Control panel
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        controlPanel.setBorder(BorderFactory.createTitledBorder("Caesar Cipher Settings"));
        
        controlPanel.add(new JLabel("Shift:"));
        shiftSpinner = new JSpinner(new SpinnerNumberModel(3, 1, 25, 1));
        controlPanel.add(shiftSpinner);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        encryptBtn = new JButton("Encrypt");
        decryptBtn = new JButton("Decrypt");
        clearBtn = new JButton("Clear");
        
        buttonPanel.add(encryptBtn);
        buttonPanel.add(decryptBtn);
        buttonPanel.add(clearBtn);
        
        // Add action listeners
        encryptBtn.addActionListener(e -> encrypt());
        decryptBtn.addActionListener(e -> decrypt());
        clearBtn.addActionListener(e -> {
            inputText.setText("");
            outputText.setText("");
        });
        
        // Layout management
        JPanel northPanel = new JPanel(new BorderLayout());
        northPanel.add(inputPanel, BorderLayout.NORTH);
        northPanel.add(controlPanel, BorderLayout.SOUTH);
        
        JPanel southPanel = new JPanel(new BorderLayout());
        southPanel.add(outputPanel, BorderLayout.CENTER);
        southPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(northPanel, BorderLayout.NORTH);
        add(southPanel, BorderLayout.CENTER);
    }
    
    private void encrypt() {
        String text = inputText.getText();
        if (text.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter text to encrypt");
            return;
        }
        
        int shift = (Integer) shiftSpinner.getValue();
        StringBuilder result = new StringBuilder();
        
        for (char c : text.toCharArray()) {
            if (Character.isLetter(c)) {
                char base = Character.isUpperCase(c) ? 'A' : 'a';
                char encrypted = (char) (((c - base + shift) % 26) + base);
                result.append(encrypted);
            } else {
                result.append(c);
            }
        }
        
        outputText.setText(result.toString());
    }
    
    private void decrypt() {
        String text = inputText.getText();
        if (text.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter text to decrypt");
            return;
        }
        
        int shift = (Integer) shiftSpinner.getValue();
        StringBuilder result = new StringBuilder();
        
        for (char c : text.toCharArray()) {
            if (Character.isLetter(c)) {
                char base = Character.isUpperCase(c) ? 'A' : 'a';
                char decrypted = (char) (((c - base - shift + 26) % 26) + base);
                result.append(decrypted);
            } else {
                result.append(c);
            }
        }
        
        outputText.setText(result.toString());
    }
}