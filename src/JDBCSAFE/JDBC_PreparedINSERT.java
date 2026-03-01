package JDBCSAFE;

import java.sql.*;

public class JDBC_PreparedINSERT {
    public static void main(String[] args) throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");

        String url = "jdbc:mysql://localhost:3306/mydb";
        String username = "root";
        String password = "123456";
        Connection conn = DriverManager.getConnection(url, username, password);

        String sql = "insert into user(name,age) values (?,?)";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setString(1, "小代");
        pstmt.setInt(2,20);
        int rows = pstmt.executeUpdate();

        System.out.println(rows);



        pstmt.close();
        conn.close();


    }
}
