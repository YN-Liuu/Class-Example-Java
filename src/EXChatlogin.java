import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class EXChatlogin extends JFrame implements ActionListener {
    JTextField tuser = new JTextField();
    JPasswordField tpass = new JPasswordField();
    public EXChatlogin(){
        this.setSize(260,120);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        this.setTitle("登陆页面");
        JPanel jtext  = new JPanel();
        JPanel jbutton = new JPanel();
        JLabel luser = new JLabel("用户名:");
        JLabel lpass = new JLabel("密码:");


        JButton blogin = new JButton("登陆");
        JButton breg = new JButton("注册");
        JButton bcanel = new JButton("取消");
        blogin.addActionListener(this);
        breg.addActionListener(this);
        bcanel.addActionListener(this);
        jtext.setLayout(new GridLayout(2,2));
        jtext.add(luser);
        jtext.add(tuser);
        jtext.add(lpass);
        jtext.add(tpass);
        jbutton.setLayout(new FlowLayout());
        jbutton.add(blogin);
        jbutton.add(breg);
        jbutton.add(bcanel);

        this.setLayout(new BorderLayout());
        this.add("Center",jtext);
        this.add("South",jbutton);
    }
    public static void main(String[] args) {
        EXChatlogin F = new EXChatlogin();
        F.setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getActionCommand().equals("登陆")){
            String username = tuser.getText();
            String password = String.valueOf(tpass.getPassword());
            if (username.equals("aaa")&&password.equals("111")){
                ChatFace w = new ChatFace();
                w.setVisible(true);
                w.setUsername(username);
                w.setTitle(username);
                w.intChat();
                this.dispose();
                this.setVisible(false);
            }else{
                JOptionPane.showMessageDialog(this,
                        "用户名或密码错误",
                        "登陆失败",
                        JOptionPane.ERROR_MESSAGE);
                tuser.setText("");
                tpass.setText("");
                tuser.requestFocus();
            }
        }
        if (e.getActionCommand().equals("注册")){
            System.out.println("用户点击了注册");
        }
        if (e.getActionCommand().equals("取消")){
            System.out.println("用户点击了取消");
        }
    }
}