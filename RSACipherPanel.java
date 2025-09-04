package com.crypto;

import javax.swing.*;
import java.awt.*;
import java.math.BigInteger;
import java.util.Random;

public class RSACipherPanel extends JPanel {
    private JTextArea inputText;
    private JTextArea outputText;
    private JButton generateKeysBtn;
    private JButton encryptBtn;
    private JButton decryptBtn;
    private JButton clearBtn;
    private JTextArea publicKeyArea;
    private JTextArea privateKeyArea;
    
    private BigInteger n, d, e; // RSA parameters
    private final int bitLength = 64; // Smaller for demonstration
    
    public RSACipherPanel() {
        setLayout(new BorderLayout(5, 5));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        initComponents();
    }
    
    private void initComponents() {
        // Key generation panel
        JPanel keyPanel = new JPanel(new BorderLayout(5, 5));
        keyPanel.setBorder(BorderFactory.createTitledBorder("RSA Key Generation"));
        
        generateKeysBtn = new JButton("Generate New Keys");
        generateKeysBtn.addActionListener(e -> generateKeys());
        keyPanel.add(generateKeysBtn, BorderLayout.NORTH);
        
        JPanel keysPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        
        publicKeyArea = new JTextArea(3, 30);
        publicKeyArea.setEditable(false);
        JScrollPane publicScroll = new JScrollPane(publicKeyArea);
        publicScroll.setBorder(BorderFactory.createTitledBorder("Public Key (e, n)"));
        keysPanel.add(publicScroll);
        
        privateKeyArea = new JTextArea(3, 30);
        privateKeyArea.setEditable(false);
        JScrollPane privateScroll = new JScrollPane(privateKeyArea);
        privateScroll.setBorder(BorderFactory.createTitledBorder("Private Key (d, n)"));
        keysPanel.add(privateScroll);
        
        keyPanel.add(keysPanel, BorderLayout.CENTER);
        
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
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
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
        northPanel.add(keyPanel, BorderLayout.NORTH);
        northPanel.add(inputPanel, BorderLayout.SOUTH);
        
        JPanel southPanel = new JPanel(new BorderLayout());
        southPanel.add(outputPanel, BorderLayout.CENTER);
        southPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(northPanel, BorderLayout.NORTH);
        add(southPanel, BorderLayout.CENTER);
        
        // Generate initial keys
        generateKeys();
    }
    
    private void generateKeys() {
        Random rnd = new Random();
        BigInteger p = BigInteger.probablePrime(bitLength, rnd);
        BigInteger q = BigInteger.probablePrime(bitLength, rnd);
        
        n = p.multiply(q);
        BigInteger phi = p.subtract(BigInteger.ONE).multiply(q.subtract(BigInteger.ONE));
        
        e = BigInteger.probablePrime(bitLength / 2, rnd);
        while (phi.gcd(e).compareTo(BigInteger.ONE) > 0 && e.compareTo(phi) < 0) {
            e = e.add(BigInteger.ONE);
        }
        
        d = e.modInverse(phi);
        
        publicKeyArea.setText("e: " + e + "\nn: " + n);
        privateKeyArea.setText("d: " + d + "\nn: " + n);
    }
    
    private void encrypt() {
        if (n == null || e == null) {
            JOptionPane.showMessageDialog(this, "Please generate keys first");
            return;
        }
        
        String text = inputText.getText();
        if (text.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter text to encrypt");
            return;
        }
        
        try {
            StringBuilder result = new StringBuilder();
            for (char c : text.toCharArray()) {
                BigInteger message = BigInteger.valueOf((int) c);
                BigInteger encrypted = message.modPow(e, n);
                result.append(encrypted).append(" ");
            }
            outputText.setText(result.toString().trim());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Encryption error: " + ex.getMessage());
        }
    }
    
    private void decrypt() {
        if (n == null || d == null) {
            JOptionPane.showMessageDialog(this, "Please generate keys first");
            return;
        }
        
        String text = inputText.getText();
        if (text.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter text to decrypt");
            return;
        }
        
        try {
            StringBuilder result = new StringBuilder();
            String[] numbers = text.split(" ");
            for (String num : numbers) {
                BigInteger encrypted = new BigInteger(num);
                BigInteger decrypted = encrypted.modPow(d, n);
                result.append((char) decrypted.intValue());
            }
            outputText.setText(result.toString());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Decryption error: " + ex.getMessage());
        }
    }
}
