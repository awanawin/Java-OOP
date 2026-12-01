package projek3matkul;

import java.sql.*;

public class Database {

    private static Connection conn;

    public static Connection getConnection() {
        try {
            if (conn == null || conn.isClosed()) {
                conn = DriverManager.getConnection(
                        DBConfig.URL,
                        DBConfig.USER,
                        DBConfig.PASS
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return conn;
    }

    // ===== LOGIN =====
    public static boolean loginAdmin(String email, String passwordEnc) {
        try {
            PreparedStatement ps = getConnection().prepareStatement(
                    "SELECT 1 FROM admin WHERE email=? AND password=?"
            );
            ps.setString(1, email);
            ps.setString(2, passwordEnc);
            return ps.executeQuery().next();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ===== KARYAWAN =====
    public static ResultSet getKaryawan() throws SQLException {
        return getConnection().createStatement()
                .executeQuery("SELECT * FROM karyawan ORDER BY nama");
    }

    public static boolean updateKaryawan(String nip, String nama, String telepon, String jabatan) {
        try {
            PreparedStatement ps = getConnection().prepareStatement(
                    "UPDATE karyawan SET nama=?, telp=?, jabatan=? WHERE nip=?"
            );
            ps.setString(1, nama);
            ps.setString(2, telepon);
            ps.setString(3, jabatan);
            ps.setString(4, nip);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ===== ABSENSI =====
    public static boolean insertAbsensi(String nip, String jenis, String tipe) {
        try {
            PreparedStatement ps = getConnection().prepareStatement(
                    "INSERT INTO absensi(nip, jenis, tipe, waktu) VALUES (?,?,?,NOW())"
            );
            ps.setString(1, nip);
            ps.setString(2, jenis);
            ps.setString(3, tipe);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public static ResultSet getRiwayatByNIP(String nip) throws SQLException {
        PreparedStatement ps = getConnection().prepareStatement(
                "SELECT nip, jenis, tipe, waktu FROM absensi WHERE nip=? ORDER BY waktu DESC"
        );
        ps.setString(1, nip);
        return ps.executeQuery();
    }

    // Additional methods from AbsensiDB
    public static boolean authenticateAdmin(String email, String passwordEnc) {
        return loginAdmin(email, passwordEnc);
    }

    public static ResultSet getAllKaryawan() throws SQLException {
        return getKaryawan();
    }

    public static boolean tambahKaryawan(String nama, String nip, String telepon, String jabatan) {
        try {
            PreparedStatement ps = getConnection().prepareStatement(
                    "INSERT INTO karyawan(nip, nama, telp, jabatan) VALUES (?,?,?,?)"
            );
            ps.setString(1, nip);
            ps.setString(2, nama);
            ps.setString(3, telepon);
            ps.setString(4, jabatan);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public static boolean hapusKaryawanByNIP(String nip) {
        try {
            PreparedStatement ps = getConnection().prepareStatement(
                    "DELETE FROM karyawan WHERE nip=?"
            );
            ps.setString(1, nip);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public static boolean cariKaryawanByNIP(String nip) {
        try {
            PreparedStatement ps = getConnection().prepareStatement(
                    "SELECT 1 FROM karyawan WHERE nip=?"
            );
            ps.setString(1, nip);
            return ps.executeQuery().next();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public static boolean tambahAbsensi(String nip, String jenis, String status) {
        return insertAbsensi(nip, jenis, status);
    }

    public static boolean tambahAbsensi(String nip, String jenis, String status, Integer lemburMinutes, String notes) {
        try {
            PreparedStatement ps = getConnection().prepareStatement(
                    "INSERT INTO absensi(nip, jenis, tipe, waktu, lembur_minutes, notes) VALUES (?,?,?,?,?,?)"
            );
            ps.setString(1, nip);
            ps.setString(2, jenis);
            ps.setString(3, status);
            ps.setTimestamp(4, new Timestamp(System.currentTimeMillis()));
            ps.setObject(5, lemburMinutes);
            ps.setString(6, notes);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public static ResultSet getAbsensiByType(String type) throws SQLException {
        PreparedStatement ps = getConnection().prepareStatement(
                "SELECT * FROM absensi WHERE jenis=? ORDER BY waktu DESC"
        );
        ps.setString(1, type);
        return ps.executeQuery();
    }

    public static String getNamaKaryawanByNIP(String nip) {
        try {
            PreparedStatement ps = getConnection().prepareStatement(
                    "SELECT nama FROM karyawan WHERE nip=?"
            );
            ps.setString(1, nip);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getString("nama");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "";
    }

    public static String getJabatanByNIP(String nip) {
        try {
            PreparedStatement ps = getConnection().prepareStatement(
                    "SELECT jabatan FROM karyawan WHERE nip=?"
            );
            ps.setString(1, nip);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getString("jabatan");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "";
    }

    public static int getTotalHadirByNIP(String nip) {
        try {
            PreparedStatement ps = getConnection().prepareStatement(
                    "SELECT COUNT(*) FROM absensi WHERE nip=? AND tipe='HADIR'"
            );
            ps.setString(1, nip);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    public static int getTotalIzinByNIP(String nip) {
        try {
            PreparedStatement ps = getConnection().prepareStatement(
                    "SELECT COUNT(*) FROM absensi WHERE nip=? AND tipe='IZIN'"
            );
            ps.setString(1, nip);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    public static int getTotalLemburByNIP(String nip) {
        try {
            PreparedStatement ps = getConnection().prepareStatement(
                    "SELECT COUNT(*) FROM absensi WHERE nip=? AND jenis='LEMBUR'"
            );
            ps.setString(1, nip);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    public static int getTotalAlphaByNIP(String nip) {
        // Assuming alpha is when no attendance for a day, but simplified
        return 0; // Placeholder
    }
}
