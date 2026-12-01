package pert11;

import java.util.Scanner;

public class array {
    public static void main(String[] args) {

        int[] data = {12, 39, 3, 1, 90};
        Scanner input = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan index array (0 - 4): ");
                int index = input.nextInt();

                System.out.println("Isi array pada index " + index + ": " + data[index]);
                input.close();
                break; 

            } 
            catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Error: Index di luar jangkauan! Array hanya memiliki index 0 - 4.\n");
            }
        }

        System.out.println("Program selesai dijalankan.");
    }
}