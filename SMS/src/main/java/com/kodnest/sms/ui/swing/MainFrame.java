package com.kodnest.sms.ui.swing;

import java.awt.BorderLayout;
import java.awt.Component;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import com.kodnest.sms.util.HibernateUtil;

public class MainFrame extends JFrame {

    private static final long serialVersionUID = 1L;

    private JButton btnAddStudent;
    private JButton btnGetStudent;
    private JButton btnUpdateStudent;
    private JButton btnDeleteStudent;
    private JButton btnExit;

    public MainFrame() {
        // Basic frame settings
        setTitle("Student Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 350);
        setLocationRelativeTo(null); // center on screen

        // Root panel with BorderLayout and padding
        JPanel contentPane = new JPanel(new BorderLayout(10, 10));
        contentPane.setBorder(new EmptyBorder(15, 15, 15, 15));
        setContentPane(contentPane);

        // ---------- TITLE ----------
        JLabel lblTitle = new JLabel("Student Management System");
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
        contentPane.add(lblTitle, BorderLayout.NORTH);

        // ---------- BUTTON PANEL (VERTICAL) ----------
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
        contentPane.add(buttonPanel, BorderLayout.CENTER);

        btnAddStudent = new JButton("Add Student");
        btnGetStudent = new JButton("Get Student");
        btnUpdateStudent = new JButton("Update Student");
        btnDeleteStudent = new JButton("Delete Student");
        btnExit = new JButton("Exit");

        // Center buttons horizontally
        btnAddStudent.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnGetStudent.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnUpdateStudent.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnDeleteStudent.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnExit.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Add buttons + vertical gaps
        buttonPanel.add(btnAddStudent);
        buttonPanel.add(Box.createVerticalStrut(8));

        buttonPanel.add(btnGetStudent);
        buttonPanel.add(Box.createVerticalStrut(8));

        buttonPanel.add(btnUpdateStudent);
        buttonPanel.add(Box.createVerticalStrut(8));

        buttonPanel.add(btnDeleteStudent);
        buttonPanel.add(Box.createVerticalStrut(8));

        buttonPanel.add(btnExit);

        // ---------- ACTIONS: open respective frames ----------
        btnAddStudent.addActionListener(e -> {
            AddStudentFrame addFrame = new AddStudentFrame();
            addFrame.setVisible(true);
        });

        btnGetStudent.addActionListener(e -> {
            GetStudentFrame getFrame = new GetStudentFrame();
            getFrame.setVisible(true);
        });

        btnUpdateStudent.addActionListener(e -> {
            UpdateStudentFrame updateFrame = new UpdateStudentFrame();
            updateFrame.setVisible(true);
        });

        btnDeleteStudent.addActionListener(e -> {
            DeleteStudentFrame deleteFrame = new DeleteStudentFrame();
            deleteFrame.setVisible(true);
        });

        // ---------- EXIT: confirm, shutdown Hibernate, exit ----------
        btnExit.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to exit?",
                    "Exit",
                    JOptionPane.YES_NO_OPTION
            );
            if (choice == JOptionPane.YES_OPTION) {
                // Attempt to shut down Hibernate safely (no harm if already closed)
                try {
                    HibernateUtil.shutdown();
                } catch (Exception ex) {
                    // log to console; do not prevent exit
                    ex.printStackTrace();
                }
                dispose();
                System.exit(0);
            }
        });
    }
}
