import java.awt.*;

class Mypanel extends Panel{
    public void paint(Graphics g){
        g.setColor(new Color(234, 80, 125));
        g.setFont(new Font("宋体",Font.BOLD,20));
//        Font font = new Font("宋体",Font.BOLD,20);
        g.drawString("这是我的第一个窗体程序",35,185);
    }
}
public class EX4_2 {
    public static void main(String[] args) {
        Frame frame = new Frame();
        frame.setSize(300,400);
        Mypanel mypanel = new Mypanel();
        frame.setTitle("绘制文字");
        frame.add(mypanel);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
