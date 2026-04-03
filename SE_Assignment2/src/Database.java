import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {
    public static Connection connect() {
        String url = "jdbc:sqlite:bookassignment.db";
        Connection conn = null;

        try {
            conn = DriverManager.getConnection(url);
            System.out.println("COnnected to database!");
        }
        catch(SQLException e) {
        System.out.println("Connection failed: " + e.getMessage());
        }
        return conn;
    }
}