package JDBCSAFE;

import java.sql.*;

public class JDBC_PreparedUPDATE {
    public static void main(String[] args) throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");

        String url = "jdbc:mysql://localhost:3306/mydb";
        String username = "root";
        String password = "123456";
        Connection conn = DriverManager.getConnection(url, username, password);

        String sql = "update user set age=? where id=? ";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setInt(1, 15);
        pstmt.setInt(2,11);
        int rows = pstmt.executeUpdate();

        System.out.println(rows);



        pstmt.close();
        conn.close();


    }
}
