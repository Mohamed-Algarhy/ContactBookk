package com.contactbook;

import com.contactbook.database.DatabaseConnection;
import com.contactbook.view.MainFrame;
import javax.swing.*;

/** Application entry point. */
public class Main {
    public static void main(String[] args) {
        // Swing components should be created on the Event Dispatch Thread.
        SwingUtilities.invokeLater(() -> {
            try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); }
            catch (Exception ignored) { /* Use Swing's default look and feel. */ }
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
            Runtime.getRuntime().addShutdownHook(new Thread(DatabaseConnection.getInstance()::close));
        });
    }
}
