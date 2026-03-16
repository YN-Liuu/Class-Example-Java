import java.awt.*;

class QQIconPanel extends Panel {
    public void paint(Graphics g) {
        setBackground(Color.white);
        Font font = new Font("隶书", Font.BOLD, 32);
        g.setFont(font);
        g.drawString("乐在沟通", 230, 70);
        //脚部
        g.setColor(new Color(255, 215, 0));
        g.fillOval(220, 350, 160, 17);
        // 主体
        g.setColor(Color.black);
        g.fillOval(220, 165, 160, 200); // 身体
        // 肚子
        g.setColor(Color.white);
        g.fillOval(240, 214, 120, 140);
        // 头部
        g.setColor(Color.black);
        g.fillOval(230, 100, 140, 140);
        // 眼睛
        g.setColor(Color.white);
        g.fillOval(270, 140, 20, 30);  // 左眼
        g.fillOval(310, 140, 20, 30);  // 右眼
        // 眼珠
        g.setColor(Color.black);
        g.fillOval(277, 147, 10, 15);
        g.drawArc(312,153,20,15,70,80);
        g.drawArc(312,154,20,15,70,80);
        g.drawArc(312,155,20,15,70,80);
        // 嘴巴
        g.setColor(new Color(255, 215, 0));
        g.fillOval(260, 180, 80, 12);
        g.fillOval(266, 185, 60, 7);





        // 围巾
        g.setColor(new Color(220, 20, 60)); // 猩红
        g.fillRoundRect(230, 210, 140, 30, 10, 10); // 围巾主体
        g.fillOval(225, 210, 14, 30);
        g.fillOval(360, 210, 14, 30);
        g.fillRoundRect(250, 230, 30, 45, 10, 10);
        // 翅膀
        g.setColor(Color.black);
        g.fillOval(200, 220, 20, 60);
        g.fillOval(380, 220, 20, 60);

    }
}
public class EXQQ {
    public static void main(String[] args) {
        Frame f = new Frame();
        f.setSize(600, 500);
        f.setTitle("24032120刘亚男");
        QQIconPanel panel = new QQIconPanel();
        f.add(panel);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
}
