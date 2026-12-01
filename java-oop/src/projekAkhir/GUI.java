package projekAkhir;

import java.awt.BorderLayout;
import java.awt.Dimension;

import javax.swing.JFrame;



public class GUI {
    public static void main(String[] args){
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(new Dimension(250,200));
        frame.setTitle("Healhty Person");
        frame.setLayout(new BorderLayout());

        
        frame.setVisible(true);  
    }
    
}
