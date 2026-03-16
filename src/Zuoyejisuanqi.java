import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Zuoyejisuanqi extends JFrame implements ActionListener {
    JTextField txtT1 = new JTextField();
    JTextField txtT2 = new JTextField();
    JTextField txtResult = new JTextField();
    public Zuoyejisuanqi(){
        this.setSize(400,100);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        JLabel jLabel = new JLabel("请输入两个数字");
        JButton btnAdd = new JButton("相加");
        JButton btnMul = new JButton("相乘");
        btnAdd.addActionListener(this);
        btnMul.addActionListener(this);
        JPanel inputPanle = new JPanel();
        JPanel buttonPanle = new JPanel();
        inputPanle.setLayout(new GridLayout(1,4));
        inputPanle.add(jLabel);
        inputPanle.add(txtT1);
        inputPanle.add(txtT2);
        inputPanle.add(txtResult);
        buttonPanle.setLayout(new FlowLayout());
        buttonPanle.add(btnAdd);
        buttonPanle.add(btnMul);
        this.setLayout(new BorderLayout());
        this.add("Center",inputPanle);
        this.add("South",buttonPanle);
    }

    public static void main(String[] args) {
        Zuoyejisuanqi test1 = new Zuoyejisuanqi();
        test1.setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        int t1 = Integer.parseInt(txtT1.getText());
        int t2 = Integer.parseInt(txtT2.getText());
        int result;
        if(e.getActionCommand().equals("相加")){
            result = t1+t2;
            txtResult.setText(String.valueOf(result));
        }
        if(e.getActionCommand().equals("相乘")){
            result = t1*t2;
            txtResult.setText(String.valueOf(result));
        }
    }
}
