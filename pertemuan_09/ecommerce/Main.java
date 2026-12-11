import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // ==============================
        // INPUT ELEKTRONIK
        // ==============================
        System.out.println("=== Input Produk Elektronik ===");
        System.out.print("Nama: ");
        String namaE = input.nextLine();

        System.out.print("Harga: ");
        double hargaE = input.nextDouble();

        System.out.print("Stok: ");
        int stokE = input.nextInt();

        System.out.print("Garansi (bulan): ");
        int garansi = input.nextInt();
        input.nextLine(); // Membersihkan newline

        Elektronik e = new Elektronik(namaE, hargaE, stokE, garansi);

        // ==============================
        // INPUT PAKAIAN
        // ==============================
        System.out.println("\n=== Input Produk Pakaian ===");
        System.out.print("Nama: ");
        String namaP = input.nextLine();

        System.out.print("Harga: ");
        double hargaP = input.nextDouble();

        System.out.print("Stok: ");
        int stokP = input.nextInt();
        input.nextLine(); // Membersihkan newline

        System.out.print("Ukuran: ");
        String ukuran = input.nextLine();

        Pakaian p = new Pakaian(namaP, hargaP, stokP, ukuran);

        // ==============================
        // INPUT MAKANAN
        // ==============================
        System.out.println("\n=== Input Produk Makanan ===");
        System.out.print("Nama: ");
        String namaM = input.nextLine();

        System.out.print("Harga: ");
        double hargaM = input.nextDouble();

        System.out.print("Stok: ");
        int stokM = input.nextInt();

        System.out.print("Tahun kadaluarsa: ");
        int tahun = input.nextInt();
        System.out.print("Bulan kadaluarsa: ");
        int bulan = input.nextInt();
        System.out.print("Tanggal kadaluarsa: ");
        int tanggal = input.nextInt();

        Makanan m = new Makanan(namaM, hargaM, stokM, LocalDate.of(tahun, bulan, tanggal));

        // ==============================
        // OUTPUT
        // ==============================
        System.out.println("\n=== DATA PRODUK ===");

        System.out.println("\n-- Elektronik --");
        e.infoProduk();
        System.out.println("Bisa dibeli? " + e.bisaDibeli());

        System.out.println("\n-- Pakaian --");
        p.infoProduk();
        System.out.println("Bisa dibeli? " + p.bisaDibeli());

        System.out.println("\n-- Makanan --");
        m.infoProduk();
        System.out.println("Bisa dibeli? " + m.bisaDibeli());

        input.close();
    }
}
