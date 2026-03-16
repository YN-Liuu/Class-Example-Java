import java.awt.*;

class SnowPanel extends Panel implements Runnable{
    int[] arrayx= new int[300];
    int[] arrayy= new int[300];
    int[] f = new int[300];
    SnowPanel(){
        for (int i = 0; i < 300; i++) {
            arrayx[i] = (int)(Math.random()*1440);
            arrayy[i] = (int)(Math.random()*900);
            f[i] = (int)(Math.random()*50);
        }
    }
    public void paint(Graphics g){
        for (int i = 0; i < 300; i++) {
            g.setColor(Color.white);
            g.setFont(new Font("",0,f[i]));
            g.drawString("*",arrayx[i],arrayy[i]);
        }
    }
    public void run() {
        while(true){
            for (int i = 0; i < 300; i++) {
                arrayy[i]++;
                if(arrayy[i]>900){
                    arrayy[i]=0;
                }
            }
            try {
                Thread.sleep(30);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            repaint();
        }
    }
}
public class Snow2 {
    public static void main(String[] args) {
        Frame frame = new Frame();
        frame.setSize(1440,900);
        frame.setBackground(Color.black);
        SnowPanel sp = new SnowPanel();
        frame.add(sp);
        Thread t = new Thread(sp);
        t.start();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
