import javax.swing.*;
import java.awt.*;

public class EX7_17 {
    public static void main(String[] args) {
        JFrame jFrame = new JFrame();
        JButton b1 = new JButton("按钮1");
        JButton b2 = new JButton("按钮2");
        JButton b3 = new JButton("按钮3");
        JButton b4 = new JButton("按钮4");
        JButton b5 = new JButton("按钮5");
        jFrame.setSize(500,200);
        jFrame.setLayout(new FlowLayout());
        jFrame.add(b1);
        jFrame.add(b2);
        jFrame.add(b3);
        jFrame.add(b4);
        jFrame.add(b5);
        jFrame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        jFrame.setVisible(true);
        jFrame.setLocationRelativeTo(null);
    }
}
