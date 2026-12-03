import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

class Registration {

    public static User register(User[] users, int userCount) {

        System.out.print("Enter Username: ");
        String username = InputValidator.getValidatedString();

        for (int i = 0; i < userCount; i++) {
            if (users[i].getUsername().equals(username)) {
                System.out.println("Username already exists!");
                System.out.println("Please login or choose a different username.\n");
                return null;
            }
        }

        User user = new User();
        user.setUsername(username);

        System.out.print("Enter Password: ");
        user.setPassword(InputValidator.getValidatedString());

        System.out.println("Select Level:");
        System.out.println("1. Class 11");
        System.out.println("2. Class 12");
        System.out.println("3. University");

        int levelChoice = InputValidator.getValidatedChoice(1, 3);

        if (levelChoice == 1) user.setLevel("11");
        else if (levelChoice == 2) user.setLevel("12");
        else user.setLevel("University");

        if (!user.getLevel().equals("University")) {

            System.out.println("Select Stream:");
            System.out.println("1. Science");
            System.out.println("2. Commerce");
            System.out.println("3. Arts");

            int streamChoice = InputValidator.getValidatedChoice(1, 3);

            if (streamChoice == 1) {
                user.setStream("Science");

                System.out.println("Select Exam:");
                System.out.println("1. JEE");
                System.out.println("2. NEET");
                System.out.println("3. Boards");

                int examChoice = InputValidator.getValidatedChoice(1, 3);

                if (examChoice == 1) user.setExam("JEE");
                else if (examChoice == 2) user.setExam("NEET");
                else user.setExam("Boards");

            } else {
                user.setStream(streamChoice == 2 ? "Commerce" : "Arts");
                user.setExam("Boards");
            }

        } else {
            user.setStream("University");
            user.setExam("University Exams");
        }

        System.out.print("Enter Institute Name: ");
        user.setInstitute(InputValidator.getValidatedString());

        System.out.print("Enter City: ");
        user.setCity(InputValidator.getValidatedString());

        String sql = "INSERT INTO users (username, password, level, " +
                "stream, exam, institute, city, xp) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, 0)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword());
            ps.setString(3, user.getLevel());
            ps.setString(4, user.getStream());
            ps.setString(5, user.getExam());
            ps.setString(6, user.getInstitute());
            ps.setString(7, user.getCity());
            ps.executeUpdate();
            System.out.println("✔ Registration Successful!\n");
        } catch (SQLException e) {
            System.out.println("DB Error: " + e.getMessage());
            return null;
        }
        return user;
    }
}