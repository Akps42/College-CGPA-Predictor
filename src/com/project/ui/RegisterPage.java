package com.project.ui;

import com.project.db.DBConnection;

import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class RegisterPage extends JFrame {

    JTextField nameField, rollField, emailField;
    JPasswordField passField;

    public RegisterPage() {

        setTitle("Register");
        setSize(400, 400);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(50, 50, 100, 30);
        add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(150, 50, 150, 30);
        add(nameField);

        JLabel rollLabel = new JLabel("Roll No:");
        rollLabel.setBounds(50, 100, 100, 30);
        add(rollLabel);

        rollField = new JTextField();
        rollField.setBounds(150, 100, 150, 30);
        add(rollField);

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(50, 150, 100, 30);
        add(emailLabel);

        emailField = new JTextField();
        emailField.setBounds(150, 150, 150, 30);
        add(emailField);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(50, 200, 100, 30);
        add(passLabel);

        passField = new JPasswordField();
        passField.setBounds(150, 200, 150, 30);
        add(passField);

        JButton registerBtn = new JButton("Register");
        registerBtn.setBounds(120, 260, 120, 40);
        add(registerBtn);

        registerBtn.addActionListener(e -> registerUser());

        setVisible(true);
    }

    void registerUser() {
        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO students(name, rollno, email, password) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, nameField.getText());
            ps.setString(2, rollField.getText());
            ps.setString(3, emailField.getText());
            ps.setString(4, new String(passField.getPassword()));

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Registration Successful");

            dispose();
            new LoginPage();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}