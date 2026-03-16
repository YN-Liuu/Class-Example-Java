import java.awt.*;
import java.awt.event.*;

public class EXballGame {
    public static void main(String[] args) {
        Frame w  = new Frame();
        w.setSize(500,500);
        w.setTitle("弹球游戏");
        w.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
        EXballGamePanel bgp = new EXballGamePanel();
        w.add(bgp);
        w.addKeyListener(bgp);
        bgp.addKeyListener(bgp);
        Thread t = new Thread(bgp);
        t.start();
        w.setLocationRelativeTo(null);
        w.setVisible(true);
    }
}
class EXballGamePanel extends Panel implements Runnable, KeyListener {
    int x = 30;
    int y = 30;
    int xp = 200;
    int yp =454;
    int w = 70;
    int h = 8;
    boolean flag = true;

    public void paint(Graphics g) {
        g.setColor(Color.MAGENTA);
        g.fillOval(x, y, 30, 30);
        g.setColor(Color.blue);
        g.fillRect(xp,yp,w,h);
        if (flag ==false){
            g.setFont(new Font("",Font.BOLD,50));
            g.setColor(Color.red);
            g.drawString("GAME OVER",90,210);
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode()==37||e.getKeyChar()=='a'){
            xp-=10;
        }
        if (e.getKeyCode()==38||e.getKeyChar()=='d'){
            xp+=10;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }

    @Override
    public void run() {
        int ix = 2;
        int iy = 4;

        while (true) {
            if (y+20>=yp){
                if (x+20>=xp&&x<=xp+w){
                    iy = -iy;
                }else {
                    y+=40;
                    flag = false;
                    break;
                }
            }
            if (x < 0 || x > 462) {
                ix = -ix;
            }
            if (y < 0) {
                iy = -iy;
            }
            x += ix;
            y += iy;
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            repaint();
        }
    }
}