public class Hewan {
    private String nama;
    private int usia;

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getNama() {
        return nama;
    }

    public void setUsia(int usia) {
        this.usia = usia;
    }

    public int getUsia() {
        return usia;
    }

    public void tampilkanInfo() {
        System.out.println("Nama hewan : " + getNama());
        System.out.println("Usia hewan : " + getUsia());
    }
}
