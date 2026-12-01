package pert6;

import java.util.Scanner;

public class main4{
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("masukan nama produk    : ");
            String namaProduk = input.nextLine();
            System.out.print("masukan harga produk    : ");
            double harga = input.nextDouble();
            System.out.print("masukan jumlah stok   : ");
            int stok = input.nextInt();
            System.err.print("garansi   :   ");
            String garansi = input.nextLine();
            elektronik ek = new elektronik (namaProduk,harga,stok,garansi);
            input.nextLine();
            
            System.out.print("tambah produk : ");
            int a = input.nextInt();
            ek.tambahjumlah(a);
            ek.tampilkanInfo();
            System.out.print("kurang produk : ");
            int b = input.nextInt();
            ek.kurangjumlah(b);
            ek.tampilkanInfo();
        }  
    }
    
}
