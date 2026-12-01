package pert8;

class buah{
    public void print_fruit(){
        System.out.println("Jenis jenis buah buahan dibawah ini : ");
    }
}

class mangga extends buah {
    public void print_mangga(){
        System.out.println("jenis jenis mangga : ");
    }
} 

class arummanis extends mangga {
    public void print_arummanis(){
        System.out.println("harga mangga arummanis : RP 20.000");
    }
}

class apel extends mangga {
    public void print_apel(){
        System.out.println("harga mangga apel : RP 20.000");
    }
}


class fruits {
    public static void main(String[] args) {
        arummanis am = new arummanis();
        apel ap = new apel();
        am.print_fruit();
        am.print_mangga();
        am.print_arummanis();
        ap.print_apel();


    }
}