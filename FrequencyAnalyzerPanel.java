package com.crypto;

import javax.swing.*;
import java.awt.*;

public class FrequencyAnalyzerPanel extends JPanel {
    private JTextArea inputText;
    private JTextArea frequencyText;
    
    public FrequencyAnalyzerPanel() {
        setLayout(new BorderLayout(5, 5));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        initComponents();
    }
    
    private void initComponents() {
        // Input panel
        JPanel inputPanel = new JPanel(new BorderLayout(5, 5));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Text to Analyze"));
        inputText = new JTextArea(5, 30);
        inputText.setLineWrap(true);
        inputPanel.add(new JScrollPane(inputText), BorderLayout.CENTER);
        
        // Frequency results panel
        JPanel frequencyPanel = new JPanel(new BorderLayout(5, 5));
        frequencyPanel.setBorder(BorderFactory.createTitledBorder("Frequency Analysis"));
        frequencyText = new JTextArea(10, 30);
        frequencyText.setEditable(false);
        frequencyPanel.add(new JScrollPane(frequencyText), BorderLayout.CENTER);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton analyzeBtn = new JButton("Analyze Frequencies");
        JButton clearBtn = new JButton("Clear");
        
        analyzeBtn.addActionListener(e -> analyzeFrequencies());
        clearBtn.addActionListener(e -> {
            inputText.setText("");
            frequencyText.setText("");
        });
        
        buttonPanel.add(analyzeBtn);
        buttonPanel.add(clearBtn);
        
        // Add components to main panel
        add(inputPanel, BorderLayout.NORTH);
        add(frequencyPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    private void analyzeFrequencies() {
        String text = inputText.getText();
        if (text.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter text to analyze");
            return;
        }
        
        // Simple frequency analysis
        int[] frequencies = new int[26];
        int totalLetters = 0;
        
        for (char c : text.toCharArray()) {
            if (Character.isLetter(c)) {
                char upper = Character.toUpperCase(c);
                frequencies[upper - 'A']++;
                totalLetters++;
            }
        }
        
        // Build result string
        StringBuilder result = new StringBuilder();
        result.append("Total letters: ").append(totalLetters).append("\n\n");
        result.append("Letter Frequencies:\n");
        result.append("------------------\n");
        
        for (int i = 0; i < 26; i++) {
            if (frequencies[i] > 0) {
                double percentage = (double) frequencies[i] / totalLetters * 100;
                result.append(String.format("%c: %d (%.2f%%)%n", 
                    (char) ('A' + i), frequencies[i], percentage));
            }
        }
        
        frequencyText.setText(result.toString());
    }
}
