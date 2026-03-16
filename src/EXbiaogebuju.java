import javax.swing.*;
import java.awt.*;

public class EXbiaogebuju {
    public static void main(String[] args) {
        JFrame jFrame = new JFrame("表格布局");
        jFrame.setSize(300,200);
        JButton b1 = new JButton("按钮1");
        JButton b2 = new JButton("按钮2");
        JButton b3 = new JButton("按钮3");
        JButton b4 = new JButton("按钮4");
        JButton b5 = new JButton("按钮5");
        JButton b6 = new JButton("按钮6");
        jFrame.setLayout(new GridLayout(3,2));
        jFrame.add(b1);
        jFrame.add(b2);
        jFrame.add(b3);
        jFrame.add(b4);
        jFrame.add(b5);
        jFrame.add(b6);
        jFrame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        jFrame.setVisible(true);
        jFrame.setLocationRelativeTo(null);
    }
}
