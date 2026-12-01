package pert9;

public class Main {
    public static void main(String[] args) {

        // Pegawai Biasa
        pegawai p = new pegawai();
        p.setNama("Budi");
        p.setGajipokok(1200000); 
        p.setHari(20);

        System.out.println("=== Pegawai Biasa ===");
        System.out.println("Nama : " + p.getNama());
        System.out.println("Gaji Pokok : " + p.getGajipokok());
        System.out.println("Hari Kerja : " + p.getHari());
        System.out.println("Total Gaji : " + p.hitunggaji());


        // Pegawai Tetap
        pegawaitetap pt = new pegawaitetap();
        pt.setNama("Andi");
        pt.setGajipokok(1200000);
        pt.setHari(22);
        pt.setBonus(50000);
        pt.setJumlahprojek(3);

        System.out.println("\n=== Pegawai Tetap ===");
        System.out.println("Nama : " + pt.getNama());
        System.out.println("Gaji Pokok : " + pt.getGajipokok());
        System.out.println("Hari Kerja : " + pt.getHari());
        System.out.println("Jumlah Projek : " + pt.getjumlahprojek());
        System.out.println("Bonus per Projek : " + pt.bonus());
        System.out.println("Total Bonus : " + pt.jumlahbonus());
        System.out.println("Total Gaji : " + pt.hitunggaji());


        // Pegawai Kontrak
        pegawaikontrak pk = new pegawaikontrak();
        pk.setNama("Siti");
        pk.setGajipokok(1200000);
        pk.setHari(18);
        pk.setBonus(30000);
        pk.setJumlahprojek(2);

        System.out.println("\n=== Pegawai Kontrak ===");
        System.out.println("Nama : " + pk.getNama());
        System.out.println("Gaji Pokok : " + pk.getGajipokok());
        System.out.println("Hari Kerja : " + pk.getHari());
        System.out.println("Jumlah Projek : " + pk.getjumlahprojek());
        System.out.println("Bonus per Projek : " + pk.bonus());
        System.out.println("Total Bonus : " + pk.jumlahbonus());
        System.out.println("Total Gaji : " + pk.hitunggaji());
    }
}
