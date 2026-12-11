import java.util.Scanner;

// Superclass
class Reservasi {

    // Encapsulation
    private String nama;
    private String tanggal;
    private int lapangan;

    // Constructor
    public Reservasi() {
        nama = "";
        tanggal = "";
        lapangan = 0;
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
}

// Subclass - Inheritance
class Booking extends Reservasi {

    private int mulai;
    private int selesai;
    private int biaya;
    private boolean aktif;

    // Constructor
    public Booking() {
        super();
        mulai = 0;
        selesai = 0;
        biaya = 0;
        aktif = false;
    }

    // Setter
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

    // Static Variable
    static int hargaPerJam = 40000;

    // Menampilkan lapangan
    public static void tampilLapangan() {
        System.out.println("\n=== DAFTAR LAPANGAN ===");
        for (int i = 1; i <= 3; i++) {
            System.out.println("Lapangan " + i + " = Rp" + hargaPerJam + "/jam");
        }
    }

    // Call Frames - Simple Variables
    public static int hitungBiaya(int mulai, int selesai) {
        int durasi = selesai - mulai;
        int biaya = durasi * hargaPerJam;
        return biaya;
    }

    // Call Frames - Reference Variables
    public static boolean cekBentrok(Booking[] data, int lapangan, String tanggal, int mulai, int selesai) {
        for (int i = 0; i < data.length; i++) {
            Booking booking = data[i];
            if (booking.getAktif()
                && booking.getLapangan() == lapangan
                && booking.getTanggal().equals(tanggal)
                && mulai < booking.getSelesai()
                && selesai > booking.getMulai()) {
                return true;
            }
        }
        return false;
    }

    // Menyimpan booking
    public static void simpanBooking(Booking[] data, String nama, String tanggal, int lapangan, int mulai, int selesai, int biaya) {
        boolean berhasil = false;

        for (int i = 0; i < data.length; i++) {
            Booking booking = data[i];
            if (!booking.getAktif() && !berhasil) {
                booking.setNama(nama);
                booking.setTanggal(tanggal);
                booking.setLapangan(lapangan);
                booking.setMulai(mulai);
                booking.setSelesai(selesai);
                booking.setBiaya(biaya);
                booking.setAktif(true);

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
    }

    // Proses booking
    public static void prosesBooking(Booking[] data, Scanner input) {
        tampilLapangan();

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
        if (lapangan < 1 || lapangan > 3
            || mulai < 8 || mulai >= 22
            || selesai > 22 || selesai <= mulai) {
            System.out.println("Data tidak valid!");
            return;
        }

        // Cek jadwal bentrok
        if (cekBentrok(data, lapangan, tanggal, mulai, selesai)) {
            System.out.println("Jadwal sudah dibooking!");
            return;
        }

        // Menghitung biaya
        int biaya = hitungBiaya(mulai, selesai);

        // Menyimpan booking
        simpanBooking(data, nama, tanggal, lapangan, mulai, selesai, biaya);
    }

    // Melihat data booking
    public static void lihatBooking(Booking[] data) {
        System.out.println("\n=== DATA BOOKING ===");
        boolean ada = false;

        for (int i = 0; i < data.length; i++) {
            Booking booking = data[i];
            if (booking.getAktif()) {
                System.out.println(
                    "ID: " + (i + 1) +
                    " | Nama: " + booking.getNama() +
                    " | Lapangan: " + booking.getLapangan() +
                    " | Tanggal: " + booking.getTanggal() +
                    " | Jam: " + booking.getMulai() + ":00 - " + booking.getSelesai() + ":00" +
                    " | Rp" + booking.getBiaya()
                );
                ada = true;
            }
        }

        if (!ada) {
            System.out.println("Belum ada booking.");
        }
    }

    // Membatalkan booking
    public static void batalBooking(Booking[] data, Scanner input) {
        lihatBooking(data);

        System.out.print("Masukkan ID Booking: ");
        int id = input.nextInt();

        if (id >= 1 && id <= data.length) {
            Booking booking = data[id - 1];
            if (booking.getAktif()) {
                booking.setAktif(false);
                System.out.println("Booking berhasil dibatalkan!");
            } else {
                System.out.println("ID tidak ditemukan!");
            }
        } else {
            System.out.println("ID tidak valid!");
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Membuat array dan objek Booking
        Booking[] data = new Booking[20];
        for (int i = 0; i < data.length; i++) {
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
                    tampilLapangan();
                    break;
                case 2:
                    prosesBooking(data, input);
                    break;
                case 3:
                    lihatBooking(data);
                    break;
                case 4:
                    batalBooking(data, input);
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
