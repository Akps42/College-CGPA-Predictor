import java.sql.*;

public class CreateItemsTable {
    public static void main(String[] args) {
        try {
            Connection conn = DBConnection.connect();
            Statement stmt = conn.createStatement();

            stmt.execute("CREATE TABLE IF NOT EXISTS invoice_items (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "invoice_id INTEGER," +
                    "product TEXT," +
                    "qty INTEGER," +
                    "price REAL" +
                    ")");

            System.out.println("invoice_items table created!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}