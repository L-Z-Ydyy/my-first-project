package Util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtil {
    private static final String URL = "jdbc:mysql://localhost:3306/mydb";
    private static final String USER = "root";
    private static final String PASSWOR = "123456";

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public static Connection getconnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWOR);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }

    }
}
