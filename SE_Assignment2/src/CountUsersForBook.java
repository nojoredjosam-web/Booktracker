import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class CountUsersForBook {

    public static void countUsersForBook(Scanner scanner) {
        System.out.println("Count Users who red a specific book");

        System.out.println("Enter book name: ");
        String bookName = scanner.nextLine();

        String sql = "SELECT COUNT(DISTINCT userId) AS total FROM ReadingHabit WHERE book = ?";

        try (Connection conn = Database.connect();
        PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, bookName);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                int total = rs.getInt("total");

                System.out.println("Total users who read " + bookName + ": " + total);
            }


        }
        catch (SQLException e) {
            System.out.println("Error counting: " + e.getMessage());
        }
    }
}
