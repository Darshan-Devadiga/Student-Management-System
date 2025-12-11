package com.kodnest.sms;

import java.awt.EventQueue;

import javax.swing.JOptionPane;
import javax.swing.UIManager;

import com.kodnest.sms.ui.swing.MainFrame;
import com.kodnest.sms.util.HibernateUtil;

public class StudentManagementSystem  {

    public static void main(String[] args) {
        // 1. Optional: make UI look like the OS (Windows theme, etc.)
//        try {
//            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
//        } catch (Exception ignore) {
//        }

        // 2. Initialize Hibernate early (fail fast if config is wrong)
        try {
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

        // 3. Start Swing UI on Event Dispatch Thread
        EventQueue.invokeLater(() -> {
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });

        // 4. Ensure Hibernate is closed when JVM exits
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            try {
                HibernateUtil.shutdown();   // make sure this method exists in HibernateUtil
            } catch (Exception e) {
                e.printStackTrace();
            }
        }));
    }
}
