import java.awt.*;
class pigPanel extends Panel{
    public void paint(Graphics g){
        for (int i = 0,j = 0; i < 5; i++) {
            g.drawOval(50+i,50+i,450-j,350-j);
            j+=2;
        }
        g.setColor((new Color(255, 226, 219)));
        g.fillOval(55,55,440,340);
        g.setColor(Color.BLACK);
        g.fillOval(180,125,80,80);
        g.fillOval(300,125,80,80);
        g.setColor(Color.white);
        g.fillOval(200,135,60,60);
        g.fillOval(300,135,60,60);//白色眼睛

        g.setColor(Color.black);
        g.fillOval(195,152,30,30);
        g.fillOval(299,152,30,30);

        g.setColor(new Color(248, 200, 198));
        g.fillOval(215,200,120,80);
        g.setColor(Color.white);
        g.fillOval(245,230,20,20);
        g.fillOval(285,230,20,20);
        g.setColor(Color.red);
        for (int i = 0; i < 6; i++) {
            g.drawArc(253,320+i,60,40,0,180);
        }
        for (int i = 0; i < 6; i++) {
            g.drawLine(110+i*10,245,130+10*i,265);
        }
        for (int i = 0; i < 6; i++) {
            g.drawLine(370+i*10,245,390+10*i,265);
        }
    }
}
public class EXpig {
    public static void main(String[] args) {
        Frame f = new Frame();
        f.setSize(600,600);
        f.setTitle("小猪头");
        pigPanel pigPanel = new pigPanel();
        f.add(pigPanel);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
}
