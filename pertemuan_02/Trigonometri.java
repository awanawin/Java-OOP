import java.util.Scanner;

public class Trigonometri {
    public static void main(String[] args) {
        Scanner kdb = new Scanner(System.in);
        double x, derajat;

        System.out.print("x = ");
        x = kdb.nextDouble();

        System.out.print("sudut dalam derajat = ");
        derajat = kdb.nextDouble();

        // Method Math (Math.toRadians dan Math.tan)
        double radian = Math.toRadians(derajat);
        double y = x * Math.tan(radian);

        // Display method dan text formatting (%.2f)
        System.out.printf("tinggi menara = %.2f%n", y);

        kdb.close();
    }
}
