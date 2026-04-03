import javax.xml.transform.Result;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class ShowReadingHabitsForUser {

    public static void showHabitsForUser(Scanner scanner) {

            System.out.println("Show Reading Habits for a User");
            System.out.print("Enter user ID: ");
            int userId = scanner.nextInt();
            scanner.nextLine();

            String sql = "SELECT * FROM ReadingHabit WHERE userId = ?";

            try (Connection conn = Database.connect();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {

                pstmt.setInt(1, userId);
                ResultSet rs = pstmt.executeQuery();

                System.out.println("Reading habits of user " + userId + "HabitID - Book - PagesRead");

                boolean found = false;

                while (rs.next()) {
                    found = true;
                    int habitId = rs.getInt("habitId");
                    String book = rs.getString("book");
                    int pagesRead = rs.getInt("pagesRead");

                System.out.println(habitId + " - " + book + " - " + pagesRead);
                }
                if (!found) {
                    System.out.println("No Habits Found");
                }
            } catch (SQLException e) {
            System.out.println("Error Getting Reading Habits: " + e.getMessage());
        }
    }
}
