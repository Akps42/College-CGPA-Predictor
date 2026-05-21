package com.project.ui;

import javax.swing.*;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Dashboard extends JFrame {

    JButton addMarksBtn, cgpaBtn, predictorBtn, logoutBtn;

    public Dashboard() {

        setTitle("CGPA Dashboard");
        setSize(500, 400);
        setLocationRelativeTo(null); // CENTER
        setLayout(null);

        getContentPane().setBackground(new Color(25, 25, 25)); // DARK THEME

        Font font = new Font("Segoe UI", Font.BOLD, 14);

        addMarksBtn = new JButton("Add Marks");
        cgpaBtn = new JButton("Calculate CGPA");
        predictorBtn = new JButton("Predict CGPA");
        logoutBtn = new JButton("Logout");

        JButton[] buttons = {addMarksBtn, cgpaBtn, predictorBtn, logoutBtn};

        int y = 50;

        for (JButton b : buttons) {
            b.setBounds(150, y, 200, 40);
            b.setFont(font);
            b.setBackground(new Color(0, 120, 215));
            b.setForeground(Color.WHITE);
            add(b);
            y += 60;
        }

        addMarksBtn.addActionListener(e -> new AddMarksPage());
        cgpaBtn.addActionListener(e -> new CGPACalculator());
        predictorBtn.addActionListener(e -> new CGPAPredictor());
        logoutBtn.addActionListener(e -> {
            dispose();
            new LoginPage();
        });

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
}