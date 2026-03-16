import java.awt.*;
class TanBallPanel extends Panel implements Runnable{
    int x = 30;
    int y = 30;
    int flag = 0;
    int t = 0;
    public void paint(Graphics g){
        if (flag == 0){
            g.setColor(Color.pink);
        }
        if (flag == 1){
            g.setColor(Color.magenta);
        }
        if (flag == 2){
            g.setColor(Color.gray);
        }
        if (flag == 3){
            g.setColor(Color.blue);
        }
        g.fillOval(x,y,40,40);
    }

    @Override
    public void run() {
        int i;
        while (true){
            t++;
            if (x>363){
                if (flag==0){
                    flag = 1;
                }else{
                    flag = 2;
                }
            }
            if (y>341){
                if (flag ==1){
                    flag = 2;
                }else{
                    flag = 3;
                }
            }
            if (x<0){
                if (flag ==2){
                    flag = 3;
                }else{
                    flag = 0;
                }
            }
            if (y<0){
                if (flag == 3){
                    flag = 0;
                }else{
                    flag = 1;
                }
            }
            i = 3-(t/100);
            if (flag==0){
                x+=i;
                y+=i;
            }
            if (flag==1){
                x-=i;
                y+=i;
            }
            if (flag==2){
                x-=i;
                y-=i;
            }
            if (flag==3){
                x+=i;
                y-=i;
            }
            try {
                Thread.sleep(t);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            if (t>220){
                break;
            }
            repaint();
        }
    }
}
public class EXTanBall {
    public static void main(String[] args) {
        Frame frame = new Frame();
        frame.setSize(400,400);
        TanBallPanel tbp = new TanBallPanel();
        frame.add(tbp);
        Thread t = new Thread(tbp);
        t.start();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}