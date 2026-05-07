package package1;

import java.security.MessageDigest;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DBUtil {
    private static final String DB_URL = "jdbc:sqlite:club.db";
    private static boolean initialized = false;

    static {
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("SQLite JDBC driver not found", e);
        }
    }

    public static Connection getConnection() throws SQLException {
        Connection con = DriverManager.getConnection(DB_URL);
        if (!initialized) {
            initDatabase(con);
            initialized = true;
        }
        return con;
    }

    private static void initDatabase(Connection con) throws SQLException {
        try (Statement stmt = con.createStatement()) {
            stmt.execute(
                "CREATE TABLE IF NOT EXISTS student (" +
                "  student_id TEXT PRIMARY KEY," +
                "  name TEXT NOT NULL," +
                "  ic TEXT NOT NULL," +
                "  email TEXT NOT NULL," +
                "  cont_num TEXT NOT NULL," +
                "  faculty TEXT NOT NULL," +
                "  program TEXT NOT NULL," +
                "  year TEXT NOT NULL," +
                "  password TEXT NOT NULL" +
                ")"
            );
        }
    }

    public static String hashPassword(String password) {
        if (password == null) {
            return null;
        }

        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] bytes = password.getBytes("UTF-8");
            byte[] hash = digest.digest(bytes);
            StringBuilder hexString = new StringBuilder();

            for (byte b : hash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) {
                    hexString.append('0');
                }
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (Exception e) {
            throw new RuntimeException("Unable to hash password", e);
        }
    }
}
