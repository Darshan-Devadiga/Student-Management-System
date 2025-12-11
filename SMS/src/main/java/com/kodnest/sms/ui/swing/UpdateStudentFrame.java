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

public class UpdateStudentFrame extends JFrame {

    private JTextField txtId;
    private JTextField txtName;
    private JTextField txtPhone;
    private JTextField txtEmail;
    private JTextField txtCgpa;
    private JTextField txtYop;
    private JCheckBox chkGraduated;
    private JTextField txtGender;

    private JButton btnLoad;
    private JButton btnUpdate;
    private JButton btnCancel;

    private Student loadedStudent; // to keep track of loaded student

    public UpdateStudentFrame() {
        setTitle("Update Student");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(700, 500);
        setLocationRelativeTo(null);

        getContentPane().setLayout(new BorderLayout(10, 10));

        // ---------- TOP PANEL: ID + Load ----------
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        getContentPane().add(topPanel, BorderLayout.NORTH);

        topPanel.add(new JLabel("Student ID:"));
        txtId = new JTextField(10);
        topPanel.add(txtId);

        btnLoad = new JButton("Load");
        topPanel.add(btnLoad);

        // ---------- FORM PANEL ----------
        JPanel formPanel = new JPanel(new GridLayout(7, 2, 5, 5));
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

        // Graduated
        formPanel.add(new JLabel("Graduated:"));
        chkGraduated = new JCheckBox("Yes");
        formPanel.add(chkGraduated);

        // Gender
        formPanel.add(new JLabel("Gender (M/F):"));
        txtGender = new JTextField();
        formPanel.add(txtGender);

        // ---------- BUTTON PANEL ----------
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        getContentPane().add(buttonPanel, BorderLayout.SOUTH);

        btnUpdate = new JButton("Update");
        btnCancel = new JButton("Cancel");

        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnCancel);

        // Disable form until a student is loaded
        setFormEnabled(false);

        // ---------- ACTIONS ----------
        btnLoad.addActionListener(e -> loadStudent());
        btnUpdate.addActionListener(e -> updateStudent());
        btnCancel.addActionListener(e -> dispose());
    }

    private void setFormEnabled(boolean enabled) {
        txtName.setEnabled(enabled);
        txtPhone.setEnabled(enabled);
        txtEmail.setEnabled(enabled);
        txtCgpa.setEnabled(enabled);
        txtYop.setEnabled(enabled);
        chkGraduated.setEnabled(enabled);
        txtGender.setEnabled(enabled);
        btnUpdate.setEnabled(enabled);
    }

    private void loadStudent() {
        String idStr = txtId.getText().trim();
        if (idStr.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter a Student ID.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id;
        try {
            id = Integer.parseInt(idStr);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Student ID must be a valid integer.",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        SessionFactory factory = HibernateUtil.getSessionFactory();

        try (Session session = factory.openSession()) {
            loadedStudent = session.get(Student.class, id);

            if (loadedStudent != null) {
                // Fill form fields
                txtName.setText(loadedStudent.getName());
                txtPhone.setText(String.valueOf(loadedStudent.getPhoneNo()));
                txtEmail.setText(loadedStudent.getEmail());
                txtCgpa.setText(String.valueOf(loadedStudent.getCgpa()));
                txtYop.setText(String.valueOf(loadedStudent.getYop()));
                chkGraduated.setSelected(loadedStudent.isGraduated());
                txtGender.setText(String.valueOf(loadedStudent.getGender()));

                setFormEnabled(true);

            } else {
                setFormEnabled(false);
                JOptionPane.showMessageDialog(this,
                        "No student found with ID: " + id,
                        "Not Found",
                        JOptionPane.INFORMATION_MESSAGE);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this,
                    "Error while loading student: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateStudent() {
        if (loadedStudent == null) {
            JOptionPane.showMessageDialog(this,
                    "No student loaded. Please load a student first.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Read inputs
        String name = txtName.getText().trim();
        String phoneStr = txtPhone.getText().trim();
        String email = txtEmail.getText().trim();
        String cgpaStr = txtCgpa.getText().trim();
        String yopStr = txtYop.getText().trim();
        boolean isGraduated = chkGraduated.isSelected();
        String genderStr = txtGender.getText().trim();

        if (name.isEmpty() || phoneStr.isEmpty() || email.isEmpty()
                || cgpaStr.isEmpty() || yopStr.isEmpty() || genderStr.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "All fields are required.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        long phoneNo;
        float cgpa;
        int yop;
        char gender;

        try {
            phoneNo = Long.parseLong(phoneStr);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Phone number must be a valid number.",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            cgpa = Float.parseFloat(cgpaStr);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "CGPA must be a valid decimal number.",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            yop = Integer.parseInt(yopStr);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Year of Passing must be an integer.",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        genderStr = genderStr.toUpperCase();
        gender = genderStr.charAt(0);
        if (gender != 'M' && gender != 'F') {
            JOptionPane.showMessageDialog(this,
                    "Gender must be 'M' or 'F'.",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Hibernate update
        SessionFactory factory = HibernateUtil.getSessionFactory();
        Transaction tx = null;

        try (Session session = factory.openSession()) {
            tx = session.beginTransaction();

            // Reattach entity or get fresh instance
            Student s = session.get(Student.class, loadedStudent.getId());
            if (s == null) {
                JOptionPane.showMessageDialog(this,
                        "Student no longer exists in DB.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                tx.rollback();
                return;
            }

            s.setName(name);
            s.setPhoneNo(phoneNo);
            s.setEmail(email);
            s.setCgpa(cgpa);
            s.setYop(yop);
            s.setGraduated(isGraduated);
            s.setGender(gender);

            session.merge(s);

            tx.commit();

            JOptionPane.showMessageDialog(this,
                    "Student updated successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);

        } catch (Exception ex) {
            ex.printStackTrace();
            if (tx != null) {
                tx.rollback();
            }
            JOptionPane.showMessageDialog(this,
                    "Error while updating student: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}
