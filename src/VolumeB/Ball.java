package VolumeB;

import javax.swing.*;
import java.awt.*;

//4.小球移动
//在500×600像素的窗口中，
//实现一个黄色实心圆球（直径20像素）的循环向右(下)匀速移动，
//移动出界面以后，要循环移动。
public class Ball {
    public static void main(String[] args) {
        JFrame w = new JFrame();
        w.setSize(500,600);
        w.setLocationRelativeTo(null);
        w.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        BallPanel bp = new BallPanel();
        Thread t = new Thread(bp);
        t.start();
        w.add(bp);
        w.setVisible(true);
    }
}
class BallPanel extends JPanel implements Runnable {
int x = 0,y = 0;
public void paint(Graphics g){
    super.paint(g);
    g.setColor(Color.yellow);
    g.fillOval(x,y,20,20);
}
    @Override
    public void run() {
        while (true) {
            y++;
            if (y>540){
                y = 0;
            }

            try {
                Thread.sleep(10);
            } catch (Exception e) {
                e.printStackTrace();
            }

            repaint();
        }
    }
}