package SqlDataBase;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Client extends JFrame implements ActionListener {
    JTextField txtstuid = new JTextField();
    JTextField txtName = new JTextField();
    JTextField txtClass = new JTextField();
    JTextField txtSex = new JTextField();
    JTextField txtMajor = new JTextField();
    public Client() {
        this.setSize(400, 230);
        this.setTitle("The Student Management System");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        JLabel labelstuid = new JLabel("Student ID");
        JLabel labelName = new JLabel("Student Name");
        JLabel labelclass = new JLabel("Student Class");
        JLabel labelsex = new JLabel("Student Sex");
        JLabel labelMajor= new JLabel("Student Major");
        JButton buttonInsert = new JButton("Insert");
        JButton buttonUpdate = new JButton("Update");
        JButton buttonDelete = new JButton("Delete");
        JButton buttonSelect = new JButton("Select");
        buttonInsert.addActionListener(this);
        buttonUpdate.addActionListener(this);
        buttonDelete.addActionListener(this);
        buttonSelect.addActionListener(this);
        JPanel panInput = new JPanel();
        panInput.setLayout(new GridLayout(5,2));
        panInput.add(labelstuid);
        panInput.add(txtstuid);
        panInput.add(labelName);
        panInput.add(txtName);
        panInput.add(labelclass);
        panInput.add(txtClass);
        panInput.add(labelsex);
        panInput.add(txtSex);
        panInput.add(labelMajor);
        panInput.add(txtMajor);
        JPanel panButton = new JPanel();
        panButton.setLayout(new FlowLayout());
        panButton.add(buttonInsert);
        panButton.add(buttonDelete);
        panButton.add(buttonUpdate);
        panButton.add(buttonSelect);
        this.setLayout(new BorderLayout());
        this.add("Center", panInput);
        this.add("South", panButton);
    }
    public static void main(String[] args) {
        Client client = new Client();
        client.setVisible(true);
    }
    public void actionPerformed(ActionEvent e) {
        String url = "jdbc:mysql://localhost:3306/student";
        String user = "root";
        String password = "QWERT12345";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(url, user, password);
            if (e.getActionCommand().equals("Insert")) {
                String stuid = txtstuid.getText();
                String stuname = txtName.getText();
                String stuclass = txtClass.getText();
                String stuSex = txtSex.getText();
                String major = txtMajor.getText();
                String sql = "insert into studentinfo values (?,?,?,?,?)";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setString(1, stuid);
                ps.setString(2, stuname);
                ps.setString(3, stuclass);
                ps.setString(4,stuSex);
                ps.setString(5,major);
                int i = ps.executeUpdate();
                if (i > 0) {
                    JOptionPane.showMessageDialog(null, "Student inserted successfully");
                }else  {
                    JOptionPane.showMessageDialog(null, "Student insert failed");
                }
                txtName.setText("");
                txtClass.setText("");
                txtMajor.setText("");
                txtSex.setText("");
                txtstuid.setText("");
                ps.close();
                conn.close();
            }
            if (e.getActionCommand().equals("Update")) {
                String stuid = txtstuid.getText();
                String stuName = txtName.getText();
                String stuClass = txtClass.getText();
                String stuSex = txtSex.getText();
                String stuMajor = txtMajor.getText();
                String sql = "update studentinfo set name = ?, class = ?, sex = ?, major = ? where stuid = ?";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setString(1, stuName);      // name 对应表的name列
                ps.setString(2, stuClass); // class 对应表的class列
                ps.setString(3, stuSex);   // sex 对应表的sex列
                ps.setString(4, stuMajor);     // major 对应表的major列
                ps.setString(5, stuid);     // stuid 对应表的stuid列
                int i = ps.executeUpdate();
                if (i > 0) {
                    JOptionPane.showMessageDialog(null, "Student update successfully");
                }else   {
                    JOptionPane.showMessageDialog(null, "Student update failed");
                }
                ps.close();
                conn.close();
            }
            if (e.getActionCommand().equals("Delete")) {
                String stuid = txtstuid.getText();
                String sql = "delete from studentinfo where stuid = ?";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setString(1, stuid);
                int i = ps.executeUpdate();
                if (i > 0) {
                    JOptionPane.showMessageDialog(null, "Student deleted successfully");
                }else{
                    JOptionPane.showMessageDialog(null, "Student delete failed");
                }
                txtName.setText("");
                txtClass.setText("");
                txtMajor.setText("");
                txtSex.setText("");
                txtstuid.setText("");
                ps.close();
                conn.close();
            }
            if (e.getActionCommand().equals("Select")) {
                String stuid = txtstuid.getText();
                String sql = "select * from studentinfo where stuid= ?";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setString(1, stuid);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    txtName.setText(rs.getString(2));
                    txtClass.setText(rs.getString(3));
                    txtSex.setText(rs.getString(4));
                    txtMajor.setText(rs.getString(5));
                }else  {
                    JOptionPane.showMessageDialog(this, "There is no such student record");
                    txtName.setText("");
                    txtClass.setText("");
                    txtMajor.setText("");
                    txtSex.setText("");
                    txtstuid.setText("");
                }
                ps.close();
                conn.close();
                rs.close();
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
