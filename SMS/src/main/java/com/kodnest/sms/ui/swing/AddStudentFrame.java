package com.kodnest.sms.ui.swing;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.kodnest.sms.entity.Student;
import com.kodnest.sms.util.HibernateUtil;

public class AddStudentFrame extends JFrame {

    private JTextField txtName;
    private JTextField txtPhone;
    private JTextField txtEmail;
    private JTextField txtCgpa;
    private JTextField txtYop;
    private JCheckBox chkGraduated;
    private JTextField txtGender;

    private JButton btnSave;
    private JButton btnCancel;

    public AddStudentFrame() {
        setTitle("Add Student");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(662, 483);
        setLocationRelativeTo(null); // center on screen

        // ----- MAIN LAYOUT -----
        getContentPane().setLayout(new BorderLayout(10, 7));

        // ----- FORM PANEL -----
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(7, 2, 5, 5));
        formPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        getContentPane().add(formPanel, BorderLayout.CENTER);

        // Name
        formPanel.add(new JLabel("Name:"));
        txtName = new JTextField();
        formPanel.add(txtName);

        // Phone No
        formPanel.add(new JLabel("Phone No:"));
        txtPhone = new JTextField();
        formPanel.add(txtPhone);

        // Email
        formPanel.add(new JLabel("Email:"));
        txtEmail = new JTextField();
        formPanel.add(txtEmail);

        // CGPA
        formPanel.add(new JLabel("CGPA:"));
        txtCgpa = new JTextField();
        formPanel.add(txtCgpa);

        // Year of Passing
        formPanel.add(new JLabel("Year of Passing:"));
        txtYop = new JTextField();
        formPanel.add(txtYop);

        // Graduated (checkbox)
        formPanel.add(new JLabel("Graduated:"));
        chkGraduated = new JCheckBox("Yes");
        formPanel.add(chkGraduated);

        // Gender
        formPanel.add(new JLabel("Gender (M/F):"));
        txtGender = new JTextField();
        formPanel.add(txtGender);

        // ----- BUTTON PANEL -----
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        getContentPane().add(buttonPanel, BorderLayout.SOUTH);

        btnSave = new JButton("Save");
        btnCancel = new JButton("Cancel");

        buttonPanel.add(btnSave);
        buttonPanel.add(btnCancel);

        // ----- BUTTON ACTIONS -----

        // Save Button: collect data & persist using Hibernate
        btnSave.addActionListener(e -> saveStudent());

        // Cancel Button: close window
        btnCancel.addActionListener(e -> dispose());
    }

    private void saveStudent() {
        // 1. Read and validate inputs
        String name = txtName.getText().trim();
        String phoneStr = txtPhone.getText().trim();
        String email = txtEmail.getText().trim();
        String cgpaStr = txtCgpa.getText().trim();
        String yopStr = txtYop.getText().trim();
        boolean isGraduated = chkGraduated.isSelected();
        String genderStr = txtGender.getText().trim();

        if (name.isEmpty() || phoneStr.isEmpty() || email.isEmpty()
                || cgpaStr.isEmpty() || yopStr.isEmpty() || genderStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required.",
                    "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        char gender = genderStr.charAt(0); // take first character

        long phoneNo;
        float cgpa;
        int yop;

        try {
            phoneNo = Long.parseLong(phoneStr);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Phone number must be a valid number.",
                    "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            cgpa = Float.parseFloat(cgpaStr);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "CGPA must be a valid decimal number.",
                    "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            yop = Integer.parseInt(yopStr);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Year of Passing must be an integer.",
                    "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // 2. Hibernate Save
        SessionFactory factory = HibernateUtil.getSessionFactory();
        Transaction tx = null;

        try (Session session = factory.openSession()) {
            tx = session.beginTransaction();

            // Using constructor from your Student entity (without id)
            Student student = new Student(name, phoneNo, email, cgpa, yop, isGraduated, gender);

            session.persist(student);

            tx.commit();

            JOptionPane.showMessageDialog(this, "Student added successfully!",
                    "Success", JOptionPane.INFORMATION_MESSAGE);

            // Clear fields for next entry
            clearForm();

        } catch (Exception ex) {
            ex.printStackTrace();
            if (tx != null) {
                tx.rollback();
            }
            JOptionPane.showMessageDialog(this,
                    "Error while saving student: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearForm() {
        txtName.setText("");
        txtPhone.setText("");
        txtEmail.setText("");
        txtCgpa.setText("");
        txtYop.setText("");
        chkGraduated.setSelected(false);
        txtGender.setText("");
        txtName.requestFocus();
    }
}
