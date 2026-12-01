package projekjavafx;
import java.sql.*;


public class TestDB {
    public static void main(String[] args) {
        try {
            Connection conn = DriverManager.getConnection(
                "jdbc:postgresql://localhost:1123/absensi_karyawan",
                "postgres",
                "gunawanganteng"
            );
            System.out.println("Connection successful!");

            // Check if karyawan table exists
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM karyawan LIMIT 1");
            if (rs.next()) {
                System.out.println("Table karyawan exists and has data");
            } else {
                System.out.println("Table karyawan exists but is empty");
            }

            conn.close();
        } catch (SQLException e) {
            System.out.println("Connection failed: " + e.getMessage());
            e.printStackTrace();
        }
    }
}