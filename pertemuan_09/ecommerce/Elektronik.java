public class Elektronik extends Produk {
    private int garansi; // bulan

    public Elektronik(String nama, double harga, int stok, int garansi) {
        super(nama, harga, stok);
        this.garansi = garansi;
    }

    public int getGaransi() {
        return garansi;
    }

    public void setGaransi(int garansi) {
        this.garansi = garansi;
    }

    @Override
    public void infoProduk() {
        super.infoProduk();
        System.out.println("Garansi : " + garansi + " bulan");
    }
}
