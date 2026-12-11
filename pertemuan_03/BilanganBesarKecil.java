import java.util.Scanner;

public class BilanganBesarKecil {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukan nilai a : ");
        int a = input.nextInt();

        System.out.print("Masukan nilai b : ");
        int b = input.nextInt();

        // Perbaikan logika perbandingan dari laporan asli
        if (a > b) {
            System.out.println("Nilai Terbesar = " + a);
            System.out.println("Nilai Terkecil = " + b);
        } else if (b > a) {
            System.out.println("Nilai Terbesar = " + b);
            System.out.println("Nilai Terkecil = " + a);
        } else {
            System.out.println("Kedua nilai sama besar = " + a);
        }

        input.close();
    }
}
