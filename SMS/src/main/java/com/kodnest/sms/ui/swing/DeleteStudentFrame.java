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

public class DeleteStudentFrame extends JFrame {

    private JTextField txtId;
    private JButton btnDelete;
    private JTextArea txtInfo;

    public DeleteStudentFrame() {
        setTitle("Delete Student");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(450, 300);
        setLocationRelativeTo(null);

        getContentPane().setLayout(new BorderLayout(10, 10));

        // --------- TOP: ID + Delete Button ----------
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        getContentPane().add(topPanel, BorderLayout.NORTH);

        topPanel.add(new JLabel("Student ID:"));
        txtId = new JTextField(10);
        topPanel.add(txtId);

        btnDelete = new JButton("Delete");
        topPanel.add(btnDelete);

        // --------- CENTER: Info Area ----------
        txtInfo = new JTextArea();
        txtInfo.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(txtInfo);
        getContentPane().add(scrollPane, BorderLayout.CENTER);

        // --------- ACTION ----------
        btnDelete.addActionListener(e -> deleteStudent());
    }

    private void deleteStudent() {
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

            Student s = session.get(Student.class, id);

            if (s == null) {
                tx.commit();
                txtInfo.setText("");
                JOptionPane.showMessageDialog(this,
                        "No student found with ID: " + id,
                        "Not Found",
                        JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            // Show info before delete
            StringBuilder sb = new StringBuilder();
            sb.append("ID: ").append(s.getId()).append("\n");
            sb.append("Name: ").append(s.getName()).append("\n");
            sb.append("Phone No: ").append(s.getPhoneNo()).append("\n");
            sb.append("Email: ").append(s.getEmail()).append("\n");
            sb.append("CGPA: ").append(s.getCgpa()).append("\n");
            sb.append("Year of Passing: ").append(s.getYop()).append("\n");
            sb.append("Graduated: ").append(s.isGraduated()).append("\n");
            sb.append("Gender: ").append(s.getGender()).append("\n");

            txtInfo.setText(sb.toString());

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to delete this student?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {
                session.remove(s);
                tx.commit();
                JOptionPane.showMessageDialog(this,
                        "Student deleted successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);
                txtInfo.setText("");
            } else {
                tx.commit(); // no delete, just commit and exit
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            if (tx != null) {
                tx.rollback();
            }
            JOptionPane.showMessageDialog(this,
                    "Error while deleting student: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}
