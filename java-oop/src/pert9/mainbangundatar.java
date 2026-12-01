package pert9;

import java.util.Scanner;

public class mainbangundatar {
        public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        persegi prg = new persegi();
        segitiga segi = new segitiga();
        lingkaran lg = new lingkaran();
    System.out.println("1.luas lingkaran");
    System.out.println("2. luas persegi");
    System.out.println("3.luas segitiga");
    System.out.print("pilih 1/2/3   : ");
     int pilihan = input.nextInt();
            input.nextLine();
        switch(pilihan){
            case 1:
        System.out.println("jari jari   : ");
        Double r = input.nextDouble(); 
        lg.setr(r);
        lg.luas();
        lg.tampilkanInfo();
            break;
             case 2:
        System.out.println("sisi  : ");
        Double sisi = input.nextDouble(); 
        prg.setSisi(sisi);
        prg.luas();
        prg.tampilkanInfo();
             break;
             case 3:
        System.out.println("alas   : ");
        Double alas = input.nextDouble(); 
        segi.setAlas(alas);
        System.out.println("tinggi   : ");
        Double tinggi = input.nextDouble(); 
        segi.setTinggi(tinggi);
        segi.luas();
        segi.tampilkanInfo();
        break;
}
input.close();
}
}

