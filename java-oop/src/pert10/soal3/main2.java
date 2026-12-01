package pert10.soal3;
class animal1 {
    void animalSound(){
        System.out.println("Hewan itu bersuara");
    }
    }
    class cat extends animal1 {
        @Override
        void animalSound(){
            System.out.println("Bersuara : Miawww");
        }
    }
    class dog extends animal1 {
        @Override
        void animalSound(){
            System.out.println("Bersuara : Augggg");
        }
    
}
class tiger extends animal1 {
        @Override
        void animalSound(){
            System.out.println("Bersuara : Rawrrrrrrrrrrrrrrrrrr");
        }
}
public class main2{
    public static void main(String[] args) {
      animal1[] array = {
            new cat(),
            new tiger(),
            new dog(),
            new animal1()
        };

        for (animal1 a : array) {
            a.animalSound();
        }
    }
    }


