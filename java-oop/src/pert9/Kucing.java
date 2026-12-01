package pert9;

class hewan {
    public String nama;
    public int usia;

   public void setNama(String nama) {
        this.nama = nama;
    }
    public String getnama(){
        return nama;
    }
    public void setusia(int usia){
        this.usia = usia;
    }
    public int getusia(){
        return usia;
    }
    public void tampilkanInfo(){
        System.out.println("nama hewan  :" +getnama());
        System.out.println("usia hewan  :" +getusia());
    }
}
    
public class Kucing extends hewan{
    public void bersuara(){
            System.out.println(" bersuara   : miawwwwwwwwwwwwwwwwwww!!!!!!!!!!");
    }
}
