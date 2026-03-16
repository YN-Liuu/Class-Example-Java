import java.awt.*;
class Mypanel3 extends Panel{
    public void paint(Graphics g){
        // 脸的轮廓
//        g.setColor((new Color(221, 217, 217)));
        g.fillOval(100, 100, 300, 300);

        // 眼睛
        g.drawOval(200,150,60,100);
        g.drawOval(201,151,60,100);
        g.drawOval(202,152,60,100);
        g.drawOval(290,150,60,100);
        g.drawOval(291,151,60,100);
        g.drawOval(292,152,60,100);
        g.fillOval(100,100,75,75);
        g.fillOval(330,100,75,75);
        g.setColor((new Color(255, 255, 255)));
        g.drawOval(220,200,30,50);
        g.drawOval(310,200,30,50);
        // 鼻子
        g.setColor(new Color(205, 92, 92));
        g.fillOval(260, 260, 30, 30);

        // 嘴巴
        g.drawArc(240,320,100,100,70,68);
        g.drawArc(240,321,100,100,70,68);
        g.drawArc(240,322,100,100,70,68);
    }
}
public class EX4_4 {
    public static void main(String[] args) {
        Frame f = new Frame();
        f.setSize(800,800);
        f.setTitle("矩形");
        Mypanel3 rp = new Mypanel3();
        f.add(rp);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
}

//import java.awt.*;
//class Mypanel3 extends Panel{
//    public void paint(Graphics g){
////        g.drawRect(50,50,400,400);
////        g.setColor(new Color(232, 95, 133));
////        g.fillRect(50,50,200,200);
////        g.fillRect(250,250,200,200);
//        g.drawOval(10,10,150,100);
//        g.drawOval(250,10,150,100);
//        g.fillOval(75,30,70,70);
//        g.fillOval(315,30,70,70);
//        g.setColor(new Color(205, 59, 102));
//        g.fillOval(120,70,20,20);
//        g.fillOval(360,70,20,20);
//        g.setColor(Color.darkGray);
//        g.drawArc(180,150,100,100,70,68);
//        g.drawArc(180,151,100,100,70,68);
//        g.drawArc(180,152,100,100,70,68);
//    }
//}
//public class EX4_4 {
//    public static void main(String[] args) {
//        Frame f = new Frame();
//        f.setSize(800,800);
//        f.setTitle("矩形");
//        Mypanel3 rp = new Mypanel3();
//        f.add(rp);
//        f.setLocationRelativeTo(null);
//        f.setVisible(true);
//    }
//}