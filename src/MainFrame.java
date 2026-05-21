import javax.swing.*;

public class MainFrame {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Invoicely Desk");
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JButton btn = new JButton("Create Invoice");
        btn.setBounds(200, 150, 200, 40);

        JButton btnView = new JButton("View Invoices");
        btnView.setBounds(200, 220, 200, 40);
        frame.add(btnView);

        btnView.addActionListener(e -> {
            new InvoiceHistory();
        });

        btn.addActionListener(e -> {
            frame.dispose();   // closes main window
            new InvoiceUI();
        });

        frame.setLayout(null);
        frame.add(btn);

        frame.setVisible(true);


    }
}