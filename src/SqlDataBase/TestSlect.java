package SqlDataBase;

import java.sql.*;

public class TestSlect {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/student";
        String user = "root";
        String password = "QWERT12345";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(url, user, password);
            String sql = "select * from studentinfo";
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                System.out.println("学号:"+rs.getString(1));
                System.out.println("姓名:"+rs.getString(2));
                System.out.println("班级:"+rs.getString(3));
                System.out.println("性别:"+rs.getString(4));
                System.out.println("专业:"+rs.getString(5));
            }
            rs.close();
            stmt.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
