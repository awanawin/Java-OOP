package pert6;

public class soal3 {
    private String namaProduk;
    private double harga;
    private int stok;

    public soal3(String namaProduk, double harga, int stok){
        this.namaProduk = namaProduk;
        this.harga = harga;
        this.stok = stok;
    }
    public void tambahjumlah (int tambahjumlah){
        this.stok+=tambahjumlah;
    }
    public void kurangjumlah (int kurangjumlah){
        this.stok-=kurangjumlah;
    }
    public void tampilkanInfo(){
        System.out.println("Produk:"+namaProduk);
        System.out.println("harga:"+harga);
        System.out.println("stok:"+stok);
    }
}
