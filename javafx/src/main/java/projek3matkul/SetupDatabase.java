package projek3matkul;
import java.sql.*;

public class SetupDatabase {
    private static final String URL = "jdbc:postgresql://localhost:1123/postgres";
    private static final String USER = "postgres";
    private static final String PASS = "gunawanganteng";

    public static void main(String[] args) {
        try {
            // Connect to default postgres database first
            Connection conn = DriverManager.getConnection(URL, USER, PASS);
            Statement stmt = conn.createStatement();

            // Create database if not exists
            try {
                stmt.execute("CREATE DATABASE absensi_karyawan");
                System.out.println("Database absensi_karyawan created successfully!");
            } catch (SQLException e) {
                if (e.getSQLState().equals("42P04")) {
                    System.out.println("Database absensi_karyawan already exists.");
                } else {
                    throw e;
                }
            }

            conn.close();

            // Now connect to absensi_karyawan database
            Connection absensiConn = DriverManager.getConnection(
                "jdbc:postgresql://localhost:1123/absensi_karyawan", USER, PASS);
            Statement absensiStmt = absensiConn.createStatement();

            // Create admin table
            absensiStmt.execute("""
                CREATE TABLE IF NOT EXISTS admin (
                    id SERIAL PRIMARY KEY,
                    email VARCHAR(100) UNIQUE NOT NULL,
                    password VARCHAR(255) NOT NULL
                )
                """);
            System.out.println("Table admin created/verified successfully!");

            // Create karyawan table
            absensiStmt.execute("""
                CREATE TABLE IF NOT EXISTS karyawan (
                    nip VARCHAR(20) PRIMARY KEY,
                    nama VARCHAR(100) NOT NULL,
                    telp VARCHAR(20),
                    jabatan VARCHAR(50)
                )
                """);
            System.out.println("Table karyawan created/verified successfully!");

            // Create absensi table
            absensiStmt.execute("""
                CREATE TABLE IF NOT EXISTS absensi (
                    id SERIAL PRIMARY KEY,
                    nip VARCHAR(20) NOT NULL,
                    jenis VARCHAR(20) NOT NULL,
                    tipe VARCHAR(20) NOT NULL,
                    waktu TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                    FOREIGN KEY (nip) REFERENCES karyawan(nip) ON DELETE CASCADE
                )
                """);
            System.out.println("Table absensi created/verified successfully!");

            // Insert admin data
            try {
                absensiStmt.execute("""
                    INSERT INTO admin (email, password) VALUES
                    ('admin@example.com', '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9')
                    ON CONFLICT (email) DO NOTHING
                    """);
                System.out.println("Admin data inserted successfully!");
            } catch (SQLException e) {
                System.out.println("Admin data insertion failed: " + e.getMessage());
            }

            // Insert sample karyawan data
            try {
                absensiStmt.execute("""
                    INSERT INTO karyawan (nip, nama, telp, jabatan) VALUES
                    ('001', 'John Doe', '08123456789', 'Manager'),
                    ('002', 'Jane Smith', '08198765432', 'Staff')
                    ON CONFLICT (nip) DO NOTHING
                    """);
                System.out.println("Sample karyawan data inserted successfully!");
            } catch (SQLException e) {
                System.out.println("Sample karyawan data insertion failed: " + e.getMessage());
            }

            absensiConn.close();
            System.out.println("Database setup completed successfully!");

        } catch (SQLException e) {
            System.err.println("Database setup failed: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
