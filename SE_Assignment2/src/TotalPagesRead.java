import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class TotalPagesRead {

    public static void showTotalPagesRead() {

        System.out.println("Total Pages Read by All USers COmbined");

        String sql = "SELECT SUM(pagesRead) AS total_pages FROM ReadingHabit";

        try (Connection conn = Database.connect();
        PreparedStatement pstmt = conn.prepareStatement(sql);
        ResultSet rs = pstmt.executeQuery()) {

            if (rs.next()) {
                int totalPages = rs.getInt("total_pages");

                if (rs.wasNull()) {
                    System.out.println("No reading data found");

                }
                else {
                    System.out.println("Total pages read by all users: " + totalPages);

                }
            }

        }
        catch (SQLException e) {
            System.out.println("Error calculating: " + e.getMessage());
        }
    }
}
