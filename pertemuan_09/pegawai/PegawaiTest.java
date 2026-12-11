import java.util.Scanner;

class Pegawai {
    private String nama;
    private double gajiPokok;

    public Pegawai(String nama, double gajiPokok) {
        this.nama = nama;
        this.gajiPokok = gajiPokok;
    }

    public String getNama() {
        return nama;
    }

    public double getGajiPokok() {
        return gajiPokok;
    }

    public double hitungGaji() {
        return gajiPokok;
    }
}

class PegawaiTetap extends Pegawai {
    private double tunjangan;
    private int jumlahHari;

    public PegawaiTetap(String nama, double gajiPokok, double tunjangan, int jumlahHari) {
        super(nama, gajiPokok);
        this.tunjangan = tunjangan;
        this.jumlahHari = jumlahHari;
    }

    @Override
    public double hitungGaji() {
        return getGajiPokok() + (tunjangan * jumlahHari);
    }
}

class PegawaiKontrak extends Pegawai {
    private double bonusPerProyek;
    private int jumlahProyek;

    public PegawaiKontrak(String nama, double gajiPokok, double bonusPerProyek, int jumlahProyek) {
        super(nama, gajiPokok);
        this.bonusPerProyek = bonusPerProyek;
        this.jumlahProyek = jumlahProyek;
    }

    @Override
    public double hitungGaji() {
        return getGajiPokok() + (bonusPerProyek * jumlahProyek);
    }
}

public class PegawaiTest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Nama Pegawai Tetap: ");
        String namaTetap = input.nextLine();

        System.out.print("Gaji Pokok: ");
        double gajiTetap = input.nextDouble();

        System.out.print("Tunjangan per hari: ");
        double tunjanganHarian = input.nextDouble();

        System.out.print("Jumlah hari kerja: ");
        int hariKerja = input.nextInt();

        PegawaiTetap tetap = new PegawaiTetap(namaTetap, gajiTetap, tunjanganHarian, hariKerja);

        input.nextLine(); // Membersihkan sisa newline
        System.out.print("\nNama Pegawai Kontrak: ");
        String namaKontrak = input.nextLine();

        System.out.print("Gaji Pokok: ");
        double gajiKontrak = input.nextDouble();

        System.out.print("Bonus per proyek: ");
        double bonusProyek = input.nextDouble();

        System.out.print("Jumlah proyek: ");
        int proyek = input.nextInt();

        PegawaiKontrak kontrak = new PegawaiKontrak(namaKontrak, gajiKontrak, bonusProyek, proyek);

        // Tampilkan hasil
        System.out.println("\n=== HASIL PERHITUNGAN GAJI ===");
        System.out.printf("%s - Gaji akhir: Rp %.2f%n", tetap.getNama(), tetap.hitungGaji());
        System.out.printf("%s - Gaji akhir: Rp %.2f%n", kontrak.getNama(), kontrak.hitungGaji());

        input.close();
    }
}
