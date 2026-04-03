import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsersWithMultipleBooks {

    public static void countUsersWithMultipleBooks() {

        System.out.println("Users Who Read More Than 1 Book");

        String sql =
                "SELECT COUNT(*) AS total FROM (SELECT userId FROM ReadingHabit GROUP BY userID HAVING COUNT(book))";

        try (Connection conn = Database.connect();
        PreparedStatement pstmt = conn.prepareStatement(sql);
        ResultSet rs = pstmt.executeQuery()) {

            if (rs.next()) {
                int total = rs.getInt("total");
                System.out.println("Total Users who read more than 1 book: " + total);

            }
        }
        catch (SQLException e) {
            System.out.println("Error Calculating: " + e.getMessage());
        }
    }
}
