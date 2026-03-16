package SqlDataBase;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TestUpdate {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/student";
        String user = "root";
        String password = "QWERT12345";
        String stuid  ="1002";
        String name = "王五";
        String stuclass = "240321";
        int sex = 1;
        String major = "大数据";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(url, user, password);
            String sql = "update studentinfo set name  = ? ,class = ?,sex = ?,major = ? where stuid = ?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1,name);
            pst.setString(2,stuclass);
            pst.setInt(3,sex);
            pst.setString(4,major);
            pst.setString(5,stuid);
            pst.executeUpdate();

            String sqlSelect  = "select * from studentinfo";
            pst = conn.prepareStatement(sqlSelect);
            ResultSet rs = pst.executeQuery();
            while(rs.next()){
                System.out.println(rs.getString(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getString(4)+" "+rs.getString(5));
            }

        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
