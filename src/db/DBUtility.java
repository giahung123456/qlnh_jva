package db;

import java.sql.*;

public class DBUtility {
    public static Connection getConnection() {
        Connection conn = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn= DriverManager.getConnection("jdbc:mysql://localhost:3306/db_mngm_restaurant_jva","root","123456");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return  conn;
    }
    public static void clossAll(Connection conn, Statement statement, ResultSet resultSet){
        try {
            if (resultSet != null) resultSet.close();
            if (statement!= null) statement.close();
            if (conn != null) conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}