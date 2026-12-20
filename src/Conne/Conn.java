


package Conne;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.PreparedStatement;

public class Conn {

    public Connection c;
    public Statement s;

    public Conn() {
        try {
            String url = System.getenv("DB_URL");
            String username = System.getenv("DB_USER");
            String password = System.getenv("DB_PASSWORD");

            if (url == null || username == null || password == null) {
                throw new IllegalStateException(
                    "Database environment variables are not configured."
                );
            }

            c = DriverManager.getConnection(url, username, password);
            s = c.createStatement();

            System.out.println("Database Connected Successfully");

        } catch (SQLException e) {
            throw new RuntimeException("Database connection failed.", e);
        }
    }

    public PreparedStatement prepareStatement(String query)
            throws SQLException {
        return c.prepareStatement(query);
    }
}
