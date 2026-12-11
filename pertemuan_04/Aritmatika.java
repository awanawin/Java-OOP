import java.util.Scanner;

public class Aritmatika {
    static int tambah(int a, int b) {
        return a + b;
    }

    static int kurang(int a, int b) {
        return a - b;
    }

    static double bagi(int a, int b) {
        return (double) a / b;
    }

    static int kali(int a, int b) {
        return a * b;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("1. Penjumlahan");
        System.out.println("2. Pengurangan");
        System.out.println("3. Pembagian");
        System.out.println("4. Perkalian");
        System.out.print("Masukan Pilihan : ");
        int pilihan = input.nextInt();

        // Melengkapi case 1 & case 2 yang terpotong pada laporan asli serta mencetak hasil
        switch (pilihan) {
            case 1:
                System.out.print("Nilai a : ");
                int a1 = input.nextInt();
                System.out.print("Nilai b : ");
                int b1 = input.nextInt();
                System.out.println("Hasil : " + tambah(a1, b1));
                break;
            case 2:
                System.out.print("Nilai a : ");
                int a2 = input.nextInt();
                System.out.print("Nilai b : ");
                int b2 = input.nextInt();
                System.out.println("Hasil : " + kurang(a2, b2));
                break;
            case 3:
                System.out.print("Nilai a : ");
                int a3 = input.nextInt();
                System.out.print("Nilai b : ");
                int b3 = input.nextInt();
                if (b3 == 0) {
                    System.out.println("Error: Pembagian dengan nol tidak diperbolehkan.");
                } else {
                    System.out.println("Hasil : " + bagi(a3, b3));
                }
                break;
            case 4:
                System.out.print("Nilai a : ");
                int a4 = input.nextInt();
                System.out.print("Nilai b : ");
                int b4 = input.nextInt();
                System.out.println("Hasil : " + kali(a4, b4));
                break;
            default:
                System.out.println("Tidak valid");
                break;
        }

        input.close();
    }
}
