package snippet;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL  = "jdbc:mysql://localhost:3306/week9_labwork_sadaf";
    private static final String USER = "root";   // change if your MySQL user is different
    private static final String PASSWORD = "sadaf";   // put password here if MySQL has one

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
