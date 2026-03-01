package JDBCSAFE;

import java.sql.*;

public class JDBC_PreparedSELECT {
    public static void main(String[] args) throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");

        String url = "jdbc:mysql://localhost:3306/mydb";
        String username = "root";
        String password = "123456";
        Connection conn = DriverManager.getConnection(url, username, password);

        String sql = "SELECT * FROM user where id=?";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setInt(1, 11);
        ResultSet rs = pstmt.executeQuery();
        rs.next();
        System.out.println(rs.getString("name") +rs.getInt("id") );



        pstmt.close();
        conn.close();


    }
}
