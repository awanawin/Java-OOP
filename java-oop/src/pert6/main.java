package pert6;

public class main {
 public static void Main(String[] args) {
    soal2 s2 = new soal2(null, 0);
    s2.setnomorRekening("123456");
    s2.setsaldo(-120);
    System.out.println("Nomor rekening : "+ s2.getnomorRekening());
    System.out.println("saldo : " + s2.getsaldo());
 }   
}
