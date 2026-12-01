package pert11;
import java.util.Scanner;

public class parsing{
    public static int bacaangka() throws NumberFormatException {
        String angka;
        try(Scanner input = new Scanner(System.in)){
            System.out.print("Masukan angka : ");
            angka = input.nextLine();


        }
        return Integer.parseInt(angka);
    }
    public static void main(String[] args) {
        try {
            int angka = bacaangka();
            System.out.print("angka "+angka);
            
        } catch (NumberFormatException e) {
            System.out.print("NumberFromatExpention");
        }
    }
}
