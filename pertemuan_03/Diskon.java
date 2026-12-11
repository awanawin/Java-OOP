import java.util.Scanner;

public class Diskon {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double total, diskon = 0;

        System.out.print("Masukkan jumlah pembelian: ");
        total = input.nextDouble();

        if (total >= 1000000) {
            diskon = total * 0.20;
        } else if (total >= 500000) {
            diskon = total * 0.10;
        } else {
            diskon = 0;
        }

        System.out.println("Total diskon: Rp " + diskon);
        System.out.println("Total bayar: Rp " + (total - diskon));

        input.close();
    }
}
