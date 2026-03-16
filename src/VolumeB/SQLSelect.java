package VolumeB;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

//7.数据库查询
//在项目中，建立数据库，根据要求，建立相应表结构，进行查询和添加。
//列名	数据类型	含义	其他要求
//id	int	学号	主键
//name	varchar(20)	姓名	不为空
//major	varchar(20)	专业	不为空
//date	date	出生日期	不为空
public class SQLSelect extends JFrame implements ActionListener {
    JTextField txtID = new JTextField();
    JTextField txtName = new JTextField();
    JTextField txtMajor = new JTextField();
    JTextField txtDate = new JTextField();

    private final String URL = "jdbc:mysql://localhost:3306/exam";
    private final String USER = "root";
    private final String PWD = "QWERT12345";

    public SQLSelect() {
        this.setSize(300, 200);
        this.setTitle("学生信息管理");
        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);

        JButton btnInsert = new JButton("新增");
        JButton btnUpdate = new JButton("修改");
        JButton btnDelete = new JButton("删除");
        JButton btnSelect = new JButton("查询");
        btnInsert.addActionListener(this);
        btnUpdate.addActionListener(this);
        btnDelete.addActionListener(this);
        btnSelect.addActionListener(this);

        JPanel paneInput = new JPanel(new GridLayout(4,2));
        paneInput.add(new  JLabel("学号："));
        paneInput.add(txtID);
        paneInput.add(new  JLabel("姓名："));
        paneInput.add(txtName);
        paneInput.add(new  JLabel("专业："));
        paneInput.add(txtMajor);
        paneInput.add(new  JLabel("生日："));
        paneInput.add(txtDate);

        JPanel paneButton = new JPanel();
        paneButton.add(btnInsert);
        paneButton.add(btnUpdate);
        paneButton.add(btnDelete);
        paneButton.add(btnSelect);

        this.setLayout(new BorderLayout());
        this.add(paneInput, BorderLayout.CENTER);
        this.add(paneButton, BorderLayout.SOUTH);
    }
    public static void main(String[] args) {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            SQLSelect sql = new SQLSelect();
            sql.setVisible(true);
        }catch (ClassNotFoundException e){
           e.printStackTrace();
        }
    }
    public void actionPerformed(ActionEvent e) {
        if (e.getActionCommand().equals("查询")){
            String id =  txtID.getText();
            try{
                Connection cn = DriverManager.getConnection(URL,USER,PWD);
                PreparedStatement ps = cn.prepareStatement("select * from student where id=?");
                ps.setString(1,id);
                ResultSet rs = ps.executeQuery();
                if (rs.next()){
                    txtName.setText(rs.getString(2));
                    txtMajor.setText(rs.getString(3));
                    txtDate.setText(rs.getString(4));
                }
            }catch (SQLException e1){
                e1.printStackTrace();
            }
        }
        if (e.getActionCommand().equals("新增")){
            String id = txtID.getText();
            String name = txtName.getText();
            String major = txtMajor.getText();
            String date = txtDate.getText();

            if(id.isEmpty()||name.isEmpty()||major.isEmpty()||date.isEmpty()){
                JOptionPane.showConfirmDialog(this,"内容不能为空");
            }else {
                try{
                    Connection cn = DriverManager.getConnection(URL,USER,PWD);
                    PreparedStatement ps = cn.prepareStatement("insert into student values(?,?,?,?)");

                    ps.setString(1,id);
                    ps.setString(2,name);
                    ps.setString(3,major);
                    ps.setString(4,date);
                    int i  = ps.executeUpdate();

                    if (i>0){
                        JOptionPane.showConfirmDialog(this,"信息添加成功");
                        txtID.setText("");
                        txtName.setText("");
                        txtMajor.setText("");
                        txtDate.setText("");
                    }else {
                        JOptionPane.showConfirmDialog(this,"信息添加失败");
                    }

                }catch (SQLException e1){
                    e1.printStackTrace();
                }
            }
        }
    }
}