public class Karnivora extends Animal {
    private double kecepatanLari;

    public Karnivora(String nama, int umur, String jenis, String habitat, String keunikan, double kecepatanLari) {
        super(nama, umur, jenis, habitat, keunikan);
        this.kecepatanLari = kecepatanLari;
    }

    private double hitungJarakBerburu() {
        return kecepatanLari * 0.4;
    }

    @Override
    public void makan() {
        System.out.printf("-> [Karni] %s memakan daging di %s (kecepatan lari %.1f km/jam).%n",
            nama, getHabitat(), kecepatanLari);
    }

    @Override
    public void aktivitasKhusus() {
        System.out.printf("-> [Karni] %s berburu sejauh %.1f km dengan keunikan: %s%n",
            nama, hitungJarakBerburu(), getKeunikan());
    }
}
