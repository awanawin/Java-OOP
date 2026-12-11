import java.util.Scanner;

public class Deret {
    static int jumlahDeret(int n) {
        if (n <= 1) {
            return n;
        } else {
            return n + jumlahDeret(n - 1);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nilai n: ");
        int n = input.nextInt();

        if (n < 1) {
            System.out.println("Nilai n harus minimal 1.");
        } else {
            int hasil = jumlahDeret(n);
            System.out.println("Jumlah deret dari 1 sampai " + n + " adalah: " + hasil);
        }

        input.close();
    }
}
