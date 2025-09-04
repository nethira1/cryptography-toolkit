package com.crypto;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.border.*;
import java.util.prefs.Preferences;

public class ModernMain extends JFrame {
    private JTabbedPane tabbedPane;
    private Preferences prefs;
    private boolean darkMode = false;
    
    public ModernMain() {
        setTitle("🔐 Cryptography Toolkit Pro");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 750);
        setLocationRelativeTo(null);
        
        // Load preferences
        prefs = Preferences.userNodeForPackage(ModernMain.class);
        darkMode = prefs.getBoolean("darkMode", false);
        
        initComponents();
        applyTheme();
        setVisible(true);
    }
    
    private void initComponents() {
        // Create modern tabbed pane
        tabbedPane = new JTabbedPane(JTabbedPane.TOP, JTabbedPane.SCROLL_TAB_LAYOUT);
        
        // Add tabs with icons
        addTabWithIcon("Caesar Cipher", "🧮", new CaesarCipherPanel());
        addTabWithIcon("Vigenère Cipher", "🔑", new VigenereCipherPanel());
        addTabWithIcon("Frequency Analysis", "📊", new FrequencyAnalyzerPanel());
        addTabWithIcon("Brute Force", "⚡", new BruteForcePanel());
        addTabWithIcon("RSA Encryption", "🔒", new RSACipherPanel());
        addTabWithIcon("AES Encryption", "🛡", new AESCipherPanel());
        
        add(tabbedPane, BorderLayout.CENTER);
        createModernMenuBar();
        createStatusBar();
    }
    
    private void addTabWithIcon(String title, String emoji, JPanel panel) {
        JLabel tabLabel = new JLabel(emoji + " " + title);
        tabLabel.setFont(new Font("Segoe UI Emoji", Font.BOLD, 12));
        tabbedPane.addTab(title, panel);
        int tabIndex = tabbedPane.getTabCount() - 1;
        tabbedPane.setTabComponentAt(tabIndex, tabLabel);
        
        // Apply theme to the new panel
        applyThemeToPanel(panel);
    }
    
    private void applyTheme() {
        if (darkMode) {
            applyDarkTheme();
        } else {
            applyLightTheme();
        }
        
        // Apply theme to all existing panels
        for (int i = 0; i < tabbedPane.getTabCount(); i++) {
            Component comp = tabbedPane.getComponentAt(i);
            if (comp instanceof JPanel) {
                applyThemeToPanel((JPanel) comp);
            }
        }
    }
    
    private void applyLightTheme() {
        Color bgColor = new Color(245, 245, 245);
        Color fgColor = Color.DARK_GRAY;
        Color accentColor = new Color(0, 102, 204);
        
        getContentPane().setBackground(bgColor);
        tabbedPane.setBackground(bgColor);
        tabbedPane.setForeground(fgColor);
        
        UIManager.put("TabbedPane.background", bgColor);
        UIManager.put("TabbedPane.foreground", fgColor);
        UIManager.put("TabbedPane.selected", accentColor);
        
        UIManager.put("Button.background", accentColor);
        UIManager.put("Button.foreground", Color.WHITE);
        UIManager.put("Button.font", new Font("Segoe UI", Font.BOLD, 12));
        
        UIManager.put("TextArea.background", new Color(253, 253, 253));
        UIManager.put("TextArea.foreground", Color.BLACK);
        UIManager.put("TextArea.border", BorderFactory.createLineBorder(new Color(200, 200, 200)));
        
        UIManager.put("TitledBorder.titleColor", fgColor);
        UIManager.put("TitledBorder.border", BorderFactory.createLineBorder(new Color(200, 200, 200)));
    }
    
    private void applyDarkTheme() {
        Color bgColor = new Color(45, 45, 45);
        Color fgColor = Color.LIGHT_GRAY;
        Color accentColor = new Color(0, 150, 255);
        
        getContentPane().setBackground(bgColor);
        tabbedPane.setBackground(bgColor);
        tabbedPane.setForeground(fgColor);
        
        UIManager.put("TabbedPane.background", bgColor);
        UIManager.put("TabbedPane.foreground", fgColor);
        UIManager.put("TabbedPane.selected", accentColor);
        
        UIManager.put("Button.background", accentColor);
        UIManager.put("Button.foreground", Color.WHITE);
        UIManager.put("Button.font", new Font("Segoe UI", Font.BOLD, 12));
        
        UIManager.put("TextArea.background", new Color(60, 60, 60));
        UIManager.put("TextArea.foreground", Color.WHITE);
        UIManager.put("TextArea.border", BorderFactory.createLineBorder(new Color(100, 100, 100)));
        
        UIManager.put("TitledBorder.titleColor", fgColor);
        UIManager.put("TitledBorder.border", BorderFactory.createLineBorder(new Color(100, 100, 100)));
    }
    
    private void applyThemeToPanel(JPanel panel) {
        Color bgColor = darkMode ? new Color(45, 45, 45) : new Color(245, 245, 245);
        Color fgColor = darkMode ? Color.LIGHT_GRAY : Color.DARK_GRAY;
        
        panel.setBackground(bgColor);
        panel.setForeground(fgColor);
        
        // Recursively set colors for all components
        for (Component comp : panel.getComponents()) {
            setComponentColors(comp, bgColor, fgColor);
        }
    }
    
    private void setComponentColors(Component comp, Color bg, Color fg) {
        if (comp instanceof JTextArea) {
            JTextArea ta = (JTextArea) comp;
            if (ta.isEditable()) {
                ta.setBackground(darkMode ? new Color(60, 60, 60) : new Color(253, 253, 253));
                ta.setForeground(fg);
            }
        } else if (comp instanceof JTextField) {
            JTextField tf = (JTextField) comp;
            tf.setBackground(darkMode ? new Color(60, 60, 60) : new Color(253, 253, 253));
            tf.setForeground(fg);
        } else if (comp instanceof JButton) {
            // Buttons keep their special colors
        } else if (comp instanceof JPanel) {
            JPanel panel = (JPanel) comp;
            panel.setBackground(bg);
            panel.setForeground(fg);
            for (Component child : panel.getComponents()) {
                setComponentColors(child, bg, fg);
            }
        }
    }
    
    private void createModernMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        menuBar.setBackground(darkMode ? new Color(60, 60, 60) : new Color(240, 240, 240));
        
        // File Menu
        JMenu fileMenu = new JMenu("📁 File");
        JMenuItem newItem = new JMenuItem("New Session");
        JMenuItem saveItem = new JMenuItem("Save Output");
        JMenuItem exitItem = new JMenuItem("Exit");
        
        newItem.addActionListener(e -> resetAllTabs());
        saveItem.addActionListener(e -> saveOutput());
        exitItem.addActionListener(e -> System.exit(0));
        
        fileMenu.add(newItem);
        fileMenu.add(saveItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);
        
        // View Menu
        JMenu viewMenu = new JMenu("👁 View");
        JCheckBoxMenuItem darkModeItem = new JCheckBoxMenuItem("Dark Mode");
        darkModeItem.setSelected(darkMode);
        darkModeItem.addActionListener(e -> toggleDarkMode());
        
        viewMenu.add(darkModeItem);
        
        // Help Menu
        JMenu helpMenu = new JMenu("❓ Help");
        JMenuItem aboutItem = new JMenuItem("About");
        JMenuItem guideItem = new JMenuItem("User Guide");
        
        aboutItem.addActionListener(e -> showAboutDialog());
        guideItem.addActionListener(e -> showUserGuide());
        
        helpMenu.add(guideItem);
        helpMenu.add(aboutItem);
        
        menuBar.add(fileMenu);
        menuBar.add(viewMenu);
        menuBar.add(helpMenu);
        
        setJMenuBar(menuBar);
    }
    
    private void toggleDarkMode() {
        darkMode = !darkMode;
        prefs.putBoolean("darkMode", darkMode);
        applyTheme();
        repaint();
    }
    
    private void resetAllTabs() {
        int result = JOptionPane.showConfirmDialog(this, 
            "Reset all tabs to their initial state?", "New Session", 
            JOptionPane.YES_NO_OPTION);
        
        if (result == JOptionPane.YES_OPTION) {
            // Reset each tab
            for (int i = 0; i < tabbedPane.getTabCount(); i++) {
                Component comp = tabbedPane.getComponentAt(i);
                if (comp instanceof CaesarCipherPanel) {
                    // Add reset logic for each panel type
                }
                // Add reset for other panel types
            }
        }
    }
    
    private void saveOutput() {
        JFileChooser fileChooser = new JFileChooser();
        int result = fileChooser.showSaveDialog(this);
        
        if (result == JFileChooser.APPROVE_OPTION) {
            // Get current tab's output and save to file
            Component currentTab = tabbedPane.getComponentAt(tabbedPane.getSelectedIndex());
            String content = "";
            
            if (currentTab instanceof AESCipherPanel) {
                // Get output from AES panel
            }
            // Add handling for other panel types
            
            // Save content to file
        }
    }
    
    private void createStatusBar() {
        JPanel statusBar = new JPanel(new BorderLayout());
        statusBar.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, 
            darkMode ? new Color(100, 100, 100) : Color.GRAY));
        statusBar.setBackground(darkMode ? new Color(60, 60, 60) : new Color(240, 240, 240));
        
        JLabel statusLabel = new JLabel(" Ready");
        statusLabel.setForeground(darkMode ? Color.LIGHT_GRAY : Color.DARK_GRAY);
        statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        
        JLabel cryptoInfo = new JLabel("🔐 Secure • AES-128 • RSA-64");
        cryptoInfo.setForeground(darkMode ? Color.LIGHT_GRAY : Color.DARK_GRAY);
        cryptoInfo.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        cryptoInfo.setHorizontalAlignment(SwingConstants.RIGHT);
        
        statusBar.add(statusLabel, BorderLayout.WEST);
        statusBar.add(cryptoInfo, BorderLayout.EAST);
        
        add(statusBar, BorderLayout.SOUTH);
    }
    
    private void showAboutDialog() {
        JOptionPane.showMessageDialog(this,
            "Cryptography Toolkit Pro\n\n" +
            "Version 2.0\n" +
            "An educational application demonstrating various cryptographic algorithms.\n" +
            "Includes Caesar, Vigenère, RSA, and AES encryption with analysis tools.",
            "About", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void showUserGuide() {
        JTextArea guideArea = new JTextArea(20, 50);
        guideArea.setText("Cryptography Toolkit Pro - User Guide\n\n" +
            "1. Caesar Cipher: Basic substitution cipher with adjustable shift\n" +
            "2. Vigenère Cipher: Polyalphabetic cipher using a keyword\n" +
            "3. Frequency Analysis: Analyze letter frequencies in text\n" +
            "4. Brute Force: Try all possible Caesar cipher keys\n" +
            "5. RSA Encryption: Public-key encryption using prime numbers\n" +
            "6. AES Encryption: Modern symmetric encryption standard\n\n" +
            "Tips:\n- Use Dark Mode from the View menu for better visibility\n" +
            "- Save your results using File > Save Output");
        guideArea.setEditable(false);
        guideArea.setCaretPosition(0);
        
        JScrollPane scrollPane = new JScrollPane(guideArea);
        JOptionPane.showMessageDialog(this, scrollPane, "User Guide", 
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    public static void main(String[] args) {
        // Set modern look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(ModernMain::new);
    }
}
