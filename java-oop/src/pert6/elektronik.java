package pert6;

public class elektronik extends soal3 {
    private String garansi;
    

    public elektronik(String namaProduk, double harga, int stok,String garansi){
       super(namaProduk,harga,stok);
        this.garansi = garansi;
    }
   
      public String getgaransi(){
        return this.garansi;
    }
    public void setgaransi(String garansi){
        this.garansi= garansi;
    }
    @Override
    public void tambahjumlah (int tambahjumlah){
        super.tambahjumlah(tambahjumlah);
    }
    @Override
    public void kurangjumlah (int kurangjumlah){
        super.kurangjumlah(kurangjumlah);
    }
    @Override
    public void tampilkanInfo(){
       super.tampilkanInfo();
        System.out.println("garansi : " + garansi);
    }
}
