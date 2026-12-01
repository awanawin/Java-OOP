package pert6;

import java.util.Scanner;

public class main3{
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("masukan nama produk    : ");
            String namaProduk = input.nextLine();
            System.out.print("masukan harga produk    : ");
            double harga = input.nextDouble();
            System.out.print("masukan jumlah stok   : ");
            int stok = input.nextInt();
            soal3 s3 = new soal3(namaProduk,harga,stok);
            
            System.out.print("tambah produk : ");
            int a = input.nextInt();
            s3.tambahjumlah(a);
            s3.tampilkanInfo();
            System.out.print("kurang produk : ");
            int b = input.nextInt();
            s3.kurangjumlah(b);
            s3.tampilkanInfo();
        }
    }
    
}
