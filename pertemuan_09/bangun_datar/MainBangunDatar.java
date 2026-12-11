import java.util.Scanner;

public class MainBangunDatar {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Persegi prg = new Persegi();
        Segitiga segi = new Segitiga();
        Lingkaran lg = new Lingkaran();

        System.out.println("1. Luas Lingkaran");
        System.out.println("2. Luas Persegi");
        System.out.println("3. Luas Segitiga");
        System.out.print("Pilih (1/2/3) : ");
        int pilihan = input.nextInt();

        switch (pilihan) {
            case 1:
                System.out.print("Jari-jari : ");
                double r = input.nextDouble();
                lg.setR(r);
                lg.tampilkanInfo();
                break;
            case 2:
                System.out.print("Sisi : ");
                double sisi = input.nextDouble();
                prg.setSisi(sisi);
                prg.tampilkanInfo();
                break;
            case 3:
                System.out.print("Alas : ");
                double alas = input.nextDouble();
                segi.setAlas(alas);
                System.out.print("Tinggi : ");
                double tinggi = input.nextDouble();
                segi.setTinggi(tinggi);
                segi.tampilkanInfo();
                break;
            default:
                System.out.println("Pilihan tidak valid.");
                break;
        }

        input.close();
    }
}
