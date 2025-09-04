package com.crypto;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class UIEffects {
    public static void applyFadeIn(JComponent component) {
        Timer timer = new Timer(20, new ActionListener() {
            float opacity = 0f;
            
            public void actionPerformed(ActionEvent e) {
                if (opacity < 1f) {
                    opacity += 0.05f;
                    setOpacity(component, opacity);
                } else {
                    ((Timer) e.getSource()).stop();
                }
            }
        });
        setOpacity(component, 0f);
        timer.start();
    }
    
    public static void applySuccessEffect(JComponent component) {
        if (!(component instanceof JButton)) return;
        
        JButton button = (JButton) component;
        Color original = button.getBackground();
        Timer timer = new Timer(100, new ActionListener() {
            int count = 0;
            
            public void actionPerformed(ActionEvent e) {
                if (count < 3) {
                    button.setBackground(count % 2 == 0 ? new Color(46, 204, 113) : original);
                    count++;
                } else {
                    button.setBackground(original);
                    ((Timer) e.getSource()).stop();
                }
            }
        });
        timer.start();
    }
    
    private static void setOpacity(JComponent component, float opacity) {
        // For Java 8 compatibility, we can't use setOpacity directly
        // This is a simplified approach
        Color bg = component.getBackground();
        Color newBg = new Color(bg.getRed(), bg.getGreen(), bg.getBlue(), (int)(opacity * 255));
        component.setBackground(newBg);
        
        Color fg = component.getForeground();
        Color newFg = new Color(fg.getRed(), fg.getGreen(), fg.getBlue(), (int)(opacity * 255));
        component.setForeground(newFg);
    }
}
