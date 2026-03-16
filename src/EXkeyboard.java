import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class EXkeyboard {
    public static void main(String[] args) {
        Frame w  = new Frame();
        w.setSize(300,400);
        keyPanel kbp = new keyPanel();
        kbp.addKeyListener(kbp);
        w.addKeyListener(kbp);
        w.addWindowListener(new CloseWin());
        w.add(kbp);
        w.setLocationRelativeTo(null);
        w.setVisible(true);
    }
}
class keyPanel extends Panel implements KeyListener{
    int x = 30;
    int y =  30;
    public void paint(Graphics g){
        g.setColor(Color.red);
        g.fillOval(x,y,30,30);
    }
    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode()==65){
            x-=20;
        }
        if (e.getKeyCode()==87){
            y-=20;
        }
        if (e.getKeyCode()==68){
            x+=20;
        }
        if (e.getKeyCode()==83){
            y+=20;
        }
        repaint();
    }

    @Override
    public void keyReleased(KeyEvent e) {

    }
}
class WinClose extends WindowAdapter{
    public void windowClosing(WindowEvent e){
        System.exit(0);
    }
}