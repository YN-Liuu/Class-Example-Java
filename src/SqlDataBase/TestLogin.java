package SqlDataBase;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class TestLogin extends JFrame implements ActionListener {
    JTextField textStuid = new JTextField();
    JPasswordField textPassword = new JPasswordField();

    public TestLogin(){
        this.setSize(250,125);
        this.setTitle("Login");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);

        JLabel lbStuid = new JLabel("Student ID");
        JLabel lbpassword = new JLabel("Password");
        JButton btnLogin = new JButton("Login");
        JButton btncancel = new JButton("Canel");
        btnLogin.addActionListener(this);
        btncancel.addActionListener(this);

        JPanel paninput = new JPanel();
        paninput.setLayout(new GridLayout(2,2));
        paninput.add(lbStuid);
        paninput.add(textStuid);
        paninput.add(lbpassword);
        paninput.add(textPassword);

        JPanel panbutton = new JPanel();
        panbutton.setLayout(new FlowLayout());
        panbutton.add(btnLogin);
        panbutton.add(btncancel);
        this.setLayout(new BorderLayout());
        this.add("Center",paninput);
        this.add("South",panbutton);
    }

    public static void main(String[] args) {
        TestLogin login = new TestLogin();
        login.setVisible(true);
    }
    public void actionPerformed(ActionEvent e) {
        String stuid = textStuid.getText();
        String password = String.valueOf(textPassword.getPassword());
        System.out.println(stuid+" "+password);
        String url = "jdbc:mysql://127.0.0.1:3306/student";
        String user = "root";
        String pwd = "QWERT12345";
        if (e.getActionCommand().equals("Login")) {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                Connection conn = DriverManager.getConnection(url, user, pwd);
                System.out.println("测试连接🔗");
                String sql = "select * from studentlog where stuid = '"+stuid+"' and password = '"+password+"'";
                Statement st = conn.createStatement();
                ResultSet rs = st.executeQuery(sql);
//                String sql = "select * from studentlog where stuid=? and password=?";
//                PreparedStatement ps = conn.prepareStatement(sql);
//                ps.setString(1, stuid);
//                ps.setString(2, password);
//                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    Client s =  new Client();
                    s.setVisible(true);
                    this.setVisible(false);
                }else{
JOptionPane.showMessageDialog(this,"用户名或密码错误");
textStuid.setText("");
textPassword.setText("");
                }
            }catch(Exception ex) {
                ex.printStackTrace();
            }
        }
        if (e.getActionCommand().equals("Canel")) {
            textStuid.setText("");
            textPassword.setText("");
        }
    }
}
