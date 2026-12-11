import java.util.Scanner;

public class Animal {
    public String nama;
    private int umur;
    private String jenis;
    private String habitat;
    private String keunikan;

    public Animal(String nama, int umur, String jenis, String habitat, String keunikan) {
        this.nama = nama;
        this.umur = umur;
        this.jenis = jenis;
        this.habitat = habitat;
        this.keunikan = keunikan;
    }

    public int getUmur() {
        return umur;
    }

    public String getJenis() {
        return jenis;
    }

    protected String getHabitat() {
        return habitat;
    }

    public String getKeunikan() {
        return keunikan;
    }

    public void tampilkanInfo() {
        System.out.println("Nama     : " + nama);
        System.out.println("Umur     : " + umur + " tahun");
        System.out.println("Jenis    : " + jenis);
        System.out.println("Habitat  : " + habitat);
        System.out.println("Keunikan : " + keunikan);
    }

    public void makan() {
        System.out.println("-> " + nama + " makan secara umum.");
    }

    public void aktivitasKhusus() {
        System.out.println("-> " + nama + " beraktivitas di " + habitat + ".");
    }

    public static int inputJumlahMinimalDua(Scanner sc) {
        int jumlah = 0;
        while (jumlah < 2) {
            System.out.print("Masukkan jumlah hewan (minimal 2): ");
            jumlah = sc.nextInt();
            sc.nextLine();
            if (jumlah < 2) {
                System.out.println("Minimal harus 2 hewan. Silakan masukkan ulang.");
            }
        }
        return jumlah;
    }
}
