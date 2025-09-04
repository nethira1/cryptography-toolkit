package com.crypto;

import javax.swing.*;
import javax.swing.event.*;
import java.awt.*;
import java.awt.event.*;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

public class AESCipherPanel extends JPanel {
    private JTextArea inputText;
    private JTextArea outputText;
    private JButton generateKeyBtn;
    private JButton encryptBtn;
    private JButton decryptBtn;
    private JButton clearBtn;
    private JTextArea keyArea;
    
    private SecretKey secretKey;
    
    public AESCipherPanel() {
        setLayout(new BorderLayout(5, 5));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        setBackground(new Color(245, 245, 245)); // Light gray background
        initComponents();
        enhanceUI();
    }
    
    private void initComponents() {
        // Key generation panel
        JPanel keyPanel = new JPanel(new BorderLayout(5, 5));
        keyPanel.setBorder(BorderFactory.createTitledBorder("AES Key Generation"));
        keyPanel.setBackground(new Color(245, 245, 245));
        
        generateKeyBtn = new JButton("Generate New Key");
        generateKeyBtn.addActionListener(e -> generateKey());
        keyPanel.add(generateKeyBtn, BorderLayout.NORTH);
        
        keyArea = new JTextArea(3, 30);
        keyArea.setEditable(false);
        keyArea.setBackground(new Color(253, 253, 253));
        keyArea.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        JScrollPane keyScroll = new JScrollPane(keyArea);
        keyScroll.setBorder(BorderFactory.createTitledBorder("AES Secret Key (Base64)"));
        keyPanel.add(keyScroll, BorderLayout.CENTER);
        
        // Input panel
        JPanel inputPanel = new JPanel(new BorderLayout(5, 5));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Input Text"));
        inputPanel.setBackground(new Color(245, 245, 245));
        inputText = new JTextArea(5, 30);
        inputText.setLineWrap(true);
        inputText.setBackground(new Color(253, 253, 253));
        inputText.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        inputPanel.add(new JScrollPane(inputText), BorderLayout.CENTER);
        
        // Output panel
        JPanel outputPanel = new JPanel(new BorderLayout(5, 5));
        outputPanel.setBorder(BorderFactory.createTitledBorder("Output Text"));
        outputPanel.setBackground(new Color(245, 245, 245));
        outputText = new JTextArea(5, 30);
        outputText.setLineWrap(true);
        outputText.setEditable(false);
        outputText.setBackground(new Color(253, 253, 253));
        outputText.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        outputPanel.add(new JScrollPane(outputText), BorderLayout.CENTER);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setBackground(new Color(245, 245, 245));
        encryptBtn = new JButton("Encrypt");
        decryptBtn = new JButton("Decrypt");
        clearBtn = new JButton("Clear");
        
        encryptBtn.addActionListener(e -> encrypt());
        decryptBtn.addActionListener(e -> decrypt());
        clearBtn.addActionListener(e -> {
            inputText.setText("");
            outputText.setText("");
        });
        
        buttonPanel.add(encryptBtn);
        buttonPanel.add(decryptBtn);
        buttonPanel.add(clearBtn);
        
        // Layout
        JPanel northPanel = new JPanel(new BorderLayout());
        northPanel.setBackground(new Color(245, 245, 245));
        northPanel.add(keyPanel, BorderLayout.NORTH);
        northPanel.add(inputPanel, BorderLayout.SOUTH);
        
        JPanel southPanel = new JPanel(new BorderLayout());
        southPanel.setBackground(new Color(245, 245, 245));
        southPanel.add(outputPanel, BorderLayout.CENTER);
        southPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(northPanel, BorderLayout.NORTH);
        add(southPanel, BorderLayout.CENTER);
        
        // Generate initial key
        generateKey();
    }
    
    private void enhanceUI() {
        // Style buttons
        Color encryptColor = new Color(46, 204, 113);
        Color decryptColor = new Color(231, 76, 60);
        Color generateColor = new Color(52, 152, 219);
        Color clearColor = new Color(149, 165, 166);
        
        styleButton(generateKeyBtn, generateColor, "🔑");
        styleButton(encryptBtn, encryptColor, "🔒");
        styleButton(decryptBtn, decryptColor, "🔓");
        styleButton(clearBtn, clearColor, "🗑");
        
        // Add tooltips
        generateKeyBtn.setToolTipText("Generate new AES encryption key");
        encryptBtn.setToolTipText("Encrypt text using AES");
        decryptBtn.setToolTipText("Decrypt text using AES");
        clearBtn.setToolTipText("Clear all fields");
        
        // Add input validation
        inputText.getDocument().addDocumentListener(new DocumentListener() {
            public void changedUpdate(DocumentEvent e) { updateButtonStates(); }
            public void removeUpdate(DocumentEvent e) { updateButtonStates(); }
            public void insertUpdate(DocumentEvent e) { updateButtonStates(); }
            
            private void updateButtonStates() {
                boolean hasText = !inputText.getText().trim().isEmpty();
                encryptBtn.setEnabled(hasText);
                decryptBtn.setEnabled(hasText);
            }
        });
        
        // Initialize button states
        updateButtonStates();
    }
    
    private void styleButton(JButton button, Color color, String emoji) {
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(color.darker()),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        button.setText(emoji + " " + button.getText());
        button.setFocusPainted(false);
        
        // Hover effects
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                button.setBackground(color.brighter());
            }
            public void mouseExited(MouseEvent e) {
                button.setBackground(color);
            }
        });
    }
    
    private void updateButtonStates() {
        boolean hasText = !inputText.getText().trim().isEmpty();
        encryptBtn.setEnabled(hasText);
        decryptBtn.setEnabled(hasText);
    }
    
    private void generateKey() {
        try {
            KeyGenerator keyGen = KeyGenerator.getInstance("AES");
            keyGen.init(128, new SecureRandom()); // 128-bit key
            secretKey = keyGen.generateKey();
            
            // Display key in Base64 format
            String encodedKey = Base64.getEncoder().encodeToString(secretKey.getEncoded());
            keyArea.setText(encodedKey);
            
            // Visual feedback
            UIEffects.applySuccessEffect(generateKeyBtn);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Key generation error: " + ex.getMessage());
        }
    }
    
    private void encrypt() {
        if (secretKey == null) {
            JOptionPane.showMessageDialog(this, "Please generate a key first");
            return;
        }
        
        String text = inputText.getText();
        if (text.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter text to encrypt");
            return;
        }
        
        try {
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(Cipher.ENCRYPT_MODE, secretKey);
            
            byte[] encryptedBytes = cipher.doFinal(text.getBytes(StandardCharsets.UTF_8));
            String encryptedText = Base64.getEncoder().encodeToString(encryptedBytes);
            
            outputText.setText(encryptedText);
            
            // Visual feedback
            UIEffects.applySuccessEffect(encryptBtn);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Encryption error: " + ex.getMessage());
        }
    }
    
    private void decrypt() {
        if (secretKey == null) {
            JOptionPane.showMessageDialog(this, "Please generate a key first");
            return;
        }
        
        String text = inputText.getText();
        if (text.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter text to decrypt");
            return;
        }
        
        try {
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(Cipher.DECRYPT_MODE, secretKey);
            
            byte[] decodedBytes = Base64.getDecoder().decode(text);
            byte[] decryptedBytes = cipher.doFinal(decodedBytes);
            String decryptedText = new String(decryptedBytes, StandardCharsets.UTF_8);
            
            outputText.setText(decryptedText);
            
            // Visual feedback
            UIEffects.applySuccessEffect(decryptBtn);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Decryption error: " + ex.getMessage());
        }
    }
}