public class Herbivora extends Animal {
    private String pakanUtama;

    public Herbivora(String nama, int umur, String jenis, String habitat, String keunikan, String pakanUtama) {
        super(nama, umur, jenis, habitat, keunikan);
        this.pakanUtama = pakanUtama;
    }

    private double hitungPakanKg() {
        return getUmur() * 1.5;
    }

    @Override
    public void makan() {
        System.out.printf("-> [Herbi] %s memakan tumbuhan (%s), estimasi pakan %.1f kg/hari.%n",
            nama, pakanUtama, hitungPakanKg());
    }

    @Override
    public void aktivitasKhusus() {
        System.out.println("-> [Herbi] " + nama + " merumput di " + getHabitat()
            + " dengan keunikan: " + getKeunikan());
    }
}
