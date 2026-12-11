import java.time.LocalDate;

public class Makanan extends Produk {
    private LocalDate tanggalKadaluarsa;

    public Makanan(String nama, double harga, int stok, LocalDate tanggalKadaluarsa) {
        super(nama, harga, stok);
        this.tanggalKadaluarsa = tanggalKadaluarsa;
    }

    public LocalDate getTanggalKadaluarsa() {
        return tanggalKadaluarsa;
    }

    public void setTanggalKadaluarsa(LocalDate tanggalKadaluarsa) {
        this.tanggalKadaluarsa = tanggalKadaluarsa;
    }

    @Override
    public boolean bisaDibeli() {
        return super.bisaDibeli() && !tanggalKadaluarsa.isBefore(LocalDate.now());
    }

    @Override
    public void infoProduk() {
        super.infoProduk();
        System.out.println("Kadaluarsa : " + tanggalKadaluarsa);
    }
}
