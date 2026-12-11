import java.util.Scanner;

public class MainHewan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Kucing kcg = new Kucing();

        System.out.print("Nama hewan : ");
        String nama = input.nextLine();
        kcg.setNama(nama);

        System.out.print("Usia hewan : ");
        int usia = input.nextInt();
        kcg.setUsia(usia);

        kcg.tampilkanInfo();
        kcg.bersuara();

        input.close();
    }
}
