import java.util.Scanner;

public class KonversiSuhu {
    public static void main(String[] args) {
        float celcius;
        double reamur;
        double reamurIntDiv;

        Scanner kdb = new Scanner(System.in);

        System.out.print("Suhu dalam celcius : ");
        celcius = kdb.nextFloat();

        // Rumus konversi benar menggunakan desimal (0.8 atau 4.0 / 5.0)
        reamur = 0.8 * celcius;
        System.out.println("Reamur (0.8 * celcius) = " + reamur);

        // Demonstrasi integer division (4 / 5 menghasilkan 0 dalam int)
        reamurIntDiv = (4 / 5) * celcius;
        System.out.println("Reamur (4/5 * celcius, integer division) = " + reamurIntDiv);

        kdb.close();
    }
}
