import java.sql.Connection;
import java.sql.Statement;

public class CustomMain {
    public static void main(String[] args) {
        try {
            Connection conn = DBConnection.connect();
            Statement stmt = conn.createStatement();

            stmt.execute("INSERT INTO products (name, price) VALUES ('Pen', 10)");
            stmt.execute("INSERT INTO products (name, price) VALUES ('Book', 50)");
            stmt.execute("INSERT INTO products (name, price) VALUES ('Laptop', 50000)");

            System.out.println("Products inserted!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}