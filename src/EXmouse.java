import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class EXmouse {
    public static void main(String[] args) {
        Frame w  = new Frame();
        w.setSize(300,400);
        MovePanel mbp = new MovePanel();
        w.add(mbp);
        mbp.addMouseMotionListener(mbp);
        w.addWindowListener(new CloseWin());
        w.setVisible(true);
    }
}
class MovePanel extends Panel implements MouseMotionListener{
    int x  = 30;
    int y = 30;
    public void paint(Graphics g){
        g.setColor(Color.magenta);
        g.fillOval(x,y,30,30);
    }
    public void mouseDragged(MouseEvent e){
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        x = e.getX();
        y = e.getY();
        repaint();
    }
}

class CloseWin extends WindowAdapter{
    public void windowClosing(WindowEvent e){
        System.exit(0);
    }
}