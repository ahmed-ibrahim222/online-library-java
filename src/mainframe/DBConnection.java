package mainframe;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    public static Connection connect() throws SQLException {
        String url = System.getenv("BOOKSTORE_DB_URL");
        String user = System.getenv("BOOKSTORE_DB_USER");
        String password = System.getenv("BOOKSTORE_DB_PASSWORD");

        if (url == null || user == null || password == null) {
            throw new SQLException("Set BOOKSTORE_DB_URL, BOOKSTORE_DB_USER and BOOKSTORE_DB_PASSWORD before running.");
        }
        return DriverManager.getConnection(url, user, password);
    }
}
