package JDBCSAFE;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;

public class JDBC_Prepared {
    public static void main(String[] args)throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");

        String url = "jdbc:mysql://localhost:3306/mydb";
        String username = "root";
        String password = "123456";
        Connection conn = DriverManager.getConnection(url, username, password);

        String sql="INSERT INTO user (name,age) VALUES (?,?)";
        PreparedStatement pstmt=conn.prepareStatement(sql);
        pstmt.setString(1,"小鹏");
        pstmt.setInt(2,22);
      int rows=  pstmt.executeUpdate();
        System.out.println(rows);
      pstmt.close();
      conn.close();




    }
}
