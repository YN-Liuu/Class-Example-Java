import javax.swing.*;
import java.awt.*;
public class JiSuanQi extends JFrame {
    public JiSuanQi() {
        this.setSize(350, 300);
        this.setTitle("计算器");
        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        JTextField jTextField = new JTextField();
        JButton b1 = new JButton("7");
        JButton b2 = new JButton("8");
        JButton b3 = new JButton("9");
        JButton b4 = new JButton("/");
        JButton b5 = new JButton("C");
        JButton b6 = new JButton("4");
        JButton b7 = new JButton("5");
        JButton b8 = new JButton("6");
        JButton b9 = new JButton("`");
        JButton b10 = new JButton("Sqrt");
        JButton b11 = new JButton("1");
        JButton b12 = new JButton("2");
        JButton b13 = new JButton("3");
        JButton b14 = new JButton("-");
        JButton b15 = new JButton("1/X");
        JButton b16 = new JButton("0");
        JButton b17 = new JButton("+/-");
        JButton b18 = new JButton(".");
        JButton b19 = new JButton("+");
        JButton b20 = new JButton("=");
        JPanel jPanel = new JPanel();
        jPanel.setLayout(new GridLayout(4, 5, 3, 3));
        jPanel.add(b1);
        jPanel.add(b2);
        jPanel.add(b3);
        jPanel.add(b4);
        jPanel.add(b5);
        jPanel.add(b6);
        jPanel.add(b7);
        jPanel.add(b8);
        jPanel.add(b9);
        jPanel.add(b10);
        jPanel.add(b11);
        jPanel.add(b12);
        jPanel.add(b13);
        jPanel.add(b14);
        jPanel.add(b15);
        jPanel.add(b16);
        jPanel.add(b17);
        jPanel.add(b18);
        jPanel.add(b19);
        jPanel.add(b20);
        this.setLayout(new BorderLayout());
        this.add("North", jTextField);
        this.add("South", jPanel);
    }

    public static void main(String[] args) {
        JiSuanQi jiSuanQi = new JiSuanQi();
        jiSuanQi.setVisible(true);
    }
}