package JDBCSAFE;

import java.sql.*;

public class JDBC_PreparedDELETE {
    public static void main(String[] args) throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");

        String url = "jdbc:mysql://localhost:3306/mydb";
        String username = "root";
        String password = "123456";
        Connection conn = DriverManager.getConnection(url, username, password);

        String sql = "DELETE FROM user where id=?";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setInt(1, 3);
        int rows = pstmt.executeUpdate();

        System.out.println(rows);


        pstmt.close();
        conn.close();


    }
}
