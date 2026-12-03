class Dashboard {

    public static void show(User user) {

        System.out.println("🎉 Welcome " + user.getUsername() + "!");

        // Print dashboard ONLY ONCE at start
        printDashboard(user);

        while (true) {
            System.out.println();
            System.out.println("=========== MAIN MENU============");
            System.out.println();
            System.out.println("📘 1. Quiz");
            System.out.println("🎥 2. Learning");
            System.out.println("🖨️ 3. Print Dashboard");
            System.out.println("🚪 4. Logout");
            System.out.println("=================================");
            System.out.print("Enter your choice: ");

            int choice = InputValidator.getValidatedChoice(1, 4);

            if (choice == 1) {
                Quiz.startQuiz(user);
            }
            else if (choice == 2) {
                Learning.showLearning(user);
            }
            else if (choice == 3) {
                printDashboard(user);
            }
            else {
                System.out.println("Logged out successfully.");

            }
        }
    }

    // Print dashboard details
    private static void printDashboard(User user) {

        System.out.println("\n========= STUDENT DASHBOARD =========");
        System.out.println(" Username     : " + user.getUsername());
        System.out.println(" Class/Level  : " + user.getLevel());
        System.out.println(" Stream       : " + user.getStream());
        System.out.println(" Exam         : " + user.getExam());
        System.out.println(" Institute    : " + user.getInstitute());
        System.out.println(" City         : " + user.getCity());
        System.out.println(" XP Points    : " + user.getXp());
        System.out.print("XP Progress: ");
        for (int i = 0; i < user.getXp() / 10; i++) {
            System.out.print("█");
        }
        System.out.println(" (" + user.getXp() + " XP)");

        System.out.println("====================================\n");
    }
}

