import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ShowUsers {
    public static void showUsers() {
        String sql = "SELECT * FROM User";

        try (Connection conn = Database.connect();
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql)) {
            System.out.println("All Users: UserId - Age - Gender - Name");

            while (rs.next()) {
                int id = rs.getInt("userId");
                int age = rs.getInt("age");
                String gender = rs.getString("gender");
                String name = rs.getString("Name");

                System.out.println(id + " - " + age + " - " + gender + " - " + name);

            }
        }
        catch (SQLException e) {
            System.out.println("Error from getting users: " + e.getMessage());
        }

    }
}
