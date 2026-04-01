package dao.impl;

import dao.itf.OrderDAO;
import db.DBUtility;

import java.sql.*;

public class OrderDAOImpl implements OrderDAO {

    @Override
    public int createOrder(int userId, int tableId) {
        int orderId = -1;

        try (Connection conn = DBUtility.getConnection();
             CallableStatement cstmt = conn.prepareCall("{call proc_create_order(?,?)}")) {

            cstmt.setInt(1, userId);
            cstmt.setInt(2, tableId);

            ResultSet rs = cstmt.executeQuery();
            if (rs.next()) {
                orderId = rs.getInt("order_id");
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return orderId;
    }
}
