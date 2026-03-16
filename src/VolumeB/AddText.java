package VolumeB;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

//5.字符串添加
//在窗体中，添加12个按钮，
//分别对应1-12月，再添加一个文本框，
//当点击其中一个文本框以后，把内容添加到文本框中。
public class AddText extends JFrame implements ActionListener {
    JButton b1,b2,b3,b4,b5,b6,b7,b8,b9,b10,b11,b12;
    JTextField textField = new JTextField();
    public AddText(){
        this.setSize(300,200);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        b1 = new JButton("一月");
        b2 = new JButton("二月");
        b3 = new JButton("三月");
        b4 = new JButton("四月");
        b5 = new JButton("五月");
        b6 = new JButton("六月");
        b7 = new JButton("七月");
        b8 = new JButton("八月");
        b9 = new JButton("九月");
        b10 = new JButton("十月");
        b11 = new JButton("十一月");
        b12 = new JButton("十二月");
        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);
        b5.addActionListener(this);
        b6.addActionListener(this);
        b7.addActionListener(this);
        b8.addActionListener(this);
        b9.addActionListener(this);
        b10.addActionListener(this);
        b11.addActionListener(this);
        b12.addActionListener(this);
        JPanel panButton = new JPanel(new GridLayout(4,3,5,5));
        panButton.add(b1);
        panButton.add(b2);
        panButton.add(b3);
        panButton.add(b4);
        panButton.add(b5);
        panButton.add(b6);
        panButton.add(b7);
        panButton.add(b8);
        panButton.add(b9);
        panButton.add(b10);
        panButton.add(b11);
        panButton.add(b12);
        this.setLayout(new BorderLayout());
        this.add(panButton,BorderLayout.CENTER);
        this.add(textField,BorderLayout.SOUTH);
    }
    public static void main(String[] args) {
        AddText addText = new AddText();
        addText.setVisible(true);
    }
    public void actionPerformed(ActionEvent e) {
        String result = e.getActionCommand();
        String content = textField.getText();
        textField.setText(content+" "+ result);
    }
}
