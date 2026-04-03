import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class ChangeBookTitle {
    public static void changeBookTitle(Scanner scanner) {


        System.out.print("Enter current title: ");
        String oldTitle = scanner.nextLine();

        System.out.print("Enter new Title: ");
        String newTitle = scanner.nextLine();

        String sql = "UPDATE ReadingHabit SET book = ? WHERE book = ?";

        try (Connection conn = Database.connect();
        PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, newTitle);
            pstmt.setString(2, oldTitle);

            int rowsUpdated = pstmt.executeUpdate();

            if (rowsUpdated > 0) {
                System.out.println("Book Title Updated Succesfully");
            }
            else {
                System.out.println("No name found with that book name");
            }
            }
        catch (SQLException e) {
            System.out.println("Error changing title: " + e.getMessage());
        }

    }
}
