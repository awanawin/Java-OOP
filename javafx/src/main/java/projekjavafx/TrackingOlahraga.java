package projekjavafx;

import java.util.ArrayList;
import java.util.Scanner;

public class TrackingOlahraga {

    public static double kalori(double MET, double BeratBadan, double durasi){
        return MET * BeratBadan * durasi / 30;
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            DataOlahraga data = new DataOlahraga();
            DataOlahraga.bbideal ideal = new DataOlahraga().new bbideal();
            DataOlahraga.bmi bmi = new DataOlahraga().new bmi();
            
            
            System.out.println("== Selamat Datang di Aplikasi Tracking Calorie ==");
            System.out.print("Masukkan Nama: ");
            String nama = input.nextLine();
            data.setNama(nama);
            ideal.setNama(nama);
            bmi.setNama(nama);
            
            System.out.println("\nPilih Menu:");
            System.out.println("1. Hitung Kalori dari Olahraga");
            System.out.println("2. Daftar MET Olahraga");
            System.out.println("3. Cek Berat Badan Ideal");
            System.out.println("4. cek BMI");
            System.out.print("Masukkan pilihanmu (1/2/3/4): ");
            if (input.hasNextInt()) {
                int pilihan = input.nextInt();
                input.nextLine();
                switch (pilihan) {
                    case 1 -> {
                        System.out.print("Masukkan Jenis Olahraga: ");
                        String olahraga = input.nextLine();
                        data.setJenisOlahraga(olahraga);
                        
                        System.out.print("Masukkan Berat Badan (kg): ");
                        double bb = input.nextDouble();
                        data.setBeratBadan(bb);
                        ideal.setBeratBadan(bb);
                        
                        System.out.print("Masukkan Durasi (menit): ");
                        double durasi = input.nextDouble();
                        data.setDurasi(durasi);
                        
                        double MET;
                        MET = switch (olahraga.toLowerCase()) {
                            case "lari" -> 9.8;
                            case "jalan" -> 3.5;
                            case "renang" -> 8.0;
                            case "pushup" -> 7.0;
                            case "situp" -> 6.0;
                            default -> 5.0;
                        };
                        
                        double totalKal = kalori(MET, bb, durasi);
                        data.setKalori(totalKal);
                        
                        System.out.println("\n=== Hasil Perhitungan Kalori ===");
                        System.out.println("Nama : " + data.getNama());
                        System.out.println("Jenis Olahraga : " + data.getJenisOlahraga());
                        System.out.println("Kalori Terbakar : " + data.getKalori() + " call");
                    }
                    case 2 ->{ 
                     ArrayList <String> Met = new ArrayList<>();
                     Met.add("==Daftar MET Olahraga==");
                     Met.add ("Lari = 9.8");
                     Met.add("Jalan = 3.5");
                     Met.add("Renang = 8.0");
                     Met.add("Push up = 7.8");
                     Met.add("Sit up = 6.0");
                    
                    for (String item : Met) {
                     System.out.println(item);
                    }
                }         
                    case 3 -> {
                        System.out.print("Masukkan Jenis Kelamin (pria/wanita): ");
                        String jk = input.nextLine();
                        ideal.setJenisKelamin(jk);
                        
                        System.out.print("Masukkan Tinggi Badan (cm): ");
                        double tb = input.nextDouble();
                        ideal.setTinggiBadan(tb);
                        
                        System.out.print("Masukkan Berat Badan (kg): ");
                        double tt = input.nextDouble();
                        data.setBeratBadan(tt);
                        ideal.setBeratBadan(tt);
                        
                        ideal.hitungBeratIdeal();
                        ideal.tampilkanHasilideal();
                    }
                    case 4 -> {
                        System.out.print("Masukkan Tinggi Badan (cm): ");
                        double tb2 = input.nextDouble();
                        bmi.setTinggiBadan(tb2);
                        
                        System.out.print("Masukkan Berat Badan (kg): ");
                        double tt2 = input.nextDouble();
                        data.setBeratBadan(tt2);
                        bmi.setBeratBadan(tt2);
                        
                        bmi.hitungBMI();
                        bmi.tampilkanBMI();
                    }
                    default -> System.out.println("Pilihan tidak valid.");
                }
            }
            else{
                System.out.println("Input tidak valid.");
            }
        }
    }
    
}
