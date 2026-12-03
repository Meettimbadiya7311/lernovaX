import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

class DBConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3306/learnovax_db";

    private static final String USER = "root";

    private static final String PASS = "root9336";
    //         ↑ change this to YOUR MySQL password

    public static Connection getConnection()
            throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}