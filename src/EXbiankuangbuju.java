import javax.swing.*;
import java.awt.*;

public class EXbiankuangbuju {
    public static void main(String[] args) {
        JFrame jFrame = new JFrame("边框布局");
        JButton east= new JButton("东");
        JButton west= new JButton("西");
        JButton south= new JButton("南");
        JButton north= new JButton("北");
        JButton center= new JButton("中");
        jFrame.setLayout(new BorderLayout());
        jFrame.setSize(400,200);
        jFrame.add("East",east);
        jFrame.add("South",south);
        jFrame.add("West",west);
        jFrame.add("Center",center);
        jFrame.add("North",north);
        jFrame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        jFrame.setVisible(true);
        jFrame.setLocationRelativeTo(null);
    }
}
