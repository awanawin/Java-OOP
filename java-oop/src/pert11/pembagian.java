package pert11;

import java.util.InputMismatchException;
import java.util.Scanner;

public class pembagian{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        while (true) {
            try {
                System.out.print("masukan angka pertama : ");
                int a1 = input.nextInt();
                
                System.out.print("masukan angka kedua : ");
                int a2 = input.nextInt();
                
                double hasil = a1 / a2;
                System.out.println("hasilnya adalah " + hasil);
                 input.close();
                break;
                
                
            } catch (ArithmeticException e) {
                System.out.println("Tidak bisa membagi dengan nol!");

            } catch (InputMismatchException e) {
                System.out.println("Input harus berupa angka!");
                input.nextLine(); 
            }
        }
        System.out.println("Program selesai dijalankan.");
    }
    
}