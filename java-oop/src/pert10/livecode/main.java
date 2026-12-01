package pert10.livecode;
import java.util.ArrayList;

class animal1 {
    void animalSound(){
        System.out.println("Hewan itu bersuara");
    }
    }
    
public class main{
    public static void Main (String args []){
        ArrayList<animal1> listanimal1 = new ArrayList<>();

         listanimal1.add(new animal1());
         listanimal1.add(new cat());
         listanimal1.add(new dog());
         listanimal1.add(new tiger());
       
         for (animal1 h : listanimal1) {
            h.animalSound();
         }
    }
}