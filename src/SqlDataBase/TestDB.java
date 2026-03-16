package SqlDataBase;

import java.sql.Connection;
import java.sql.DriverManager;
public class TestDB {
    public static void main(String[] args) {
        String url = "jdbc:mysql://127.0.0.1:3306/student";
        String user = "root";
        String password = "";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection cn = DriverManager.getConnection(url, user, password);
            System.out.println("success!");
            cn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}