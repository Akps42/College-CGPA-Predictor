import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    public static Connection connect() {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection("jdbc:sqlite:invoicely.db");
            System.out.println("Connected to DB!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return conn;
    }
}