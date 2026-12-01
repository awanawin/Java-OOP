package projekAkhir;

public class DataOlahraga {
    private String nama;
    private String jenisOlahraga;
    private double beratBadan;
    private double durasi;
    private double kalori;

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setJenisOlahraga(String jenisOlahraga) {
        this.jenisOlahraga = jenisOlahraga;
    }

    public void setBeratBadan(double beratBadan) {
        this.beratBadan = beratBadan;
    }

    public void setDurasi(double durasi) {
        this.durasi = durasi;
    }

    public void setKalori(double kalori) {
        this.kalori = kalori;
    }
    
    public String getNama() {
        return nama;
    }

    public String getJenisOlahraga() {
        return jenisOlahraga;
    }

    public double getBeratBadan() {
        return beratBadan;
    }

    public double getDurasi() {
        return durasi;
    }

    public double getKalori() {
        return kalori;
    }

    public void frame(){
       
    }
    class bbideal extends DataOlahraga {
    private double beratBadan;
    private double tinggiBadan;
    private String jenisKelamin;
    private double beratIdeal;

    public void setTinggiBadan(double tinggiBadan) {
        this.tinggiBadan = tinggiBadan;
    }
    @Override
    public void setBeratBadan(double beratBadan) {
        this.beratBadan = beratBadan;
    }
     @Override
      public double getBeratBadan() {
        return beratBadan;
    }
    public void setJenisKelamin(String jenisKelamin) {
        this.jenisKelamin = jenisKelamin;
    }

    public double getTinggiBadan() {
        return tinggiBadan;
    }

    public String getJenisKelamin() {
        return jenisKelamin;
    }

    public double hitungBeratIdeal() {
        if (jenisKelamin.equalsIgnoreCase("pria")) {
            beratIdeal = (tinggiBadan - 100/ beratBadan) * 0.9;
        } else if (jenisKelamin.equalsIgnoreCase("wanita")) {
            beratIdeal = (tinggiBadan - 100/ beratBadan) * 0.85;
        } else {
            beratIdeal = 0;
        }
        return beratIdeal;
    }

    public void tampilkanHasilideal() {
        System.out.println("\n=== Hasil Cek Berat Badan Ideal ===");
        System.out.println("Nama           : " + getNama());
        System.out.println("Jenis Kelamin  : " + jenisKelamin);
        System.out.println("Tinggi Badan   : " + tinggiBadan + " cm");
        System.out.println("Berat Badan    : " + getBeratBadan() + " kg");
        System.out.println("Berat Ideal    : " + beratIdeal + " kg");

        if (getBeratBadan() == 0 || beratIdeal == 0) {
            System.out.println("Data tidak valid.");
        } else if (getBeratBadan() > beratIdeal + 2) {
            System.out.println("Status: Berat badan berlebih.");
        } else if (getBeratBadan() < beratIdeal - 2) {
            System.out.println("Status: Berat badan kurang.");
        } else {
            System.out.println("Status: Berat badan ideal");
        }
    }
}
    class bmi extends DataOlahraga{
         private double beratBadan;
         private double tinggiBadan;
         public void setTinggiBadan(double tinggiBadan) {
         this.tinggiBadan = tinggiBadan;
         }
         public double getTinggiBadan() {
         return tinggiBadan;
         }
          @Override
         public void setBeratBadan(double beratBadan) {
         this.beratBadan = beratBadan;
         }
          @Override
         public double getBeratBadan() {
         return beratBadan;
         }
         public double hitungBMI() {
         return getBeratBadan() / Math.pow(tinggiBadan / 100, 2);
         }
         public void tampilkanBMI() {
        double bmi = hitungBMI();
        System.out.println("\n=== Hasil BMI ===");
        System.out.println("Nama : " + getNama());
        System.out.println("Berat : " + getBeratBadan() + " kg");
        System.out.println("Tinggi : " + tinggiBadan + " cm");
        System.out.println("BMI : " + String.format("%.2f", bmi));

        if (bmi < 18.5) System.out.println("Status: Kurang");
        else if (bmi < 25) System.out.println("Status: Normal");
        else if (bmi < 30) System.out.println("Status: Berlebih");
        else System.out.println("Status: Obesitas");
    }

    }
}

