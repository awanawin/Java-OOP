package pert9;
import java.util.Scanner;

public class mainhewan {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            Kucing kcg = new Kucing();
            System.out.println("nama hewan    : ");
            String nama = input.nextLine();
            kcg.setNama(nama);
            System.out.print("usia hewan   : ");
            int usia = input.nextInt();
            kcg.setusia(usia);
            
            kcg.tampilkanInfo();
            kcg.bersuara();
        }
    }    
}

