package SqlDataBase;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.sql.*;

public class DBTable extends JFrame implements ActionListener {
    private JTable table;
    private DefaultTableModel model;
    private JButton btnInsert, btnDelete, btnUpdate, btnSelect;
    private JTextField txtSearchField;
    private JComboBox<String> cboxSearchType;
    private final String URL = "jdbc:mysql://127.0.0.1:3306/dbstudent";
    private final String USER = "root";
    private final String PWD = "QWERT12345";

    public DBTable() {
        this.setTitle("学生信息管理");
        this.setSize(800, 600);
        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        String[] columns = {"学号", "姓名", "年龄"};
        model = new DefaultTableModel(columns, 0);//创建表格，添加字段名,初始化0行
        table = new JTable(model);
        table.setShowGrid(true); // 开启表格网格线显示
        table.setGridColor(Color.black);
        JScrollPane panScroll = new JScrollPane(table);
        JPanel panSearch = new JPanel(new GridLayout(1, 5));
        String[] searchType = {"学号", "姓名"};
        cboxSearchType = new JComboBox<>(searchType);
        cboxSearchType.setSelectedIndex(0);
        txtSearchField = new JTextField();
        txtSearchField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                txtSearchField.setText("");
            }
        });
        btnSelect = new JButton("查询");
        btnSelect.addActionListener(this);
        panSearch.add(new JLabel("查询类型:"));
        panSearch.add(cboxSearchType);
        panSearch.add(new JLabel("查询内容:"));
        panSearch.add(txtSearchField);
        panSearch.add(btnSelect);
        //按钮面板
        btnInsert = new JButton("新增");
        btnDelete = new JButton("删除");
        btnUpdate = new JButton("修改");
        btnInsert.addActionListener(this);
        btnDelete.addActionListener(this);
        btnUpdate.addActionListener(this);
        JPanel panButton = new JPanel();//默认流布局,new JPanel(new FlowLayout())可省略
        panButton.add(btnInsert);
        panButton.add(btnDelete);
        panButton.add(btnUpdate);
        //整体布局
        this.setLayout(new BorderLayout());
        this.add("North", panSearch);
        this.add("Center", panScroll);
        this.add("South", panButton);
        loadData();
    }
    public String getSQL(String searchType, String content) {
        if (content.isEmpty()) {
            return "select * from student;";
        }
        switch (searchType) {
            case "学号":
                try {
                    int id = Integer.parseInt(content);
                    return "select * from student where id =" + id;
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(this, "学号必须是有效数字");
                    return null;
                }
            case "姓名":
                return "select * from student where name like '%" + content + "%'";
            default:
                return null;
        }
    }
    public void loadData() {
        model.setRowCount(0);//清空表格数据
        String searchContent = txtSearchField.getText().trim();
        String searchType = (String) cboxSearchType.getSelectedItem();
        String sql = getSQL(searchType, searchContent);
        if (sql == null) return;
        try (Connection cn = DriverManager.getConnection(URL, USER, PWD);
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery();) {
            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getInt(3),
                });
            }
            if (model.getRowCount() == 0) {
                JOptionPane.showMessageDialog(
                        this,
                        "查无此人",
                        "提示",
                        JOptionPane.INFORMATION_MESSAGE
                );
                txtSearchField.setText("");
            }
        } catch (SQLException e) {
            showDBError(e);
        }
    }
    public void insertStudent(String name, int age) {
        String sql = "insert into student(name,age) values(?,?)";
        try (Connection cn = DriverManager.getConnection(URL, USER, PWD);
             PreparedStatement ps = cn.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)) { // 需指定返回主键
            ps.setString(1, name);
            ps.setInt(2, age);
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    int newid = rs.getInt(1);
                    model.addRow(new Object[]{newid, name, age});
                }
            }
        } catch (SQLException e) {
            showDBError(e);
        }
    }
    public void addRecord() {
        JTextField txtName = new JTextField();
        JTextField txtAge = new JTextField();
        JPanel panel = new JPanel(new GridLayout(2, 2, 10, 10));
        panel.add(new JLabel("姓名:"));
        panel.add(txtName);
        panel.add(new JLabel("年龄:"));
        panel.add(txtAge);

        while (true) {
            int result = JOptionPane.showConfirmDialog(
                    this,
                    panel,
                    "新增记录",
                    JOptionPane.OK_CANCEL_OPTION
            );
            if (result != JOptionPane.OK_OPTION) return;
            String name = txtName.getText().trim();
            String agetxt = txtAge.getText().trim(); // 避免变量名冲突
            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "姓名不能为空");
            } else if (agetxt.isEmpty()) {
                JOptionPane.showMessageDialog(this, "年龄不能为空");
            } else {
                try {
                    int age = Integer.parseInt(agetxt);
                    insertStudent(name, age);
                    break;
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(this, "年龄必须是有效数字！");
                    txtAge.setText("");
                }
            }
        }
    }
    public void deleteRecord() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1 || selectedRow >= model.getRowCount()) {
            JOptionPane.showMessageDialog(this, "请选择一行记录");
            return;
        }
        int id = (int) model.getValueAt(selectedRow, 0);
        String name = (String) model.getValueAt(selectedRow, 1);
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "确定要删除用户" + name + "吗？",
                "删除确认",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );
        if (confirm == JOptionPane.YES_OPTION) {
            String sql = "delete from student where id = ?";
            try (Connection cn = DriverManager.getConnection(URL, USER, PWD);
                 PreparedStatement ps = cn.prepareStatement(sql)) {
                ps.setInt(1, id);
                int i = ps.executeUpdate();
                if (i > 0) {
                    model.removeRow(selectedRow);
                }
            } catch (SQLException e) {
                showDBError(e);
            }
        }
    }
    public void updateStudent(int id, String name, int age,int SelectRow) {
        String sql = "update student set name=? ,age=? where id=?";
        try (Connection cn = DriverManager.getConnection(URL,USER,PWD);
        PreparedStatement ps = cn.prepareStatement(sql)){
            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setInt(3, id);
            int i = ps.executeUpdate();
            if (i>0){
                model.setValueAt(name,SelectRow,1);
                model.setValueAt(age,SelectRow,2);
            }
        }catch (SQLException e){
            showDBError(e);
        }
    }
    public void editRecord() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1 || selectedRow >= model.getRowCount()) {
            JOptionPane.showMessageDialog(this, "请选择一行记录");
            return;
        }
        int id = (int) model.getValueAt(selectedRow, 0);
        String oldName = (String) model.getValueAt(selectedRow, 1);
        int oldAge = (int) model.getValueAt(selectedRow, 2);

        JPanel panel = new JPanel(new GridLayout(2, 2, 10, 10));
        JTextField txtName = new JTextField(oldName);
        JTextField txtAge = new JTextField(String.valueOf(oldAge));
        panel.add(new JLabel("name:"));
        panel.add(txtName);
        panel.add(new JLabel("age:"));
        panel.add(txtAge);

        while (true) {
            int result = JOptionPane.showConfirmDialog(
                    this,
                    panel,
                    "修改记录",
                    JOptionPane.OK_CANCEL_OPTION
            );
            if (result != JOptionPane.OK_OPTION) {
                return;
            }
            String newName = txtName.getText().trim();
            String newAgeStr = txtAge.getText().trim();
            if (newName.isEmpty()) {
                JOptionPane.showMessageDialog(this, "姓名不能为空");
                continue;
            }
            if (newAgeStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "年龄不能为空");
                continue;
            }
            try {
                int newAge = Integer.parseInt(newAgeStr);
                updateStudent(id, newName, newAge, selectedRow);
                break;
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "年龄必须是有效数字");
            }
        }
    }
    public void showDBError(SQLException e) {
        JOptionPane.showMessageDialog(
                this,
                "数据库错误：" + e.getMessage(),
                "错误",
                JOptionPane.ERROR_MESSAGE
        );
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver"); // 适配新版MySQL驱动
                new DBTable().setVisible(true);
            } catch (ClassNotFoundException e) {
                JOptionPane.showMessageDialog(null, "JDBC驱动加载失败：" + e.getMessage());
            }
        });
    }
    public void actionPerformed(ActionEvent e) {
        switch (e.getActionCommand()) {
            case "查询":
                loadData();
                break;
            case "新增":
                addRecord();
                break;
            case "修改":
                editRecord();
                break;
            case "删除":
               deleteRecord();
                break;
        }
    }
}