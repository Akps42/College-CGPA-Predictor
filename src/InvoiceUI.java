import java.sql.*;
import java.util.HashMap;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class InvoiceUI {

    public InvoiceUI() {

        JFrame frame = new JFrame("Create Invoice");
        frame.setSize(700, 500);
        frame.setLayout(null);

        // Product
        JLabel lblProduct = new JLabel("Product:");
        lblProduct.setBounds(50, 50, 100, 30);

        JTextField txtProduct = new JTextField();
        txtProduct.setBounds(150, 50, 150, 30);

        JLabel lblQty = new JLabel("Quantity:");
        lblQty.setBounds(320, 50, 100, 30);

        JTextField txtQty = new JTextField();
        txtQty.setBounds(400, 50, 100, 30);

        JButton btnAdd = new JButton("Add");
        btnAdd.setBounds(520, 50, 80, 30);

        // Customer
        JLabel lblCustomer = new JLabel("Customer:");
        lblCustomer.setBounds(50, 10, 100, 30);

        JComboBox<String> customerBox = new JComboBox<>();
        customerBox.setBounds(150, 10, 200, 30);

        HashMap<String, Integer> customerMap = new HashMap<>();

        try {
            Connection conn = DBConnection.connect();
            ResultSet rs = conn.createStatement().executeQuery("SELECT * FROM customers");

            while (rs.next()) {
                String name = rs.getString("name");
                int id = rs.getInt("id");

                customerBox.addItem(name);
                customerMap.put(name, id);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        // Table
        String[] cols = {"Product", "Qty", "Price", "Total"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);

        JTable table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(50, 100, 550, 200);

        // Total
        JLabel lblTotal = new JLabel("Total: 0");
        lblTotal.setBounds(50, 320, 200, 30);

        // Buttons
        JButton btnSave = new JButton("Save Invoice");
        btnSave.setBounds(250, 360, 150, 40);

        JButton btnBack = new JButton("Back");
        btnBack.setBounds(50, 360, 100, 30);

        // ADD ITEM
        btnAdd.addActionListener(e -> {
            try {
                String product = txtProduct.getText();
                int qty = Integer.parseInt(txtQty.getText());

                double price = ProductDAO.getPrice(product);
                double total = qty * price;

                model.addRow(new Object[]{product, qty, price, total});

                double grandTotal = 0;
                for (int i = 0; i < model.getRowCount(); i++) {
                    grandTotal += (double) model.getValueAt(i, 3);
                }

                lblTotal.setText("Total: " + grandTotal);

                txtProduct.setText("");
                txtQty.setText("");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Invalid input!");
            }
        });

        // SAVE INVOICE + ITEMS
        btnSave.addActionListener(e -> {
            try {
                Connection conn = DBConnection.connect();

                String selectedCustomer = (String) customerBox.getSelectedItem();
                int customerId = customerMap.get(selectedCustomer);

                double total = Double.parseDouble(lblTotal.getText().replace("Total: ", ""));

                String query = "INSERT INTO invoices (customer_id, total) VALUES (?, ?)";
                PreparedStatement ps = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);

                ps.setInt(1, customerId);
                ps.setDouble(2, total);
                ps.executeUpdate();

                ResultSet rs = ps.getGeneratedKeys();
                int invoiceId = 0;
                if (rs.next()) {
                    invoiceId = rs.getInt(1);
                }

                // SAVE ITEMS
                for (int i = 0; i < model.getRowCount(); i++) {

                    String product = model.getValueAt(i, 0).toString();
                    int qty = Integer.parseInt(model.getValueAt(i, 1).toString());
                    double price = Double.parseDouble(model.getValueAt(i, 2).toString());

                    PreparedStatement psItem = conn.prepareStatement(
                            "INSERT INTO invoice_items (invoice_id, product, qty, price) VALUES (?, ?, ?, ?)"
                    );

                    psItem.setInt(1, invoiceId);
                    psItem.setString(2, product);
                    psItem.setInt(3, qty);
                    psItem.setDouble(4, price);

                    psItem.executeUpdate();
                }

                JOptionPane.showMessageDialog(frame, "Invoice Saved!");

                // RESET
                model.setRowCount(0);
                lblTotal.setText("Total: 0");

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        // BACK
        btnBack.addActionListener(e -> {
            frame.dispose();
            new MainFrame();
        });

        // Add components
        frame.add(lblCustomer);
        frame.add(customerBox);
        frame.add(lblProduct);
        frame.add(txtProduct);
        frame.add(lblQty);
        frame.add(txtQty);
        frame.add(btnAdd);
        frame.add(scroll);
        frame.add(lblTotal);
        frame.add(btnSave);
        frame.add(btnBack);

        frame.setVisible(true);
    }
}