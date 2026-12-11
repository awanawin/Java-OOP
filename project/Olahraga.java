import java.time.LocalDate; // [P9] Tanggal otomatis untuk setiap sesi olahraga

/*
 * FILE 1: Olahraga.java (Model / Enkapsulasi + Inheritance + Overriding)
 * Berisi superclass Olahraga dan 2 subclass (OlahragaKardio, OlahragaKekuatan).
 */
public class Olahraga {

    // [P6 & P10] Encapsulation: atribut private agar data aman & terkontrol
    private String nama;
    private double met;          // Nilai intensitas olahraga (MET)
    private double beratBadan;   // Berat badan pengguna (kg)
    private int durasiMenit;
    private LocalDate tanggal;   // [P9] Menyimpan tanggal hari ini

    // [P6] Constructor: menginisialisasi data awal objek Olahraga
    public Olahraga(String nama, double met, double beratBadan, int durasiMenit) {
        this.nama = nama;
        this.met = met;
        this.beratBadan = beratBadan;
        this.durasiMenit = durasiMenit;
        this.tanggal = LocalDate.now();
    }

    // [P6] Getter & Setter (public) untuk akses data dari luar class
    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public int getDurasiMenit() {
        return durasiMenit;
    }

    public void setDurasiMenit(int durasiMenit) {
        if (durasiMenit > 0) {
            this.durasiMenit = durasiMenit;
        }
    }

    public LocalDate getTanggal() {
        return tanggal;
    }

    // [P10] Getter protected: hanya bisa diakses oleh subclass (pewarisan)
    protected double getMet() {
        return met;
    }

    protected double getBeratBadan() {
        return beratBadan;
    }

    // [P2, P4, P7] Static method & Call Frames (Simple Variables / pass-by-value)
    // Fungsi: Menghitung kalori dasar (pakai 60.0 agar bukan integer division)
    public static double hitungKaloriDasar(double met, double berat, int durasi) {
        return met * berat * (durasi / 60.0);
    }

    // [P9] Method dasar hitung kalori (akan di-override oleh subclass)
    public double hitungKalori() {
        return hitungKaloriDasar(met, beratBadan, durasiMenit);
    }

    // [P2 & P9] Method dasar menampilkan rincian sesi olahraga dengan printf
    public void tampilkanDetail() {
        System.out.printf("  [%s] %-14s | Berat: %.1f kg | Durasi: %d mnt | Kalori: %.2f kkal%n",
            tanggal, nama, beratBadan, durasiMenit, hitungKalori());
    }

    // [P8 & P9] Subclass 1 (Inheritance): khusus olahraga kardio (punya jarak km)
    public static class Kardio extends Olahraga {
        private double jarakKm;

        // [P8] Memanggil constructor induk via super(...)
        public Kardio(String nama, double met, double beratBadan, int durasiMenit, double jarakKm) {
            super(nama, met, beratBadan, durasiMenit);
            this.jarakKm = jarakKm;
        }

        // [P9 & P10] Overriding: kalori dasar + bonus jarak tempuh
        @Override
        public double hitungKalori() {
            return super.hitungKalori() + (jarakKm * getBeratBadan() * 0.05);
        }

        // [P9 & P10] Overriding: panggil detail induk lalu tambah info jarak
        @Override
        public void tampilkanDetail() {
            super.tampilkanDetail();
            System.out.printf("     -> Kategori: Kardio | Jarak: %.1f km%n", jarakKm);
        }
    }

    // [P8 & P9] Subclass 2 (Inheritance): khusus olahraga kekuatan (punya jumlah set)
    public static class Kekuatan extends Olahraga {
        private int jumlahSet;

        // [P8] Memanggil constructor induk via super(...)
        public Kekuatan(String nama, double met, double beratBadan, int durasiMenit, int jumlahSet) {
            super(nama, met, beratBadan, durasiMenit);
            this.jumlahSet = jumlahSet;
        }

        // [P9 & P10] Overriding: kalori dasar + bonus intensitas per set
        @Override
        public double hitungKalori() {
            return super.hitungKalori() + (jumlahSet * 3.5);
        }

        // [P9 & P10] Overriding: panggil detail induk lalu tambah info set
        @Override
        public void tampilkanDetail() {
            super.tampilkanDetail();
            System.out.printf("     -> Kategori: Kekuatan | Total: %d set%n", jumlahSet);
        }
    }
}
