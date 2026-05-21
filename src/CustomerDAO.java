import java.sql.*;

public class CustomerDAO {

    public static void addCustomer(String name) {
        try {
            Connection conn = DBConnection.connect();
            PreparedStatement ps = conn.prepareStatement("INSERT INTO customers (name) VALUES (?)");
            ps.setString(1, name);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}