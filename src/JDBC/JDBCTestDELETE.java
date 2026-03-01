package JDBC;

import java.sql.Connection;

import java.sql.DriverManager;
import java.sql.Statement;

public class JDBCTestDELETE {
    public static void main(String[] args) throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");

        String url = "jdbc:mysql://localhost:3306/mydb";
        String username = "root";
        String password = "123456";
        Connection conn = DriverManager.getConnection(url, username, password);
        Statement stmt = conn.createStatement();
        String sql = "DELETE FROM user where id=1";

        int row = stmt.executeUpdate(sql);
        System.out.println(row);


        stmt.close();
        conn.close();
    }
}
