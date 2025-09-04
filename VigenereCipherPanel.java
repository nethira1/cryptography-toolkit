package com.crypto;

import javax.swing.*;
import java.awt.*;

public class VigenereCipherPanel extends JPanel {
    private JTextArea inputText;
    private JTextArea outputText;
    private JButton encryptBtn;
    private JButton decryptBtn;
    private JButton clearBtn;
    private JTextField keyField;
    
    public VigenereCipherPanel() {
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
        controlPanel.setBorder(BorderFactory.createTitledBorder("Vigenère Cipher Settings"));
        
        controlPanel.add(new JLabel("Key:"));
        keyField = new JTextField(15);
        controlPanel.add(keyField);
        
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
            keyField.setText("");
        });
        
        // Layout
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
        String key = keyField.getText().toUpperCase().replaceAll("[^A-Z]", "");
        
        if (text.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter text to encrypt");
            return;
        }
        if (key.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a key");
            return;
        }
        
        StringBuilder result = new StringBuilder();
        int keyIndex = 0;
        
        for (char c : text.toCharArray()) {
            if (Character.isLetter(c)) {
                char base = Character.isUpperCase(c) ? 'A' : 'a';
                char keyChar = key.charAt(keyIndex % key.length());
                int shift = keyChar - 'A';
                
                char encrypted = (char) (((c - base + shift) % 26) + base);
                result.append(encrypted);
                
                keyIndex++;
            } else {
                result.append(c);
            }
        }
        
        outputText.setText(result.toString());
    }
    
    private void decrypt() {
        String text = inputText.getText();
        String key = keyField.getText().toUpperCase().replaceAll("[^A-Z]", "");
        
        if (text.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter text to decrypt");
            return;
        }
        if (key.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a key");
            return;
        }
        
        StringBuilder result = new StringBuilder();
        int keyIndex = 0;
        
        for (char c : text.toCharArray()) {
            if (Character.isLetter(c)) {
                char base = Character.isUpperCase(c) ? 'A' : 'a';
                char keyChar = key.charAt(keyIndex % key.length());
                int shift = keyChar - 'A';
                
                char decrypted = (char) (((c - base - shift + 26) % 26) + base);
                result.append(decrypted);
                
                keyIndex++;
            } else {
                result.append(c);
            }
        }
        
        outputText.setText(result.toString());
    }
}
