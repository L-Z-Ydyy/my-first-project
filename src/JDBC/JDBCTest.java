package JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class JDBCTest {
    public static void main(String[] args) throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");

        String url = "jdbc:mysql://localhost:3306/mydb";
        String username = "root";
        String password = "123456";
        Connection conn = DriverManager.getConnection(url, username, password);
        Statement stmt = conn.createStatement();
//        String sql = "INSERT INTO user(name,age)VALUES('小张','20')";
//
       //  int row = stmt.executeUpdate(sql);
       // System.out.println(row);
        String sql = "SELECT *FROM user";
        ResultSet rs = stmt.executeQuery(sql);
        while (rs.next()) {
            int id = rs.getInt("id");
            String name = rs.getString("name");
            int age = rs.getInt("age");
            System.out.println(id + " " + name + " " + age);
            //System.out.println(rs.getInt("id"));
        }

        rs.close();
        stmt.close();
        conn.close();
    }
}
