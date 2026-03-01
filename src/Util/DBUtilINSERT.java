package Util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DBUtilINSERT {
    public static void main(String[] args) throws SQLException {


        Connection conn = DBUtil.getconnection();
        String sql = "INSERT INTO user(name,age) values(?,?)";
        PreparedStatement pstmt = null;


        try {
            pstmt = conn.prepareStatement(sql);


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        pstmt.setString(1, "小钰");
        pstmt.setInt(2, 18);
        int rows = pstmt.executeUpdate();
        System.out.println(rows);

        pstmt.close();
        conn.close();

    }
}