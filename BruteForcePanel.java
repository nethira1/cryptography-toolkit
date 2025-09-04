package com.crypto;

import javax.swing.*;
import java.awt.*;
import java.util.concurrent.Executors;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

public class BruteForcePanel extends JPanel {
    private JTextArea cipherText;
    private JTextArea resultsText;
    private JButton startBtn;
    private JButton stopBtn;
    private JSpinner maxShiftSpinner;
    private AtomicBoolean running = new AtomicBoolean(false);
    
    public BruteForcePanel() {
        setLayout(new BorderLayout(5, 5));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        initComponents();
    }
    
    private void initComponents() {
        // Cipher text panel
        JPanel cipherPanel = new JPanel(new BorderLayout(5, 5));
        cipherPanel.setBorder(BorderFactory.createTitledBorder("Cipher Text"));
        cipherText = new JTextArea(5, 30);
        cipherText.setLineWrap(true);
        cipherPanel.add(new JScrollPane(cipherText), BorderLayout.CENTER);
        
        // Results panel
        JPanel resultsPanel = new JPanel(new BorderLayout(5, 5));
        resultsPanel.setBorder(BorderFactory.createTitledBorder("Brute Force Results"));
        resultsText = new JTextArea(10, 30);
        resultsText.setEditable(false);
        resultsPanel.add(new JScrollPane(resultsText), BorderLayout.CENTER);
        
        // Control panel
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        controlPanel.setBorder(BorderFactory.createTitledBorder("Brute Force Settings"));
        
        controlPanel.add(new JLabel("Max Shift:"));
        maxShiftSpinner = new JSpinner(new SpinnerNumberModel(25, 1, 25, 1));
        controlPanel.add(maxShiftSpinner);
        
        startBtn = new JButton("Start Brute Force");
        stopBtn = new JButton("Stop");
        stopBtn.setEnabled(false);
        
        startBtn.addActionListener(e -> startBruteForce());
        stopBtn.addActionListener(e -> stopBruteForce());
        
        controlPanel.add(startBtn);
        controlPanel.add(stopBtn);
        
        // Add components to main panel
        add(cipherPanel, BorderLayout.NORTH);
        add(resultsPanel, BorderLayout.CENTER);
        add(controlPanel, BorderLayout.SOUTH);
    }
    
    private void startBruteForce() {
        String text = cipherText.getText();
        if (text.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter cipher text to analyze");
            return;
        }
        
        running.set(true);
        startBtn.setEnabled(false);
        stopBtn.setEnabled(true);
        resultsText.setText("Starting brute force attack...\n\n");
        
        // Run in background thread to keep UI responsive
        ExecutorService executor = Executors.newSingleThreadExecutor();
        executor.execute(() -> {
            int maxShift = (Integer) maxShiftSpinner.getValue();
            
            for (int shift = 1; shift <= maxShift && running.get(); shift++) {
                final int currentShift = shift;
                StringBuilder decrypted = new StringBuilder();
                
                for (char c : text.toCharArray()) {
                    if (Character.isLetter(c)) {
                        char base = Character.isUpperCase(c) ? 'A' : 'a';
                        char decryptedChar = (char) (((c - base - currentShift + 26) % 26) + base);
                        decrypted.append(decryptedChar);
                    } else {
                        decrypted.append(c);
                    }
                }
                
                final String result = decrypted.toString();
                
                // Update UI on EDT
                SwingUtilities.invokeLater(() -> {
                    resultsText.append(String.format("Shift %d: %s%n%n", currentShift, result));
                    resultsText.setCaretPosition(resultsText.getDocument().getLength());
                });
                
                // Small delay to visualize progress
                try {
                    Thread.sleep(300);
                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
            
            SwingUtilities.invokeLater(() -> {
                resultsText.append(running.get() ? "Brute force complete!" : "Brute force stopped");
                startBtn.setEnabled(true);
                stopBtn.setEnabled(false);
                running.set(false);
            });
        });
        
        executor.shutdown();
    }
    
    private void stopBruteForce() {
        running.set(false);
    }
}
