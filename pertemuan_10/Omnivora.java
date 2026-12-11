public class Omnivora extends Animal {
    private int jumlahJenisPakan;

    public Omnivora(String nama, int umur, String jenis, String habitat, String keunikan, int jumlahJenisPakan) {
        super(nama, umur, jenis, habitat, keunikan);
        this.jumlahJenisPakan = jumlahJenisPakan;
    }

    private int hitungSkorAdaptasi() {
        return jumlahJenisPakan * 5 + getUmur();
    }

    @Override
    public void makan() {
        System.out.println("-> [Omni] " + nama + " memakan tumbuhan dan daging ("
            + jumlahJenisPakan + " jenis pakan).");
    }

    @Override
    public void aktivitasKhusus() {
        System.out.println("-> [Omni] " + nama + " beradaptasi di " + getHabitat()
            + " (skor " + hitungSkorAdaptasi() + ") dengan keunikan: " + getKeunikan());
    }
}
