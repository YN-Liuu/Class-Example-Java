package VolumeB;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.DecimalFormat;

//6.浮点型计算
//两个文本框相加，如果为空时，提示内容不能为空。
//public class Cal extends JFrame implements ActionListener {
//    JTextField txt1 = new JTextField();
//    JTextField txt2 = new JTextField();
//    JTextField txt3 = new JTextField();
//    JButton button = new JButton("相加");
//    JButton exit = new JButton("退出");
//    public Cal() {
//        this.setSize(200, 200);
//        this.setLocationRelativeTo(null);
//        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//
//        button.addActionListener(this);
//        exit.addActionListener(this);
//
//        JPanel panCal = new JPanel(new GridLayout(3, 2));
//        panCal.add(new Label("第一个数:"));
//        panCal.add(txt1);
//        panCal.add(new Label("第二个数:"));
//        panCal.add(txt2);
//        panCal.add(new Label("结果:"));
//        panCal.add(txt3);
//
//        JPanel panButton = new JPanel();
//
//        panButton.add(button);
//        panButton.add(exit);
//
//        this.setLayout(new BorderLayout());
//        this.add(panButton, BorderLayout.SOUTH);
//        this.add(panCal, BorderLayout.CENTER);
//    }
//    public static void main(String[] args) {
//        Cal cal = new Cal();
//        cal.setVisible(true);
//    }
//    public void actionPerformed(ActionEvent e) {
//        String t1 = txt1.getText();
//        String t2 = txt2.getText();
//        if  (e.getActionCommand().equals("相加")) {
//            if (t1.isEmpty() || t2.isEmpty()){
//                JOptionPane.showConfirmDialog(this, "内容不能为空");
//            } else {
//                double d1 = Double.parseDouble(t1);
//                double d2 = Double.parseDouble(t2);
//                String t3 = String.valueOf(d1 + d2);
//                txt3.setText(t3);
//            }
//        }
//        if (e.getActionCommand().equals("退出")){
//            System.exit(0);
//        }
//    }
//}
public class Cal extends JFrame implements ActionListener {
    JTextField t1 = new JTextField(),
            t2 = new JTextField(),
            t3 = new JTextField();
    JButton addBtn = new JButton("相加"),
            exitBtn = new JButton("退出");
    public Cal() {
        setTitle("浮点相加");
        setSize(200, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel pan = new JPanel(new GridLayout(4, 2));
        pan.add(new Label("数1:"));
        pan.add(t1);
        pan.add(new Label("数2:"));
        pan.add(t2);
        pan.add(new Label("结果:"));
        pan.add(t3);

        pan.add(addBtn);
        pan.add(exitBtn);

        addBtn.addActionListener(this);
        exitBtn.addActionListener(this);

        add(pan);
    }

    public static void main(String[] args) {
        new Cal().setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addBtn){
            String s1 = t1.getText(),
                    s2 = t2.getText();

            if (s1.isEmpty() || s2.isEmpty()) {
                JOptionPane.showMessageDialog(this, "内容不能为空");
            } else {
                double sum = Double.parseDouble(s1)+Double.parseDouble(s2);
                DecimalFormat df = new DecimalFormat("#.00");
                t3.setText(df.format(sum));
            }

        } else if (e.getSource() == exitBtn) {
            System.exit(0);
        }
    }
}
//JPAEA