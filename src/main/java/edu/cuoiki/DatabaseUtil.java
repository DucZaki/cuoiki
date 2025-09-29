package edu.cuoiki;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseUtil {
    static String DRIVER = "com.mysql.cj.jdbc.Driver";
    static String DB_URL = "jdbc:mysql://localhost:3306/bookshopdb";
    static String USER = "root";
    static String PASS = "123456a@";
    static Connection conn = null;
    public static Connection getConnection() throws Exception {
        Class.forName(DRIVER);
        if (conn == null) {
            conn = DriverManager.getConnection(DB_URL, USER, PASS);
        }
        return conn;
    }
}