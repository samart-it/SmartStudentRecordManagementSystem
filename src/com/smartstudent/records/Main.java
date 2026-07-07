package com.smartstudent.records;

import com.smartstudent.records.gui.MainFrame;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
                // Default Swing styling is fine if system styling is unavailable.
            }
            new MainFrame().setVisible(true);
        });
    }
}
