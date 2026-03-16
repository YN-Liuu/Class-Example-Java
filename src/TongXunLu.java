import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

public class TongXunLu extends JFrame implements ActionListener, ItemListener {
    JTextField textNum = new JTextField();
    JTextField textName = new JTextField();
    JRadioButton jMale = new JRadioButton("male",true);
    JRadioButton jFemale = new JRadioButton("Female",false);
    JComboBox Jprevience = new JComboBox<>();
    JComboBox city = new JComboBox<>();
    JTextArea jTextArea = new JTextArea();




public TongXunLu(){
    this.setSize(400,200);
    this.setTitle("input student");
    this.setLocationRelativeTo(null);
    this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
    JPanel panright = new JPanel();
    JPanel panSex = new JPanel();
    JButton jButton = new JButton("添加");
    jButton.addActionListener(this);
    ButtonGroup buttonGroup = new ButtonGroup();
    buttonGroup.add(jMale);
    buttonGroup.add(jFemale);
    Jprevience.addItemListener(this);
    Jprevience.addItem("上海");
    Jprevience.addItem("江苏");
    panSex.setLayout(new FlowLayout());
    panSex.add(jMale);
    panSex.add(jFemale);
    panright.setLayout(new GridLayout(6,1));

    panright.add(textNum);
    panright.add(textName);

    panright.add(panSex);
    panright.add(Jprevience);
    panright.add(city);
    panright.add(jButton);
    jTextArea.setEnabled(false);
    JScrollPane scrollPane  = new JScrollPane(jTextArea);
    this.setLayout(new GridLayout(1,2));
    this.add(scrollPane);
    this.add(panright);
    textNum.setToolTipText("请输入学号：");
    textName.setToolTipText("请输入姓名：");
}

    public static void main(String[] args) {
        TongXunLu tongXunLu = new TongXunLu();
        tongXunLu.setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
    String num = textNum.getText();
    String name = textName.getText();
    String sex = jMale.isSelected()?"male":"female";
    String preven = Jprevience.getSelectedItem().toString();
    String ccity =  city.getSelectedItem().toString();
//        System.out.println(num+""+);
        String result =
                String.format(" 学号:%s\n 姓名:%s\n 性别:%s\n 省市:%s\n 城市:%s\n\n",
                num,name,sex,preven,ccity);
        jTextArea.append(result);
        textNum.setText("");
        textName.setText("");
    }


    @Override
    public void itemStateChanged(ItemEvent e) {
    if (Jprevience.getSelectedIndex()==0){
        city.removeAllItems();
        city.addItem("奉贤区");
        city.addItem("浦东新区");
        city.addItem("嘉定区");
        city.addItem("宝山区");
        city.addItem("普陀区");
    }
    if (Jprevience.getSelectedIndex()==1){
        city.removeAllItems();
        city.addItem("镇江");
        city.addItem("无锡");
        city.addItem("南京");
        city.addItem("扬州");
        city.addItem("南通");
    }
    }
}
