package pert9;

class bangundatar {
    public double luas(){
        return 0;
    }
}
class persegi extends bangundatar{
    public double sisi;
    public void setSisi(double sisi) {
        this.sisi = sisi;
    }
    public Double getSisi(){
        return sisi;
    }
    @Override
    public double luas(){
        return sisi*sisi;
    }

    public void tampilkanInfo(){
        System.out.println("hasil :"+luas());
    }
    
}
class segitiga extends bangundatar{
    public double alas;
    public double tinggi;
    public void setAlas(double alas) {
        this.alas = alas;
    }
    public Double getAlas(){
        return alas;
    }
     public void setTinggi(double tinggi) {
        this.tinggi = tinggi;
    }
    public Double getTinggi(){
        return tinggi;
    }
    @Override
    public double luas(){
    return 0.5*alas*tinggi;
    }
     public void tampilkanInfo(){
        System.out.println("hasil :"+luas());
    }
}
class lingkaran extends bangundatar{
    public double r;
    public void setr(double r) {
        this.r = r;
    }
    public Double getr(){
        return r;
    }
    @Override
    public double  luas(){
        return 0.5*Math.PI*r;
    }
     public void tampilkanInfo(){
        System.out.println("hasil :"+luas());
    }
}

