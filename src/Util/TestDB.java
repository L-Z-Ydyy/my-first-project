package Util;

import java.sql.*;

public class TestDB {
    public static void main(String[] args) throws SQLException {
        Connection conn = DBUtil.getconnection();
        String sql = "SELECT * FROM user where id=?";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setInt(1, 11);
        ResultSet rs = pstmt.executeQuery();
        if (!rs.next()) {
            throw new SQLException("查询结果为空");
        }

        System.out.println (rs.getString("name"));

        rs.close();
        conn.close();
        pstmt.close();

    }
}
