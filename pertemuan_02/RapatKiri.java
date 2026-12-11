public class RapatKiri {
    public static void main(String[] args) {
        // Tipe data String dan variabel namaBarang
        String namaBarang = "Buku Pemrograman Berorientasi Objek";

        // Tipe data int dan variabel harga
        int harga = 102000;

        // Display method dan text formatting (%30s, %-30s, %10d)
        System.out.println("|" + namaBarang + "|" + harga + "|");
        System.out.printf("%35s | %10d |%n", namaBarang, harga);
        System.out.printf("%-35s | %10d |%n", namaBarang, harga);
    }
}
