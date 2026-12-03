import java.sql.*;
class Login {

    public static boolean login(User[] users, int count,
                                User[] currentUser) {
        System.out.print("Enter Username: ");
        String u = InputValidator.getValidatedString().trim();
        System.out.print("Enter Password: ");
        String p = InputValidator.getValidatedString().trim();

        String sql = "SELECT * FROM users WHERE username=? AND password=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, u);
            ps.setString(2, p);
            java.sql.ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                User found = new User();
                found.setUsername(rs.getString("username"));
                found.setPassword(rs.getString("password"));
                found.setLevel(rs.getString("level"));
                found.setStream(rs.getString("stream"));
                found.setExam(rs.getString("exam"));
                found.setInstitute(rs.getString("institute"));
                found.setCity(rs.getString("city"));
                found.addXp(rs.getInt("xp")); // restore saved XP
                currentUser[0] = found;
                return true;
            }
        } catch (SQLException e) {
            System.out.println("DB Error: " + e.getMessage());
        }
        return false;
    }
}
