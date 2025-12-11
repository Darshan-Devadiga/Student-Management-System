package com.kodnest.sms;

import java.awt.EventQueue;

import javax.swing.JOptionPane;
//import javax.swing.UIManager;

import com.kodnest.sms.ui.swing.MainFrame;
import com.kodnest.sms.util.HibernateUtil;

public class StudentManagementSystem {

    public static void main(String[] args) {
//        try {
//            // Optional: use system look & feel (makes it look more native)
//            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
//        } catch (Exception ignore) {}

        try {
            // 🔹 Force Hibernate init at startup (so if config is wrong, you fail fast)
            HibernateUtil.getSessionFactory();
        } catch (Throwable ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(
                    null,
                    "Failed to initialize Hibernate.\n" + ex.getMessage(),
                    "Startup Error",
                    JOptionPane.ERROR_MESSAGE
            );
            System.exit(1);
        }

        // 🔹 Start Swing UI on Event Dispatch Thread
        EventQueue.invokeLater(() -> {
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });

        // 🔹 Ensure Hibernate closes when JVM exits
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            HibernateUtil.shutdown();
        }));
    }
}
