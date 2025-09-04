package com.crypto;

import javax.swing.*;
import java.awt.*;

public class Main extends JFrame {
    private JTabbedPane tabbedPane;
    
    public Main() {
        setTitle("Cryptography Toolkit");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 700);
        setLocationRelativeTo(null);
        
        initComponents();
        setVisible(true);
    }
    
    private void initComponents() {
        tabbedPane = new JTabbedPane();
        
        // Add all cipher panels as tabs
        tabbedPane.addTab("Caesar Cipher", new CaesarCipherPanel());
        tabbedPane.addTab("Vigenère Cipher", new VigenereCipherPanel());
        tabbedPane.addTab("Frequency Analysis", new FrequencyAnalyzerPanel());
        tabbedPane.addTab("Brute Force",new BruteForcePanel());
        tabbedPane.addTab("RSA Encryption", new RSACipherPanel()); 
        tabbedPane.addTab("AES Encryption", new AESCipherPanel());
        
        add(tabbedPane, BorderLayout.CENTER);
        
        // Add menu bar
        JMenuBar menuBar = new JMenuBar();
        JMenu helpMenu = new JMenu("Help");
        JMenuItem aboutItem = new JMenuItem("About");
        aboutItem.addActionListener(e -> showAboutDialog());
        helpMenu.add(aboutItem);
        menuBar.add(helpMenu);
        setJMenuBar(menuBar);
    }
    
    private void showAboutDialog() {
        JOptionPane.showMessageDialog(this,
            "Cryptography Toolkit\n\n" +
            "An educational application demonstrating various cryptographic algorithms.\n" +
            "Includes Caesar, Vigenère ciphers with frequency analysis tools.",
            "About", JOptionPane.INFORMATION_MESSAGE);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::new);
    }
}