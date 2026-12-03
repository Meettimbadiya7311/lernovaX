import java.sql.*;
class Quiz {

    public static void startQuiz(User user ) {

        System.out.println("\n================ QUIZ ================");
        System.out.println("Exam Type: " + user.getExam());

        int correctOption = 0;

        // JEE Question
        if (user.getExam().equals("JEE")) {
            System.out.println("JEE Question:");
            System.out.println("Which subject is most important for JEE?");
            System.out.println("1) Physics");
            System.out.println("2) History");
            System.out.println("=====================================");

            correctOption = 1;
        }

        // NEET Question
        else if (user.getExam().equals("NEET")) {

            System.out.println("NEET Question:");
            System.out.println("Which subject is most important for NEET?");
            System.out.println("1) Biology");
            System.out.println("2) Geography");
            System.out.println("=====================================");

            correctOption = 1;
        }

        // Boards Question (Science / Commerce / Arts)
        else if (user.getExam().equals("Boards")) {

            System.out.println("Boards Question:");
            System.out.println("Which exam is conducted by school board?");
            System.out.println("1) Board Exam");
            System.out.println("2) UPSC");
            System.out.println("=====================================");

            correctOption = 1;
        }

        // GPSC / Government Exam Question
        else if (user.getExam().equals("GPSC")) {

            System.out.println("GPSC Question:");
            System.out.println("GPSC exam is conducted by?");
            System.out.println("1) Gujarat Government");
            System.out.println("2) Private Institute");
            System.out.println("=====================================");

            correctOption = 1;
        }

        // University Question
        else {

            System.out.println("University Question:");
            System.out.println("Which degree is awarded by university?");
            System.out.println("1) Bachelor Degree");
            System.out.println("2) Driving License");
            System.out.println("=====================================");

            correctOption = 1;
        }

        // Take answer with validation
        int answer = InputValidator.getValidatedChoice( 1, 2);

        // Check answer
        if(answer == correctOption) {
            user.addXp(10);
            System.out.println("Correct Answer! XP +10");
            String sql = "UPDATE users SET xp=? WHERE username=?";
            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, user.getXp());
                ps.setString(2, user.getUsername());
                ps.executeUpdate();
            } catch (SQLException e) {
                System.out.println("XP save failed: " + e.getMessage());
            }
        } else {
            System.out.println("Wrong Answer!");
        }
    }
}
