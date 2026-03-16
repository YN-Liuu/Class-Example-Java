import java.awt.*;
class GuipPanel extends Panel{
    public void paint(Graphics g){
        setBackground(Color.white);
        Font font = new Font("隶书",Font.BOLD,32);
        g.setFont(font);
        g.drawString("玄武",250,50);

        g.setColor(new Color(100,100,10));
        g.fillOval(255,220,130,200);
        g.setColor(Color.white);
        g.fillOval(275,220,130,200);
        g.setColor((new Color(100,100,10)));
        g.fillOval(200,200,180,200);
        g.fillOval(265,140,50,80);

        g.fillOval(355,235,50,20);
        g.fillOval(180,230,50,20);
        g.fillOval(350,360,20,60);
        g.fillOval(210,360,20,60);


        g.setColor(Color.white);
        g.fillOval(270,150,15,15);
        g.fillOval(295,150,15,15);
        g.setColor(Color.black);
        g.fillOval(270,150,10,10);
        g.fillOval(295,150,10,10);

        g.setColor(Color.green);
        g.fillOval(210,210,160,180);
        g.setColor(Color.black);
        g.drawLine(270,260,310,260);
        g.drawLine(335,290,310,260);
        g.drawLine(270,260,245,290);
        g.drawLine(245,290,270,320);
        g.drawLine(270,320,310,320);
        g.drawLine(310,320,335,290);
        g.drawLine(270,260,245,225);
        g.drawLine(310,260,335,225);
        g.drawLine(245,290,210,290);
        g.drawLine(335,290,370,290);
        g.drawLine(270,320,245,375);
        g.drawLine(310,320,335,375);
    }
}
public class EXguigui {
    public static void main(String[] args) {
        Frame f = new Frame();
        f.setSize(600,600);
        f.setTitle("xuanwu");
        GuipPanel guipPanel = new GuipPanel();
        f.add(guipPanel);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
}
