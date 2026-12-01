package pert8;

class employe {
    int salary = 8000000;

    
}
class lecturer extends employe{
    int benefits = 5000000;
}

class shift extends employe{
    int jamkerja = 1;
}

public class main {
    public static void Main (String args[]){
        lecturer e1 = new lecturer();
        shift s1 = new shift();
        System.out.println("Lecturer in EUE");
        System.out.println("salary  :" +e1.salary + "\nbenefit : "+e1.benefits + "\nshift : "+s1.jamkerja);
    }
}