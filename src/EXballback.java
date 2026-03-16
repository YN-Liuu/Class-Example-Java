import javax.swing.*;
import java.awt.*;
class BallbackPanel extends Panel implements Runnable{
    int x = 30;
    int y = 30;
    public void paint(Graphics g){
        g.fillOval(x,y,20,20);
    }
    @Override
    public void run() {
        boolean flag = true;
        while (true){
            if (y==350){
                flag = false;
            }
            if (y<0){
                flag = true;
            }
            if (flag){
                y++;
            }else{
                y--;
            }
            try {
                Thread.sleep(1);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            repaint();
        }
    }
}
public class EXballback {
    public static void main(String[] args) {
        Frame frame = new Frame();
        frame.setSize(300,400);
        BallbackPanel bbp = new BallbackPanel();
        frame.add(bbp);
        Thread t = new Thread(bbp);
        t.start();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
