import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.sql.*;

public class vvv extends JFrame implements ActionListener {
    private JTable table;
    private DefaultTableModel model;
    private JButton btnInsert, btnDelete, btnUpdate, btnSelect;
    private JTextField txtSearchField;
    private JComboBox<String> cboxSearchType;
    private final String URL = "jdbc:mysql://localhost:3306/dbstudent?useSSL=false&serverTimezone=UTC";
    private final String USER = "root";
    private final String PASS = "QWERT12345";

    public vvv() {
        this.setTitle("Student Management System");
        this.setSize(800, 600);
        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        String[] columns = {"id", "name", "age"};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        table.setShowGrid(true);
        table.setGridColor(Color.black);
        JScrollPane paneScroll = new JScrollPane(table);
        JPanel paneSearch = new JPanel(new GridLayout(1, 5));
        String[] searchType = {"id", "name"};
        cboxSearchType = new JComboBox<>(searchType);
        cboxSearchType.setSelectedIndex(0);
        txtSearchField = new JTextField();
        txtSearchField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                txtSearchField.setText("");
            }
        });

        btnSelect = new JButton("Select");
        btnSelect.addActionListener(this);
        paneSearch.add(new JLabel("Consult Type:"));
        paneSearch.add(cboxSearchType);
        paneSearch.add(new JLabel("Consult Content:"));
        paneSearch.add(txtSearchField);
        paneSearch.add(btnSelect);

        btnInsert = new JButton("Add");
        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete");
        JPanel paneButton = new JPanel(new FlowLayout());
        paneButton.add(btnInsert);
        paneButton.add(btnUpdate);
        paneButton.add(btnDelete);

        this.setLayout(new BorderLayout());
        this.add(paneSearch, BorderLayout.NORTH);
        this.add(paneScroll, BorderLayout.CENTER);
        this.add(paneButton, BorderLayout.SOUTH);
        loadData();

        btnInsert.addActionListener(this);
        btnUpdate.addActionListener(this);
        btnDelete.addActionListener(this);
    }

    private void showAddDialog() {
        JDialog addDialog = new JDialog(this, "新增学生", true);
        addDialog.setSize(300, 200);
        addDialog.setLayout(new GridLayout(3, 2, 10, 10));
        addDialog.setLocationRelativeTo(this);
        JTextField txtName = new JTextField();
        JTextField txtAge = new JTextField();
        addDialog.add(new JLabel("姓名:"));
        addDialog.add(txtName);
        addDialog.add(new JLabel("年龄:"));
        addDialog.add(txtAge);

        JButton btnConfirm = new JButton("确认");
        btnConfirm.addActionListener(e -> {
            String name = txtName.getText().trim();
            String ageStr = txtAge.getText().trim();
            if (name.isEmpty() || ageStr.isEmpty()) {
                JOptionPane.showMessageDialog(addDialog, "姓名/年龄不能为空！");
                return;
            }
            try {
                int age = Integer.parseInt(ageStr);
                String sql = "insert into student(name, age) values (?, ?)";
                try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
                     PreparedStatement pstmt = conn.prepareStatement(sql)) {
                    pstmt.setString(1, name);
                    pstmt.setInt(2, age);
                    pstmt.executeUpdate();
                    JOptionPane.showMessageDialog(addDialog, "新增成功！");
                    addDialog.dispose();
                    loadData();
                } catch (SQLException ex) {
                    showDBError(ex);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(addDialog, "年龄必须是数字！");
            }
        });
        addDialog.add(btnConfirm);

        JButton btnCancel = new JButton("取消");
        btnCancel.addActionListener(e -> addDialog.dispose());
        addDialog.add(btnCancel);
        addDialog.setVisible(true);
    }

    private void showUpdateDialog() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "请先选中要修改的行！");
            return;
        }

        int id = (int) model.getValueAt(selectedRow, 0);
        String oldName = (String) model.getValueAt(selectedRow, 1);
        int oldAge = (int) model.getValueAt(selectedRow, 2);

        JDialog updateDialog = new JDialog(this, "修改学生", true);
        updateDialog.setSize(300, 200);
        updateDialog.setLayout(new GridLayout(3, 2, 10, 10));
        updateDialog.setLocationRelativeTo(this);

        JTextField txtName = new JTextField(oldName);
        JTextField txtAge = new JTextField(String.valueOf(oldAge));
        updateDialog.add(new JLabel("姓名:"));
        updateDialog.add(txtName);
        updateDialog.add(new JLabel("年龄:"));
        updateDialog.add(txtAge);

        JButton btnConfirm = new JButton("确认");
        btnConfirm.addActionListener(e -> {
            String newName = txtName.getText().trim();
            String newAgeStr = txtAge.getText().trim();
            if (newName.isEmpty() || newAgeStr.isEmpty()) {
                JOptionPane.showMessageDialog(updateDialog, "姓名/年龄不能为空！");
                return;
            }
            try {
                int newAge = Integer.parseInt(newAgeStr);
                String sql = "update student set name=?, age=? where id=?";
                try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
                     PreparedStatement pstmt = conn.prepareStatement(sql)) {
                    pstmt.setString(1, newName);
                    pstmt.setInt(2, newAge);
                    pstmt.setInt(3, id);
                    pstmt.executeUpdate();
                    JOptionPane.showMessageDialog(updateDialog, "修改成功！");
                    updateDialog.dispose();
                    loadData();
                } catch (SQLException ex) {
                    showDBError(ex);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(updateDialog, "年龄必须是数字！");
            }
        });
        updateDialog.add(btnConfirm);
        JButton btnCancel = new JButton("取消");
        btnCancel.addActionListener(e -> updateDialog.dispose());
        updateDialog.add(btnCancel);
        updateDialog.setVisible(true);
    }

    private void showDeleteDialog() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "请先选中要删除的行！");
            return;
        }

        int id = (int) model.getValueAt(selectedRow, 0);
        String name = (String) model.getValueAt(selectedRow, 1);

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "确定要删除学生【" + name + "】吗？",
                "确认删除",
                JOptionPane.YES_NO_OPTION
        );
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            String sql = "delete from student where id=?";
            try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
                 PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setInt(1, id);
                pstmt.executeUpdate();
                JOptionPane.showMessageDialog(this, "删除成功！");
                loadData();
            } catch (SQLException ex) {
                showDBError(ex);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "删除失败：" + ex.getMessage());
        }
    }

    public String getSQL(String searchType, String searchContent) {
        if (searchContent.isEmpty()) {
            return "select * from student";
        }
        switch (searchType) {
            case "id":
                try {
                    int id = Integer.parseInt(searchContent);
                    return "select * from student where id =" + id;
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(this, "学号必须是有效数字！");
                    return null;
                }
            case "name":
                return "select * from student where name like '%" + searchContent + "%'";
            default:
                return null;
        }
    }

    public void loadData() {
        model.setRowCount(0);
        String loadContent = txtSearchField.getText().trim();
        String selectedType = (String) cboxSearchType.getSelectedItem();
        String sql = getSQL(selectedType, loadContent);
        if (sql == null) return;
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getInt(3)
                });
            }
            if (model.getRowCount() == 0) {
                JOptionPane.showMessageDialog(
                        this,
                        "查无此人",
                        "提示",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (SQLException e) {
            showDBError(e);
        }
    }

    private void showDBError(SQLException e) {
        JOptionPane.showMessageDialog(
                this,
                "数据库错误：" + e.getMessage(),
                "错误",
                JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                new vvv().setVisible(true);
            } catch (ClassNotFoundException e) {
                JOptionPane.showMessageDialog(null, "驱动加载失败：" + e.getMessage());
            }
        });
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnSelect) {
            loadData();
        } else if (e.getSource() == btnInsert) {
            showAddDialog();
        } else if (e.getSource() == btnUpdate) {
            showUpdateDialog();
        } else if (e.getSource() == btnDelete) {
            showDeleteDialog();
        }
    }
}