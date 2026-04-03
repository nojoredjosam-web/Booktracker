import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class DeleteReadingHabit {

    public static void deleteHabit(Scanner scanner) {
        System.out.println("Delete Reading Habit");

        System.out.println("Enter the HabitId you want to Delete: ");
        int habitId = scanner.nextInt();
        scanner.nextLine();

        String sql = "DELETE FROM ReadingHabit WHERE habitId = ?";

        try (Connection conn = Database.connect();
        PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, habitId);
            int rowsDeleted = pstmt.executeUpdate();

            if (rowsDeleted > 0) {
                System.out.println("Reading Habit Deleted");

            }
            else {
                System.out.println("No reading habit found with that id " + habitId);
            }
        }
        catch (SQLException e) {
            System.out.println("Error Deleting Habit: " + e.getMessage());
        }
    }
}
