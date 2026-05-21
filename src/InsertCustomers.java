import java.sql.*;

public class InsertCustomers {
    public static void main(String[] args) {
        try {
            Connection conn = DBConnection.connect();
            Statement stmt = conn.createStatement();

            stmt.execute("INSERT INTO customers (name) VALUES ('Rahul')");
            stmt.execute("INSERT INTO customers (name) VALUES ('Priya')");
            stmt.execute("INSERT INTO customers (name) VALUES ('Amit')");

            System.out.println("Customers added!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}