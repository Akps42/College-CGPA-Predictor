import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class InvoiceHistory {

    public InvoiceHistory() {

        JFrame frame = new JFrame("Invoice History");
        frame.setSize(700, 400);

        String[] cols = {"ID", "Customer Name", "Total"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);

        JTable table = new JTable(model);
        frame.add(new JScrollPane(table));

        try {
            Connection conn = DBConnection.connect();

            ResultSet rs = conn.createStatement().executeQuery(
                    "SELECT invoices.id, customers.name, invoices.total " +
                            "FROM invoices JOIN customers ON invoices.customer_id = customers.id"
            );

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getDouble(3)
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        // CLICK TO VIEW ITEMS
        table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {

                int row = table.getSelectedRow();
                int invoiceId = (int) model.getValueAt(row, 0);

                try {
                    Connection conn = DBConnection.connect();

                    ResultSet rs = conn.createStatement().executeQuery(
                            "SELECT * FROM invoice_items WHERE invoice_id = " + invoiceId
                    );

                    String details = "Items:\n";

                    while (rs.next()) {
                        details += rs.getString("product") + " | Qty: " +
                                rs.getInt("qty") + " | Price: " +
                                rs.getDouble("price") + "\n";
                    }

                    JOptionPane.showMessageDialog(frame, details);

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });

        frame.setVisible(true);
    }
}