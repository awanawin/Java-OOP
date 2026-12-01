package pert8;

class person {
}
class ahmad extends person{
}
class solih extends person{
}
class darmawann extends solih{
public static void main(String[] args) {
    person p = new person();
    ahmad a = new ahmad();
    solih s = new solih();

    System.out.println(p instanceof person);
    System.out.println(a instanceof ahmad);
    System.out.println(s instanceof solih);
}
}