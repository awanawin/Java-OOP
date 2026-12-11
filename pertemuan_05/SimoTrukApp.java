import java.util.Scanner;

/*
 * SIMO-Truk: Laporan Progres Task Pertemuan 4 / Laporan 5 (Kumulatif P2 - P4)
 * PT Green Global Sumatera (GGS)
 * Materi Tambahan: Implementasi Fungsi dan Parameter (Returning Value & Void)
 */
public class SimoTrukApp {

    // [P4] Fungsi dengan parameter dan returning value untuk menghitung uang jalan kotor
    public static double hitungUangJalan(double tarifDasar, int jumlahRit) {
        double totalUangJalan = tarifDasar * jumlahRit; // [P2 & P4] Ekspresi aritmatika perkalian
        return totalUangJalan;
    }

    // [P4] Fungsi dengan parameter dan returning value untuk menghitung uang jalan bersih
    public static double hitungUangJalanBersih(double uangJalanKotor, double tabunganWajib) {
        double uangBersih = uangJalanKotor - tabunganWajib; // [P2 & P4] Ekspresi aritmatika pengurangan
        return uangBersih;
    }

    // [P4] Fungsi Void dengan parameter untuk mencetak header laporan operasional
    public static void cetakHeaderLaporan(String namaSupir, String kodeTruk, String platNomor) {
        System.out.println("=========================================");
        System.out.println("        REKAP OPERASIONAL HARIAN         ");
        System.out.println("=========================================");
        System.out.printf(" Unit Truk Terpilih : %s (%s)%n", kodeTruk, platNomor);
        System.out.printf(" Nama Supir         : %s%n", namaSupir);
        System.out.println("-----------------------------------------");
    }

    public static void main(String[] args) {
        // [P2] Deklarasi objek Scanner untuk input data dari admin
        Scanner input = new Scanner(System.in);

        // [P2 & P3] Deklarasi Variabel dan Tipe Data
        int pilihanUnit, pilihanWilayah, pilihanMuatanCisauk;
        double tabunganWajib = 50000.0;
        double tarifDasar = 0.0;
        double hargaJasaTagih = 0.0;
        int jumlahRit = 1;

        String namaSupir = "", kodeTruk = "", platNomor = "", namaWilayah = "", jenisMuatan = "";

        // [P3] Control Statement: Switch-Case untuk memilih Unit Truk GGS (Data Master)
        System.out.println("=========================================");
        System.out.println("     PT GREEN GLOBAL SUMATERA (GGS)      ");
        System.out.println("  SISTEM INFORMASI MANAJEMEN OPERASIONAL ");
        System.out.println("=========================================");
        System.out.println(" PILIH UNIT TRUCK GGS:");
        System.out.println(" 1. GGS 1 (Anang / Z 8888 XX)");
        System.out.println(" 2. GGS 2 (Dani / Z 9999 YY)");
        System.out.print(" Masukkan Pilihan Unit [1 / 2] : ");
        pilihanUnit = input.nextInt();

        switch (pilihanUnit) { // [P3] Switch-case unit truk
            case 1:
                kodeTruk = "GGS 1";
                namaSupir = "Anang";
                platNomor = "Z 8888 XX";
                break;
            case 2:
                kodeTruk = "GGS 2";
                namaSupir = "Dani";
                platNomor = "Z 9999 YY";
                break;
            default:
                kodeTruk = "GGS Umum";
                namaSupir = "Tidak Dikenal";
                platNomor = "-";
                break;
        }

        // [P3] Control Statement: If-Else untuk Memilih Wilayah Tujuan Pengiriman
        System.out.println("\n PILIH WILAYAH TUJUAN PENGIRIMAN:");
        System.out.println(" 1. PT Trias Beton (Pasir dari Stockpile MCA)");
        System.out.println(" 2. Cisauk (Muatan Opsional Pasir / Split)");
        System.out.println(" 3. PT Istimewa Beton Bogor (Split dari Cilegon)");
        System.out.print(" Masukkan Pilihan Wilayah [1 - 3] : ");
        pilihanWilayah = input.nextInt();

        if (pilihanWilayah == 1) { // [P3] If-else wilayah 1
            namaWilayah = "PT Trias Beton";
            jenisMuatan = "Pasir (MCA)";
            hargaJasaTagih = 900000.0;
            tarifDasar = 400000.0;
        } else if (pilihanWilayah == 2) { // [P3] Nested If untuk wilayah Cisauk
            namaWilayah = "Cisauk";
            System.out.println("\n PILIH JENIS MUATAN DI CISAUK:");
            System.out.println(" 1. Pasir");
            System.out.println(" 2. Split");
            System.out.print(" Masukan Pilihan Muatan [1 / 2] : ");
            pilihanMuatanCisauk = input.nextInt();

            if (pilihanMuatanCisauk == 1) {
                jenisMuatan = "Pasir (Cisauk)";
                hargaJasaTagih = 1200000.0;
                tarifDasar = 1300000.0;
            } else {
                jenisMuatan = "Split (Cisauk)";
                hargaJasaTagih = 1200000.0;
                tarifDasar = 1300000.0;
            }
        } else if (pilihanWilayah == 3) { // [P3] If-else wilayah 3
            namaWilayah = "PT Istimewa Beton Bogor";
            jenisMuatan = "Split dari Cilegon (Per Kubik)";
            hargaJasaTagih = 1300000.0;
            tarifDasar = 1300000.0;
        } else {
            namaWilayah = "Wilayah Lainnya";
            jenisMuatan = "Umum";
            hargaJasaTagih = 0.0;
            tarifDasar = 0.0;
        }

        // [P2] Input jumlah rit/muatan interaktif
        System.out.print(" Masukkan jumlah rit muatan hari ini : ");
        jumlahRit = input.nextInt();

        // [P2 & P4] Memanggil fungsi berparameter untuk menghitung uang jalan kotor dan bersih
        double uangJalanKotor = hitungUangJalan(tarifDasar, jumlahRit);
        double uangJalanBersih = hitungUangJalanBersih(uangJalanKotor, tabunganWajib);

        // [P4] Memanggil fungsi void untuk mencetak header laporan
        System.out.println();
        cetakHeaderLaporan(namaSupir, kodeTruk, platNomor);

        // [P2] Mencetak rincian hasil rekap operasional ke konsol
        System.out.printf(" Tujuan Pengiriman  : %s%n", namaWilayah);
        System.out.printf(" Jenis Muatan       : %s%n", jenisMuatan);
        System.out.println("-----------------------------------------");
        System.out.printf(" Total Rit          : %d Rit%n", jumlahRit);
        System.out.printf(" Harga Tagihan Jasa : Rp %.2f%n", hargaJasaTagih);
        System.out.printf(" Uang Jalan Kotor   : Rp %.2f%n", uangJalanKotor);
        System.out.printf(" Tabungan Wajib     : Rp %.2f%n", tabunganWajib);
        System.out.println("-----------------------------------------");
        System.out.printf(" TRANSFER BERSIH    : Rp %.2f%n", uangJalanBersih);
        System.out.println("-----------------------------------------");
        System.out.println(" Status             : [Menunggu Pemuatan]");
        System.out.println("=========================================");

        input.close();
    }
}
