import java.util.Scanner;

public class MasukanUsia {
    public static void main(String[] args) {
        // Tipe data int dan variabel usia
        int usia;

        // Scanner untuk membaca data usia
        Scanner kdb = new Scanner(System.in);

        // Cetak perintah untuk data masukan yang diminta
        System.out.print("Masukan usia anda : ");
        usia = kdb.nextInt(); // nextInt membaca data bilangan bulat

        // Proses dan mencetak hasil
        System.out.println("Terimakasih. Usia anda tahun depan : " + (usia + 1));

        kdb.close();
    }
}
