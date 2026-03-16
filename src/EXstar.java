import java.awt.*;
class starpanel extends Panel{
    public void paint(Graphics g){
        g.fillOval(50,60,120,120);
        g.fillOval(40,50,90,90);
        for (int i = 0; i < 300; i++) {
            g.setColor(new Color((int) (Math.random()*255),(int) (Math.random()*255),(int) (Math.random()*255)));
            g.drawString("*",(int) (Math.random()*1440),(int)(Math.random()*900));
        }
    }
}
public class EXstar {
    public static void main(String[] args) {
        Frame frame = new Frame();
        frame.setSize(1440,900);
        frame.setBackground(Color.black);
        frame.setLocationRelativeTo(null);
        starpanel st =new starpanel();
        frame.add(st);
        frame.setVisible(true);
    }
}
