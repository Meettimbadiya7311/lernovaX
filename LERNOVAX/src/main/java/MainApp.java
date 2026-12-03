import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        User[] users = new User[100];
        int userCount = 0;
        User[] currentUser = new User[1];
        while (true) {
            System.out.println("======================================================");
            System.out.println("🧠 LearnovaX – INTELLIGENT DIGITAL LEARNING COMPANION");
            System.out.println("======================================================");
            System.out.println("\n1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");

            int choice = InputValidator.getValidatedChoice( 1, 3);

            if (choice == 1) {
                User newUser = Registration.register( users, userCount);

                if (newUser != null) {
                    users[userCount++] = newUser;
                }
            }
            else if (choice == 2) {
                 if (Login.login( users, userCount, currentUser)) {
                    Dashboard.show(currentUser[0]);
                    break;
                } else {
                    System.out.println("Invalid Credentials!");
                }
            }
            else {
                System.out.println("Thank you for using Digital Learning Companion!");
                System.out.println("Keep Learning 📖 Keep Growing 🚀");

                break;
            }
        }
        sc.close();
    }
}
