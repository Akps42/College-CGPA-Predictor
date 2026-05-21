import javax.swing.*;
import java.awt.*;
import java.sql.*;
public static void main(String[] args) {

    JFrame frame = new JFrame("Create Invoice");

    JComboBox<String> customerBox = new JComboBox<>();

    // load customers
    try {
        Connection conn = DBConnection.connect();
        ResultSet rs = conn.createStatement().executeQuery("SELECT name FROM customers");

        while (rs.next()) {
            customerBox.addItem(rs.getString("name"));
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

}