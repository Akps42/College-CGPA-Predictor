package com.project.ui;

import com.project.db.DBConnection;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class AddMarksPage extends JFrame {

    JTextField semField, subjectField, creditsField, gradeField;
    JButton saveBtn;

    public AddMarksPage() {

        setTitle("Add Marks");
        setSize(400, 400);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel semLabel = new JLabel("Semester:");
        semLabel.setBounds(50, 30, 100, 30);
        add(semLabel);

        semField = new JTextField();
        semField.setBounds(150, 30, 150, 30);
        add(semField);

        JLabel subLabel = new JLabel("Subject:");
        subLabel.setBounds(50, 80, 100, 30);
        add(subLabel);

        JButton backBtn = new JButton("Back");
        backBtn.setBounds(10, 10, 80, 30);
        add(backBtn);

        backBtn.addActionListener(e -> {
            dispose();
            new Dashboard();
        });

        subjectField = new JTextField();
        subjectField.setBounds(150, 80, 150, 30);
        add(subjectField);

        JLabel creditLabel = new JLabel("Credits:");
        creditLabel.setBounds(50, 130, 100, 30);
        add(creditLabel);

        creditsField = new JTextField();
        creditsField.setBounds(150, 130, 150, 30);
        add(creditsField);

        JLabel gradeLabel = new JLabel("Grade Point:");
        gradeLabel.setBounds(50, 180, 100, 30);
        add(gradeLabel);

        gradeField = new JTextField();
        gradeField.setBounds(150, 180, 150, 30);
        add(gradeField);

        saveBtn = new JButton("Save");
        saveBtn.setBounds(130, 250, 120, 40);
        add(saveBtn);

        saveBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                saveMarks();
            }
        });

        setVisible(true);
    }

    void saveMarks() {
        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO marks(student_id, semester, subject, credits, gradepoint) VALUES(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, 1); // TEMP: fixed student ID
            ps.setInt(2, Integer.parseInt(semField.getText()));
            ps.setString(3, subjectField.getText());
            ps.setInt(4, Integer.parseInt(creditsField.getText()));
            ps.setInt(5, Integer.parseInt(gradeField.getText()));

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Marks Saved");

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}