package SqlDataBase;

import java.sql.*;

public class TestInsert {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/student ";
        String user = "root";
        String password = "QWERT12345";
        String stuid  ="1001";
        String name = "王五";
        String stuclass = "240331";
        int sex = 1;
        String major = "大数据";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection cn = DriverManager.getConnection(url, user, password);
            String sql = "insert into studentinfo values(?,?,?,?,?)";
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1, stuclass);
            ps.setString(2, name);
            ps.setString(3, stuclass);
            ps.setInt(4, sex);
            ps.setString(5, major);
            ps.executeUpdate();

            String sqlSelect = "select * from studentinfo";
            ps=cn.prepareStatement(sqlSelect);
            ResultSet rs=ps.executeQuery();
            while (rs.next()) {
                System.out.println(rs.getString(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getString(4)+" "+rs.getString(5));
            }
            rs.close();
            ps.close();
            cn.close();
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
