package SqlDataBase;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TestDelete {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/student";
        String user = "root";
        String password = "QWERT12345";
        String stuid  ="240331";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(url, user, password);
            String sql = "delete from studentinfo where stuid = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1,stuid);
            pstmt.executeUpdate();

            String sqlSelect = "select * from studentinfo";
            pstmt = conn.prepareStatement(sqlSelect);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                System.out.println(rs.getString(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getString(4)+" "+rs.getString(5));
            }
        }catch (Exception e){
            e.printStackTrace();
        }

    }
}
