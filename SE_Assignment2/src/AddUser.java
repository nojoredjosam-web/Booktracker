import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class AddUser {
    public static void addUser(Scanner scanner) {
       System.out.println("Add New User");

       System.out.print("Enter name: ");
       String name = scanner.nextLine();

       System.out.print("Enter age: ");
       int age = scanner.nextInt();
       scanner.nextLine();

        System.out.print("Enter gender: ");
        String gender = scanner.nextLine();

        String sql = "INSERT INTO User (age, gender, name) VALUES (?, ?, ?)";

        try (Connection conn = Database.connect();
        PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, age);
            pstmt.setString(2, gender);
            pstmt.setString(3, name);

            pstmt.executeUpdate();

            System.out.println("User Added Succes");

        }
        catch (SQLException e) {
            System.out.println("Error Adding User: " + e.getMessage());
        }
    }

}
