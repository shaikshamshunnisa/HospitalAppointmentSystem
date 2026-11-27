import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String URL =
            System.getenv().getOrDefault("HOSPITAL_DB_URL",
                    "jdbc:mysql://localhost:3306/hospital_db");
    private static final String USER =
            System.getenv().getOrDefault("HOSPITAL_DB_USER", "root");
    private static final String PASSWORD =
            System.getenv().getOrDefault("HOSPITAL_DB_PASSWORD", "");

    private DBConnection() { }

    public static Connection getConnection() throws SQLException {
        if (PASSWORD.isBlank()) {
            throw new SQLException(
                "MySQL password is not configured. Set HOSPITAL_DB_PASSWORD first."
            );
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
