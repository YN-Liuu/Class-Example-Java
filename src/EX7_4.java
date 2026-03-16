import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class EX7_4 {
    public static void main(String[] args) {
        new WindowAdapterDemo();
    }
}
class WindowAdapterDemo extends WindowAdapter{
    Frame w = new Frame();
    public WindowAdapterDemo(){
        w.setSize(300,200);
        w.addWindowListener(this);
        w.setVisible(true);
    }
    public void windowClosing(WindowEvent e){
        System.exit(0);
    }
}