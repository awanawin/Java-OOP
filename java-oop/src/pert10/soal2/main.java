package pert10.soal2;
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
public class main{
    public static void Main(String[] args) {
        animal1 a1 = new animal1();
        animal1 a2 = new cat();
        animal1 a3 = new dog();
        animal1 a4 = new tiger();

        a1.animalSound();
        a2.animalSound();
        a3.animalSound();
        a4.animalSound();
    }
}

