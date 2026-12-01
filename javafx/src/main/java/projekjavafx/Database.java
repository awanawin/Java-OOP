package projekjavafx;

import java.sql.*;
import java.security.MessageDigest;

public class Database {
    private static final String URL = "jdbc:postgresql://localhost:1123/tracking_olahraga";
    private static final String USER = "postgres";
    private static final String PASS = "gunawanganteng";

    public static Connection getConn() throws Exception {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    public static boolean login(String email, String password) {
        String sql = "SELECT * FROM users WHERE email=? AND password_hash=?";
        try (Connection c = getConn();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, sha256(password));
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private static String sha256(String input) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] hash = md.digest(input.getBytes());
        StringBuilder sb = new StringBuilder();
        for (byte b : hash) sb.append(String.format("%02x", b));
        return sb.toString();
    }

    public static int getUserId(String email) throws Exception {
    int id = -1;
    try (Connection conn = getConn();
         PreparedStatement stmt = conn.prepareStatement("SELECT id FROM users WHERE email = ?")) {
        stmt.setString(1, email);
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            id = rs.getInt("id");
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return id;
}
}
