import java.util.Scanner;

public class Menyapa {
    public static void mahasiswa(String nama, String jurusan, String fakultas, String alamat, int umur) {
        System.out.println(
            "Nama saya " + nama +
            ", saya dari jurusan " + jurusan +
            ", Fakultas " + fakultas +
            ", asal " + alamat +
            ", umur " + umur + " tahun."
        );
    }

    public static int tambah(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Input nama : ");
        String nama = input.nextLine();

        System.out.print("Input jurusan : ");
        String jurusan = input.nextLine();

        System.out.print("Input fakultas : ");
        String fakultas = input.nextLine();

        System.out.print("Input alamat : ");
        String alamat = input.nextLine();

        System.out.print("Input umur : ");
        int umur = input.nextInt();

        mahasiswa(nama, jurusan, fakultas, alamat, umur);

        int a = 1;
        int b = 2;
        System.out.println("Hasil tambah(" + a + ", " + b + ") : " + tambah(a, b));

        input.close();
    }
}
