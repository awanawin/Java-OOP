import java.util.Scanner;

public class KelilingLingkaran {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Menghitung keliling lingkaran");
        System.out.print("Masukkan jari-jari : ");
        double r = input.nextDouble();

        // Perbaikan dari laporan asli (sebelumnya 2 * Math.PI * r * r)
        double keliling = 2 * Math.PI * r;
        System.out.printf("Hasil : %.2f%n", keliling);

        input.close();
    }
}
