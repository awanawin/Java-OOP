import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int jumlah = Animal.inputJumlahMinimalDua(sc);
        Animal[] daftarHewan = new Animal[jumlah];

        for (int i = 0; i < jumlah; i++) {
            System.out.println("\n=== Input Hewan ke-" + (i + 1) + " ===");
            System.out.println("1. Herbi (Herbivora)");
            System.out.println("2. Karni (Karnivora)");
            System.out.println("3. Omni (Omnivora)");
            System.out.print("Pilih (1-3): ");
            int pilihan = sc.nextInt();
            sc.nextLine();

            System.out.print("Nama     : ");
            String nama = sc.nextLine();

            System.out.print("Umur     : ");
            int umur = sc.nextInt();
            sc.nextLine();

            System.out.print("Jenis    : ");
            String jenis = sc.nextLine();

            System.out.print("Habitat  : ");
            String habitat = sc.nextLine();

            System.out.print("Keunikan : ");
            String keunikan = sc.nextLine();

            if (pilihan == 1) {
                System.out.print("Pakan utama : ");
                String pakan = sc.nextLine();
                daftarHewan[i] = new Herbivora(nama, umur, jenis, habitat, keunikan, pakan);
            } else if (pilihan == 2) {
                System.out.print("Kecepatan lari (km/jam): ");
                double kec = sc.nextDouble();
                sc.nextLine();
                daftarHewan[i] = new Karnivora(nama, umur, jenis, habitat, keunikan, kec);
            } else if (pilihan == 3) {
                System.out.print("Jumlah jenis pakan: ");
                int jmlPakan = sc.nextInt();
                sc.nextLine();
                daftarHewan[i] = new Omnivora(nama, umur, jenis, habitat, keunikan, jmlPakan);
            } else {
                System.out.println("Pilihan tidak sesuai, disimpan sebagai Animal umum.");
                daftarHewan[i] = new Animal(nama, umur, jenis, habitat, keunikan);
            }
        }

        System.out.println("\n=== HASIL ===");
        for (Animal h : daftarHewan) {
            h.tampilkanInfo();
            h.makan();
            h.aktivitasKhusus();
            System.out.println("----------------------------------------");
        }

        sc.close();
    }
}
