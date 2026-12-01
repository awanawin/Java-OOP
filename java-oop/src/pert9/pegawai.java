package pert9;

class pegawai {
    public String nama;
    public int gajipokok;
    public int hari;

     public void setNama(String nama) {
        this.nama = nama;
    }
    public String getNama(){
        return nama;
    }
    public void setGajipokok(int gajipokok){
        this.gajipokok = 1200000;
    }
    public int getGajipokok(){
        return gajipokok;
    }
     public void setHari(int hari) {
        this.hari = hari;
    }
    public int getHari(){
        return hari;
    }

    public int hitunggaji(){
        return hari*gajipokok;
    }
}
class pegawaitetap extends pegawai{
    public int bonus;
    public int jumlahprojek;
    public void setBonus(int bonus) {
        this.bonus = 50000;
    }
    public int bonus(){
        return bonus;
    }
    public void setJumlahprojek(int jumlahprojek){
        this.jumlahprojek = jumlahprojek;
    }
    public int getjumlahprojek(){
        return jumlahprojek;
    }
    public int jumlahbonus(){
        return bonus*jumlahprojek;
    }
    @Override
     public int hitunggaji(){
        return hari*gajipokok*jumlahbonus();
    }
}
class pegawaikontrak extends pegawai{
    public int bonus;
    public int jumlahprojek;
    public void setBonus(int bonus) {
        this.bonus = 30000;
    }
    public int bonus(){
        return bonus;
    }
    public void setJumlahprojek(int jumlahprojek){
        this.jumlahprojek = jumlahprojek;
    }
    public int getjumlahprojek(){
        return jumlahprojek;
    }
    public int jumlahbonus(){
        return bonus*jumlahprojek;
    }
    @Override
     public int hitunggaji(){
        return hari*gajipokok*jumlahbonus();
    }
}
