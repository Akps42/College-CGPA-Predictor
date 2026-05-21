import java.sql.*;

public class ProductDAO {

    public static double getPrice(String name) {
        double price = 0;
        try {
            Connection conn = DBConnection.connect();
            PreparedStatement ps = conn.prepareStatement("SELECT price FROM products WHERE name=?");
            ps.setString(1, name);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                price = rs.getDouble("price");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return price;
    }
}