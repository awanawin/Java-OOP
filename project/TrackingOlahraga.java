import java.util.Scanner; // [P2] Input interaktif dari terminal

/*
 * FILE 2: TrackingOlahraga.java (Main / Runner Program)
 * Khusus menjalankan menu aplikasi, menyimpan array polimorfik Olahraga[],
 * dan menghitung statistik kalori terbakar.
 */
public class TrackingOlahraga {

    // [P7] Static variable milik class (target harian & batas kapasitas array)
    private static final int MAX_DATA = 10;
    private static double targetKalori = 500.0;

    // [P4] Method void berparameter: mencetak header profil pengguna
    public static void cetakHeader(String nama, double berat) {
        System.out.println("\n====================================================");
        System.out.printf(" TRACKING OLAHRAGA | %s (%.1f kg) | Target: %.0f kkal%n",
            nama, berat, targetKalori);
        System.out.println("====================================================");
    }

    // [P3 & P4] Method returning value + if-else: tentukan status target harian
    public static String statusTarget(double totalKalori) {
        if (totalKalori >= targetKalori) {
            return "TERCAPAI";
        } else if (totalKalori >= targetKalori * 0.5) {
            return "SETENGAH JALAN";
        } else {
            return "BELUM TERCAPAI";
        }
    }

    // [P4] Method rekursi: menjumlahkan total kalori seluruh sesi di array
    public static double totalKaloriRekursif(Olahraga[] riwayat, int idx, int count) {
        if (idx >= count) {
            return 0.0;
        }
        return riwayat[idx].hitungKalori() + totalKaloriRekursif(riwayat, idx + 1, count);
    }

    // [P10] Method validasi input static: memastikan angka desimal > 0 & bersih buffer
    public static double inputPositif(Scanner sc, String prompt) {
        double nilai = 0;
        while (nilai <= 0) {
            System.out.print(prompt);
            nilai = sc.nextDouble();
            sc.nextLine(); // Membersihkan sisa newline di buffer Scanner
            if (nilai <= 0) {
                System.out.println("Nilai harus lebih dari 0!");
            }
        }
        return nilai;
    }

    // [P3, P7, P8] Call Frames (Reference Variables): mencatat 1 sesi olahraga baru
    public static int catatOlahraga(Olahraga[] riwayat, int count, Scanner sc, double berat) {
        if (count >= MAX_DATA) {
            System.out.println("Penyimpanan penuh (maks " + MAX_DATA + " sesi).");
            return count;
        }

        System.out.println("\nPilih Olahraga: 1. Lari | 2. Bersepeda | 3. Angkat Beban | 4. Push-Up");
        System.out.print("Pilihan (1-4): ");
        int pilih = sc.nextInt();
        sc.nextLine();

        int durasi = (int) inputPositif(sc, "Durasi (menit): ");
        Olahraga sesi;

        // [P3] Switch-case membentuk objek subclass sesuai pilihan (Polimorfisme P10)
        switch (pilih) {
            case 1:
                double jarakLari = inputPositif(sc, "Jarak lari (km): ");
                sesi = new Olahraga.Kardio("Lari", 8.5, berat, durasi, jarakLari);
                break;
            case 2:
                double jarakSepeda = inputPositif(sc, "Jarak bersepeda (km): ");
                sesi = new Olahraga.Kardio("Bersepeda", 6.5, berat, durasi, jarakSepeda);
                break;
            case 3:
                int setBeban = (int) inputPositif(sc, "Jumlah set: ");
                sesi = new Olahraga.Kekuatan("Angkat Beban", 6.0, berat, durasi, setBeban);
                break;
            case 4:
                int setPushUp = (int) inputPositif(sc, "Jumlah set: ");
                sesi = new Olahraga.Kekuatan("Push-Up", 5.5, berat, durasi, setPushUp);
                break;
            default:
                System.out.println("Pilihan tidak valid, sesi dibatalkan.");
                return count;
        }

        riwayat[count] = sesi;
        System.out.println("Berhasil dicatat:");
        sesi.tampilkanDetail(); // [P10] Dynamic dispatch ke subclass
        return count + 1;
    }

    // [P2, P7, P10] Call Frames (Reference Variables) + Runtime Polymorphism (for-each)
    public static void tampilkanRingkasan(Olahraga[] riwayat, int count) {
        if (count == 0) {
            System.out.println("\nBelum ada olahraga yang dicatat.");
            return;
        }

        System.out.println("\n=== RIWAYAT OLAHRAGA ===");
        double kaloriTertinggi = 0.0;
        for (Olahraga o : riwayat) { // [P10] For-each pada array superclass Olahraga[]
            if (o != null) {
                o.tampilkanDetail(); // Memanggil versi @Override masing-masing subclass
                kaloriTertinggi = Math.max(kaloriTertinggi, o.hitungKalori()); // [P2] Math.max
            }
        }

        double total = totalKaloriRekursif(riwayat, 0, count); // [P4] Panggil rekursi
        System.out.println("----------------------------------------------------");
        System.out.printf("Total Kalori     : %.2f kkal%n", total);
        System.out.printf("Kalori Tertinggi : %.2f kkal%n", kaloriTertinggi);
        System.out.printf("Status Target    : %s%n", statusTarget(total));
    }

    // [P2-P10] Titik masuk utama program
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan Nama Anda            : ");
        String nama = sc.nextLine();
        double berat = inputPositif(sc, "Masukkan Berat Badan (kg)     : ");

        // [P6 & P10] Array of Objects bertipe superclass Olahraga[]
        Olahraga[] riwayat = new Olahraga[MAX_DATA];
        int count = 0;
        int menu = 0;

        // [P6] Loop menu utama menggunakan while
        while (menu != 4) {
            cetakHeader(nama, berat);
            System.out.println("1. Catat Olahraga");
            System.out.println("2. Lihat Riwayat & Kalori");
            System.out.println("3. Ubah Berat Badan");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu (1-4): ");
            menu = sc.nextInt();
            sc.nextLine();

            switch (menu) { // [P3] Switch-case menu
                case 1:
                    count = catatOlahraga(riwayat, count, sc, berat);
                    break;
                case 2:
                    tampilkanRingkasan(riwayat, count);
                    break;
                case 3:
                    berat = inputPositif(sc, "Masukkan Berat Badan baru (kg): ");
                    break;
                case 4:
                    System.out.println("Terima kasih, " + nama + "!");
                    break;
                default:
                    System.out.println("Menu tidak tersedia.");
            }
        }

        sc.close();
    }
}
