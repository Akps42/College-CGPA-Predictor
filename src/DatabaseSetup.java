import java.sql.Connection;
import java.sql.Statement;

public class DatabaseSetup {
    public static void main(String[] args) {
        try {
            Connection conn = DBConnection.connect();
            Statement stmt = conn.createStatement();

            stmt.execute("CREATE TABLE IF NOT EXISTS customers (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "name TEXT," +
                    "phone TEXT," +
                    "email TEXT)");

            stmt.execute("CREATE TABLE IF NOT EXISTS products (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "name TEXT," +
                    "price REAL)");

            stmt.execute("CREATE TABLE IF NOT EXISTS invoices (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "customer_id INTEGER," +
                    "date TEXT," +
                    "total REAL)");

            stmt.execute("CREATE TABLE IF NOT EXISTS invoice_items (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "invoice_id INTEGER," +
                    "product_id INTEGER," +
                    "quantity INTEGER," +
                    "price REAL)");

            System.out.println("Tables created!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}