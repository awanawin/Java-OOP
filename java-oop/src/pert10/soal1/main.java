package pert10.soal1;
class animal1 {
    void animalSound(){
        System.out.println("Hewan itu bersuara");
    }
    }
    class cat extends animal1 {
        @Override
        void animalSound(){
        System.out.println("kucing bersuara : miaw");
        
    }
}
    class tiger extends animal1 {
        @Override
        void animalSound(){
            System.out.println("tiger Bersuara : Rawwrrrrrrr");
        }
    
}
public class main{
    public static void Main (String[]args){
        animal1 a1 = new animal1();
        animal1 a2 = new cat();
        animal1 a3 = new tiger();

        a1.animalSound();
        a2.animalSound();
        a3.animalSound();
    }
}