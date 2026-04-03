import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class MeanUserAge {

    public static void showMeanAge() {

        System.out.println("Mean Age of All Users");
        String sql = "SELECT AVG(age) AS mean_age FROM User";

        try (Connection conn = Database.connect();
        PreparedStatement pstmt = conn.prepareStatement(sql);
        ResultSet rs = pstmt.executeQuery()) {

            if (rs.next()) {
                double meanAge = rs.getDouble("mean_age");

                if (rs.wasNull()) {
                    System.out.println("No Users found");
                }
                else {
                    System.out.println("Mean age of users: " + meanAge);
                }
            }
        }
        catch (SQLException e) {
            System.out.println("Error calculating: " + e.getMessage());
        }
    }
}
