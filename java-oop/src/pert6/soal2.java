package pert6;
public class soal2 {
   private String nomorRekening;
   private double saldo;

   public soal2(String nomorRekening, double saldo){
        this.nomorRekening = nomorRekening;
        this.saldo = saldo;
   }
   public String getnomorRekening(){
        return this.nomorRekening;
    }
    public void setnomorRekening(String nomorRekening){
        this.nomorRekening = nomorRekening;
    }
    public double getsaldo(){
        return this.saldo;
    }
    public void setsaldo (double saldo){
        if (saldo > 0){
            this.saldo = saldo;
        } else{
            System.out.println("saldo tidak boleh negatif");
        }
    }
}
