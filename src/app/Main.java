package app;

import view.MainFrame;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // Set system look and feel to FlatLaf
            com.formdev.flatlaf.FlatDarkLaf.setup();
            
            // Customize UI defaults for a premium look
            java.awt.Color darkBg = new java.awt.Color(26, 32, 44); // Dark blue-grey
            java.awt.Color brightText = new java.awt.Color(240, 248, 255); // Alice Blue (Bright)
            
            javax.swing.UIManager.put("Panel.background", darkBg);
            javax.swing.UIManager.put("OptionPane.background", darkBg);
            javax.swing.UIManager.put("TabbedPane.background", darkBg);
            javax.swing.UIManager.put("Viewport.background", darkBg);
            javax.swing.UIManager.put("Label.foreground", brightText);
            javax.swing.UIManager.put("TitledBorder.titleColor", brightText);
            javax.swing.UIManager.put("Table.background", new java.awt.Color(34, 42, 56));
            javax.swing.UIManager.put("Table.foreground", brightText);
            javax.swing.UIManager.put("Table.gridColor", new java.awt.Color(74, 85, 104));
            
            javax.swing.UIManager.put("defaultFont", new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14));
            javax.swing.UIManager.put("Button.arc", 8);
            javax.swing.UIManager.put("Component.arc", 8);
            javax.swing.UIManager.put("TextComponent.arc", 8);
            javax.swing.UIManager.put("ScrollBar.thumbArc", 999);
            javax.swing.UIManager.put("ScrollBar.thumbInsets", new java.awt.Insets(2, 2, 2, 2));

            MainFrame mainFrame = new MainFrame();
            mainFrame.setVisible(true);
        });
    }
}