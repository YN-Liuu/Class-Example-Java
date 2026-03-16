import java.awt.*;

class Mypanel2 extends Panel{
    public void paint(Graphics g) {
        g.setColor(Color.red);
        g.drawLine(10,10,10,100);
        g.setColor(Color.blue);
        g.drawLine(10,100,100,100);
        g.setColor(Color.GREEN);
        g.drawLine(100,100,100,10);
        g.setColor(Color.gray);
        g.drawLine(10,10,100,10);
        g.setColor(Color.magenta);
        g.drawLine(10,10,100,100);
        g.setColor(Color.orange);
        g.drawLine(10,100,100,10);
    }
}
public class EX4_3 {
    public static void main(String[] args) {
        Frame frame = new Frame();
        frame.setSize(800,600);
        Mypanel2 mypanel2 = new Mypanel2();
        frame.add(mypanel2);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
