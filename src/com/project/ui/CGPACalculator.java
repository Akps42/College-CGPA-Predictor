package com.project.ui;

import com.project.db.DBConnection;

import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class CGPACalculator extends JFrame {

    JTextArea resultArea;

    public CGPACalculator() {

        setTitle("CGPA Calculator");
        setSize(400, 400);
        setLocationRelativeTo(null);
        setLayout(null);

        JButton calcBtn = new JButton("Calculate CGPA");
        calcBtn.setBounds(100, 50, 180, 40);
        add(calcBtn);

        JButton backBtn = new JButton("Back");
        backBtn.setBounds(10, 10, 80, 30);
        add(backBtn);

        backBtn.addActionListener(e -> {
            dispose();
            new Dashboard();
        });

        resultArea = new JTextArea();
        resultArea.setBounds(50, 120, 300, 200);
        add(resultArea);

        calcBtn.addActionListener(e -> calculateCGPA());

        setVisible(true);
    }

    void calculateCGPA() {

        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT credits, gradepoint FROM marks";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();



            int totalCredits = 0;
            int totalPoints = 0;

            while (rs.next()) {
                int credits = rs.getInt("credits");
                int gp = rs.getInt("gradepoint");

                totalCredits += credits;
                totalPoints += credits * gp;
            }

            double cgpa = (double) totalPoints / totalCredits;

            resultArea.setText(
                    "Total Credits: " + totalCredits +
                            "\nTotal Points: " + totalPoints +
                            "\nCGPA: " + String.format("%.2f", cgpa)
            );

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}