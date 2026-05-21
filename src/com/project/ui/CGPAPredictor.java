package com.project.ui;

import javax.swing.*;

public class CGPAPredictor extends JFrame {

    JTextField currentCgpa, completedSem, targetCgpa, totalSem;
    JTextArea result;

    public CGPAPredictor() {

        setTitle("CGPA Predictor");
        setSize(450, 550);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel l1 = new JLabel("Current CGPA:");
        l1.setBounds(50, 50, 150, 30);
        add(l1);

        currentCgpa = new JTextField();
        currentCgpa.setBounds(200, 50, 150, 30);
        add(currentCgpa);

        JLabel l2 = new JLabel("Completed Sem:");
        l2.setBounds(50, 100, 150, 30);
        add(l2);

        completedSem = new JTextField();
        completedSem.setBounds(200, 100, 150, 30);
        add(completedSem);

        JLabel l3 = new JLabel("Target CGPA:");
        l3.setBounds(50, 150, 150, 30);
        add(l3);

        targetCgpa = new JTextField();
        targetCgpa.setBounds(200, 150, 150, 30);
        add(targetCgpa);

        JLabel l4 = new JLabel("Total Sem:");
        l4.setBounds(50, 200, 150, 30);
        add(l4);

        totalSem = new JTextField();
        totalSem.setBounds(200, 200, 150, 30);
        add(totalSem);

        JButton calc = new JButton("Predict");
        calc.setBounds(150, 260, 120, 40);
        add(calc);

        result = new JTextArea();
        result.setEditable(false);
        result.setLineWrap(true);
        result.setWrapStyleWord(true);

// IMPORTANT: Scroll pane fix
        JScrollPane scrollPane = new JScrollPane(result);
        scrollPane.setBounds(50, 320, 350, 130);
        add(scrollPane);

        calc.addActionListener(e -> predict());

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setVisible(true);
    }

    void predict() {

        try {
            double current = Double.parseDouble(currentCgpa.getText());
            int done = Integer.parseInt(completedSem.getText());
            double target = Double.parseDouble(targetCgpa.getText());
            int total = Integer.parseInt(totalSem.getText());

            int remaining = total - done;

            if (remaining <= 0) {
                result.setText("Invalid input: No remaining semesters.");
                return;
            }

            // REQUIRED SGPA FORMULA
            double required = (target * total - current * done) / remaining;

            StringBuilder output = new StringBuilder();

            output.append("Required SGPA per remaining semester: ")
                    .append(String.format("%.2f", required))
                    .append("\n\n");

            // CASE 1: NORMAL ACHIEVABLE
            if (required <= 10 && required >= 0) {

                output.append("STATUS: Target is achievable ✔\n");

                if (required >= 9) {
                    output.append("Performance needed: EXCELLENT (A+ grade range)\n");
                } else if (required >= 8) {
                    output.append("Performance needed: VERY GOOD (A grade range)\n");
                } else if (required >= 7) {
                    output.append("Performance needed: GOOD (B+ grade range)\n");
                } else {
                    output.append("Performance needed: MODERATE effort sufficient\n");
                }

            }
            // CASE 2: NOT ACHIEVABLE
            else {

                output.append("STATUS: Target NOT realistically achievable ❌\n\n");

                double maxCgpa = (current * done + 10 * remaining) / total;

                output.append("MAX POSSIBLE CGPA = ")
                        .append(String.format("%.2f", maxCgpa))
                        .append("\n\n");

                output.append("To achieve maximum CGPA (10 SGPA in remaining semesters):\n");
                output.append("- You must score FULL Grade Points (10) in all subjects\n");
                output.append("- Equivalent to: O / A+ grade consistently\n\n");

                output.append("Advice: Set a realistic target (e.g. ")
                        .append(String.format("%.2f", maxCgpa))
                        .append(")");
            }

            result.setText(output.toString());

        } catch (Exception e) {
            result.setText("Invalid input! Please enter correct numbers.");
        }
    }
}