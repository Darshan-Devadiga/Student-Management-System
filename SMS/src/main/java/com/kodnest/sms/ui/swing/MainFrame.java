package com.kodnest.sms.ui.swing;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import java.awt.Font;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Component;
import javax.swing.Box;

public class MainFrame extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MainFrame frame = new MainFrame();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public MainFrame() {
		setTitle("Student Management System");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 400, 400);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		
		JPanel panel = new JPanel();
		contentPane.add(panel, BorderLayout.NORTH);
		panel.setLayout(new BorderLayout(0, 0));
		
		JLabel lblNewLabel = new JLabel("Student Management System");
		lblNewLabel.setFont(new Font("Segoe UI Black", Font.PLAIN, 18));
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		panel.add(lblNewLabel, BorderLayout.NORTH);
		
		JPanel panel_1 = new JPanel();
		contentPane.add(panel_1, BorderLayout.CENTER);
		panel_1.setLayout(new BoxLayout(panel_1, BoxLayout.Y_AXIS));
		
		Component verticalStrut_4 = Box.createVerticalStrut(20);
		panel_1.add(verticalStrut_4);
		
		JButton btnNewButton = new JButton("Add Student");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
//				JOptionPane.showMessageDialog(null, "Add Student screen (to be implemented)");
				AddStudentFrame addFrame = new AddStudentFrame();
			    addFrame.setVisible(true);

			}
		});
		btnNewButton.setAlignmentX(Component.CENTER_ALIGNMENT);
		panel_1.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("Get Student");
		btnNewButton_1.setAlignmentX(Component.CENTER_ALIGNMENT);
		btnNewButton_1.setAlignmentY(Component.TOP_ALIGNMENT);
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
//				JOptionPane.showMessageDialog(null, "Get Student screen (to be implemented)");
				GetStudentFrame getFrame = new GetStudentFrame();
				getFrame.setVisible(true);
			}
		});
		
		Component verticalStrut = Box.createVerticalStrut(20);
		panel_1.add(verticalStrut);
		panel_1.add(btnNewButton_1);
		
		JButton btnGetStudent = new JButton("Update Student");
		btnGetStudent.setAlignmentX(Component.CENTER_ALIGNMENT);
		btnGetStudent.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
//				JOptionPane.showMessageDialog(null, "Update Student screen (to be implemented)");
				UpdateStudentFrame updateFrame = new UpdateStudentFrame();
		        updateFrame.setVisible(true);
			}
		});
		
		Component verticalStrut_1 = Box.createVerticalStrut(20);
		panel_1.add(verticalStrut_1);
		panel_1.add(btnGetStudent);
		
		Component verticalStrut_2 = Box.createVerticalStrut(20);
		panel_1.add(verticalStrut_2);
		
		JButton btnNewButton_2 = new JButton("Delete Student");
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
//				JOptionPane.showMessageDialog(null, "Delete Student screen (to be implemented)");
				DeleteStudentFrame deleteFrame = new DeleteStudentFrame();
		        deleteFrame.setVisible(true);
			}
		});
		btnNewButton_2.setAlignmentX(Component.CENTER_ALIGNMENT);
		panel_1.add(btnNewButton_2);
		
		Component verticalStrut_3 = Box.createVerticalStrut(20);
		panel_1.add(verticalStrut_3);
		
		JButton btnNewButton_3 = new JButton("EXIT");
		btnNewButton_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// later we'll also close Hibernate SessionFactory here
	            int choice = JOptionPane.showConfirmDialog(
	                    null,
	                    "Are you sure you want to exit?",
	                    "Exit",
	                    JOptionPane.YES_NO_OPTION
	            );
	            if (choice == JOptionPane.YES_OPTION) {
	                dispose();
	                // HibernateUtil.shutdown();   // we’ll plug this in later
	                System.exit(0);
	            }
			}
		});
		btnNewButton_3.setAlignmentX(Component.CENTER_ALIGNMENT);
		panel_1.add(btnNewButton_3);

	}

}
