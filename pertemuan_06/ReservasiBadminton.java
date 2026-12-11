import java.util.Scanner;

class Booking {

    // Encapsulation
    private String nama;
    private String tanggal;
    private int lapangan, mulai, selesai, biaya;
    private boolean aktif;

    // Constructor
    public Booking() {
        nama = "";
        tanggal = "";
        lapangan = 0;
        mulai = 0;
        selesai = 0;
        biaya = 0;
        aktif = false;
    }

    // Setter
    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setTanggal(String tanggal) {
        this.tanggal = tanggal;
    }

    public void setLapangan(int lapangan) {
        this.lapangan = lapangan;
    }

    public void setMulai(int mulai) {
        this.mulai = mulai;
    }

    public void setSelesai(int selesai) {
        this.selesai = selesai;
    }

    public void setBiaya(int biaya) {
        this.biaya = biaya;
    }

    public void setAktif(boolean aktif) {
        this.aktif = aktif;
    }

    // Getter
    public String getNama() {
        return nama;
    }

    public String getTanggal() {
        return tanggal;
    }

    public int getLapangan() {
        return lapangan;
    }

    public int getMulai() {
        return mulai;
    }

    public int getSelesai() {
        return selesai;
    }

    public int getBiaya() {
        return biaya;
    }

    public boolean getAktif() {
        return aktif;
    }
}

public class ReservasiBadminton {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Booking[] data = new Booking[20];

        for (int i = 0; i < 20; i++) {
            data[i] = new Booking();
        }

        int menu = 0;

        while (menu != 5) {

            System.out.println("\n=== RESERVASI BADMINTON ===");
            System.out.println("1. Lihat Lapangan");
            System.out.println("2. Booking Lapangan");
            System.out.println("3. Lihat Booking");
            System.out.println("4. Batalkan Booking");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            menu = input.nextInt();

            switch (menu) {

                case 1:
                    System.out.println("\n=== DAFTAR LAPANGAN ===");
                    System.out.println("Lapangan 1 = Rp40000/jam");
                    System.out.println("Lapangan 2 = Rp40000/jam");
                    System.out.println("Lapangan 3 = Rp40000/jam");
                    break;

                case 2:
                    System.out.println("\n=== BOOKING LAPANGAN ===");

                    System.out.print("Nama: ");
                    String nama = input.next();

                    System.out.print("Lapangan (1-3): ");
                    int lapangan = input.nextInt();

                    System.out.print("Tanggal (DD/MM/YYYY): ");
                    String tanggal = input.next();

                    System.out.print("Jam mulai (8-21): ");
                    int mulai = input.nextInt();

                    System.out.print("Jam selesai (9-22): ");
                    int selesai = input.nextInt();

                    // Validasi input
                    if (lapangan < 1 || lapangan > 3 ||
                        mulai < 8 || mulai >= 22 ||
                        selesai > 22 || selesai <= mulai) {

                        System.out.println("Data tidak valid!");
                        break;
                    }

                    // Cek jadwal bentrok
                    boolean bentrok = false;

                    for (int i = 0; i < 20; i++) {
                        if (data[i].getAktif() &&
                            data[i].getLapangan() == lapangan &&
                            data[i].getTanggal().equals(tanggal) &&
                            mulai < data[i].getSelesai() &&
                            selesai > data[i].getMulai()) {

                            bentrok = true;
                        }
                    }

                    if (bentrok) {
                        System.out.println("Jadwal sudah dibooking!");
                        break;
                    }

                    // Harga semua lapangan sama
                    int harga = 40000;
                    int biaya = (selesai - mulai) * harga;
                    boolean berhasil = false;

                    // Simpan booking menggunakan setter
                    for (int i = 0; i < 20; i++) {
                        if (!data[i].getAktif() && !berhasil) {

                            data[i].setNama(nama);
                            data[i].setTanggal(tanggal);
                            data[i].setLapangan(lapangan);
                            data[i].setMulai(mulai);
                            data[i].setSelesai(selesai);
                            data[i].setBiaya(biaya);
                            data[i].setAktif(true);

                            System.out.println("\nBooking berhasil!");
                            System.out.println("ID Booking: " + (i + 1));
                            System.out.println("Nama: " + nama);
                            System.out.println("Lapangan: " + lapangan);
                            System.out.println("Tanggal: " + tanggal);
                            System.out.println("Jam: " + mulai + ":00 - " + selesai + ":00");
                            System.out.println("Total: Rp" + biaya);

                            berhasil = true;
                        }
                    }

                    if (!berhasil) {
                        System.out.println("Data booking penuh!");
                    }
                    break;

                case 3:
                    System.out.println("\n=== DATA BOOKING ===");

                    boolean ada = false;

                    for (int i = 0; i < 20; i++) {
                        if (data[i].getAktif()) {
                            System.out.println(
                                "ID: " + (i + 1) +
                                " | Nama: " + data[i].getNama() +
                                " | Lapangan: " + data[i].getLapangan() +
                                " | Tanggal: " + data[i].getTanggal() +
                                " | Jam: " + data[i].getMulai() + ":00 - " + data[i].getSelesai() + ":00" +
                                " | Rp" + data[i].getBiaya()
                            );
                            ada = true;
                        }
                    }

                    if (!ada) {
                        System.out.println("Belum ada booking.");
                    }
                    break;

                case 4:
                    System.out.println("\n=== BATALKAN BOOKING ===");
                    System.out.print("Masukkan ID Booking: ");
                    int id = input.nextInt();

                    if (id >= 1 && id <= 20) {
                        if (data[id - 1].getAktif()) {
                            data[id - 1].setAktif(false);
                            System.out.println("Booking berhasil dibatalkan!");
                        } else {
                            System.out.println("ID tidak ditemukan!");
                        }
                    } else {
                        System.out.println("ID tidak valid!");
                    }
                    break;

                case 5:
                    System.out.println("Terima kasih!");
                    break;

                default:
                    System.out.println("Menu tidak tersedia!");
            }
        }

        input.close();
    }
}
