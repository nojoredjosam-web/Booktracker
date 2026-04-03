import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Book Assignment Menu");
            System.out.println("1. Show all Users");
            System.out.println("2. Show all Books");
            System.out.println("3. Add User");
            System.out.println("4. Show Reading Habits");
            System.out.println("5. Change Book Title");
            System.out.println("6. Delete Row from ReadingHabits");
            System.out.println("7. Mean age of Users");
            System.out.println("8. Number of Users that Read a Specific Book");
            System.out.println("9. Total Number of Pages Read of All Users");
            System.out.println("10. All Users that Read more than 1 Book");
            System.out.println("11. Stop");
            System.out.println("Make a Choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> ShowUsers.showUsers();
                case 2 -> ShowBooks.showBooks();
                case 3 -> AddUser.addUser(scanner);
                case 4 -> ShowReadingHabitsForUser.showHabitsForUser(scanner);
                case 5 -> ChangeBookTitle.changeBookTitle(scanner);
                case 6 -> DeleteReadingHabit.deleteHabit(scanner);
                case 7 -> MeanUserAge.showMeanAge();
                case 8 -> CountUsersForBook.countUsersForBook(scanner);
                case 9 -> TotalPagesRead.showTotalPagesRead();
                case 10 -> UsersWithMultipleBooks.countUsersWithMultipleBooks();
                case 11 -> {
                    System.out.println("Closing Program");
                    System.exit(0);
                }
                default -> System.out.println("Error try again");
            }
        }
    }

    public static void showUsers() {
        System.out.println("Users are being shown here ...");

    }

    public static void showBooks() {
        System.out.println("Books are being shown here ...");
    }

    public static void addBook(Scanner scanner) {
        System.out.println("Add Books ...");
    }

    public static void showHabits() {
        System.out.println("Habits are shown here ...");
    }
}

