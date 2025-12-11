package com.kodnest.sms.ui.swing;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.kodnest.sms.entity.Student;
import com.kodnest.sms.util.HibernateUtil;

public class GetStudentFrame extends JFrame {

    private JTextField txtId;
    private JButton btnSearch;
    private JTextArea txtResult;

    public GetStudentFrame() {
        setTitle("Get Student");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(450, 300);
        setLocationRelativeTo(null); // center

        getContentPane().setLayout(new BorderLayout(10, 10));

        // --------- TOP PANEL: ID + Search Button ----------
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        getContentPane().add(topPanel, BorderLayout.NORTH);

        topPanel.add(new JLabel("Student ID:"));
        txtId = new JTextField(10);
        topPanel.add(txtId);

        btnSearch = new JButton("Search");
        topPanel.add(btnSearch);

        // --------- CENTER: RESULT AREA ----------
        txtResult = new JTextArea();
        txtResult.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(txtResult);
        getContentPane().add(scrollPane, BorderLayout.CENTER);

        // --------- ACTION: SEARCH ----------
        btnSearch.addActionListener(e -> searchStudent());
    }

    private void searchStudent() {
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
        Transaction tx = null;

        try (Session session = factory.openSession()) {
            tx = session.beginTransaction();

            Student student = session.get(Student.class, id);

            tx.commit();

            if (student != null) {
                // You can customize the format instead of using toString()
                txtResult.setText(formatStudentDetails(student));
            } else {
                txtResult.setText("");
                JOptionPane.showMessageDialog(this,
                        "No student found with ID: " + id,
                        "Not Found",
                        JOptionPane.INFORMATION_MESSAGE);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            if (tx != null) {
                tx.rollback();
            }
            JOptionPane.showMessageDialog(this,
                    "Error while fetching student: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private String formatStudentDetails(Student s) {
        // You can format nicely instead of raw toString()
        StringBuilder sb = new StringBuilder();
        sb.append("ID: ").append(s.getId()).append("\n");
        sb.append("Name: ").append(s.getName()).append("\n");
        sb.append("Phone No: ").append(s.getPhoneNo()).append("\n");
        sb.append("Email: ").append(s.getEmail()).append("\n");
        sb.append("CGPA: ").append(s.getCgpa()).append("\n");
        sb.append("Year of Passing: ").append(s.getYop()).append("\n");
        sb.append("Graduated: ").append(s.isGraduated()).append("\n");
        sb.append("Gender: ").append(s.getGender()).append("\n");
        return sb.toString();
    }
}
