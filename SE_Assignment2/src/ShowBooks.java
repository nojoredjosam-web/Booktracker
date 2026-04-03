import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ShowBooks {
    public static void showBooks() {
        String sql = "SELECT * FROM ReadingHabit";

        try (Connection conn = Database.connect();
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql)) {
            System.out.println("All Books");

            while (rs.next()) {
                String books = rs.getString("book");

                System.out.println(books);

            }

        }
        catch (SQLException e) {
            System.out.println("Error with getting Books: " + e.getMessage());
        }
    }
}
