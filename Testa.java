import java.awt.*;
import java.util.*;
import javax.swing.*; //Specifikt för JFrame


//Testar att använda JFrame istället

public class Testa{

    public String title = "hej";
    public int height = 200;
    public int width=300;

    
    public Testa(String title, int height, int width){
        this.title = title;
        this.height = height;
        this.width = width;

        JFrame frame = new JFrame(title);
        frame.setSize(width, height);

    }

    public static void main(String[] args){
         String title = "hej";
         int height = 400;
         int width=600;
        Color backColor = new Color(200, 50, 150);      //Bakgrundsfärg

        JPanel panel = new JPanel();        //skapar panelen/fönstrets funktioner
        panel.setBackground(backColor);

        JFrame frame = new JFrame(title);   //Skapar fönstret
        frame.setSize(width, height);       //väljer storleken

        frame.setContentPane(panel);        
        frame.setVisible(true);

    }
}