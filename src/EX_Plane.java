import javax.swing.*;
import java.awt.*;
class BallPanel extends Panel implements Runnable{
    int x = 30;
    int y = 30;
    public void paint(Graphics g){
        g.fillOval(x,y,180,180);
    }
    @Override
    public void run() {
        while (true){
            y++;
            if(y==400){
                y = 0;
            }
            try {
                Thread.sleep(5);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            repaint();
        }
    }
}
public class EX_Plane {
    public static void main(String[] args) {
        Frame frame = new Frame();
        frame.setSize(250,400);
        BallPanel ballPanel = new BallPanel();
        frame.add(ballPanel);
        Thread t = new Thread(ballPanel);
        t.start();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
