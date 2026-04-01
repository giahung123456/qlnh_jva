package dao.impl;




import dao.itf.OrderItemDAO;
import db.DBUtility;
import entity.ChefView;
import entity.OrderItem;
import entity.OrderItemFullView;
import entity.OrderItemView;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderItemDAOImpl implements OrderItemDAO {

    @Override
    public boolean addItem(int orderId, int menuItemId, int quantity) {
        try (Connection conn = DBUtility.getConnection();
             CallableStatement cstmt = conn.prepareCall("{call proc_add_order_item(?,?,?)}")) {

            cstmt.setInt(1, orderId);
            cstmt.setInt(2, menuItemId);
            cstmt.setInt(3, quantity);

            return cstmt.executeUpdate() > 0;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<OrderItemView> getItems(int orderId) {
        List<OrderItemView> list = new ArrayList<>();

        try (Connection conn = DBUtility.getConnection();
             CallableStatement cstmt = conn.prepareCall("{call proc_get_order_items(?)}")) {

            cstmt.setInt(1, orderId);
            ResultSet rs = cstmt.executeQuery();

            while (rs.next()) {
                OrderItemView item = new OrderItemView(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("quantity"),
                        rs.getString("status"),
                        rs.getDouble("price")
                );
                list.add(item);
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return list;
    }

    @Override
    public String cancelItem(int orderItemId) {
        String result = "";

        try (Connection conn = DBUtility.getConnection();
             CallableStatement cstmt = conn.prepareCall("{call proc_cancel_order_item(?)}")) {

            cstmt.setInt(1, orderItemId);

            ResultSet rs = cstmt.executeQuery();
            if (rs.next()) {
                result = rs.getString("message");
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return result;
    }
//    @Override
//    public List<OrderItemView> getAllActiveItems() {
//        List<OrderItemView> list = new ArrayList<>();
//// WHERE oi.status != 'SERVED'
//        String sql = """
//        SELECT oi.id, m.name, oi.quantity, oi.status, m.price
//        FROM order_items oi
//        JOIN menu_items m ON oi.menu_item_id = m.id
//        WHERE oi.status IN ('PENDING','COOKING','READY')
//    """;
//
//        try (Connection conn = DBUtility.getConnection();
//             PreparedStatement ps = conn.prepareStatement(sql);
//             ResultSet rs = ps.executeQuery()) {
//
//            while (rs.next()) {
//                list.add(new OrderItemView(
//                        rs.getInt("id"),
//                        rs.getString("name"),
//                        rs.getInt("quantity"),
//                        rs.getString("status"),
//                        rs.getDouble("price")
//                ));
//            }
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//
//        return list;
//    }
    @Override
    public String updateStatus(int itemId, String status) {
        String result = "";

        try (Connection conn = DBUtility.getConnection();
             CallableStatement cstmt = conn.prepareCall("{call proc_update_order_item_status(?,?)}")) {

            cstmt.setInt(1, itemId);
            cstmt.setString(2, status);

            ResultSet rs = cstmt.executeQuery();
            if (rs.next()) {
                result = rs.getString("message");
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return result;
    }
//    @Override
//    public List<ChefView> getChefItems() {
//        List<ChefView> list = new ArrayList<>();
////        SELECT m.name, SUM(oi.quantity) AS total_quantity, MIN(oi.status) AS status
////        FROM order_items oi
////        JOIN menu_items m ON oi.menu_item_id = m.id
////        WHERE oi.status IN ('PENDING','COOKING')
////        GROUP BY m.name
//        String sql = """
//        SELECT\s
//            oi.order_id,
//            m.name,
//            SUM(oi.quantity) AS total_quantity,
//            MIN(oi.status) AS status
//        FROM order_items oi
//        JOIN menu_items m ON oi.menu_item_id = m.id
//        WHERE oi.status IN ('PENDING','COOKING')
//        GROUP BY oi.order_id, m.name
//        ORDER BY oi.order_id;
//    """;
//
//        try (Connection conn = DBUtility.getConnection();
//             PreparedStatement ps = conn.prepareStatement(sql);
//             ResultSet rs = ps.executeQuery()) {
//
//            while (rs.next()) {
//                list.add(new ChefView(
//                        rs.getString("name"),
//                        rs.getInt("total_quantity"),
//                        rs.getString("status")
//                ));
//            }
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//
//        return list;
//    }
//@Override
//public List<ChefView> getChefItems() {
//    List<ChefView> list = new ArrayList<>();
//
//    String sql = """
//        SELECT oi.order_id, m.name,
//               SUM(oi.quantity) AS total_quantity,
//               MIN(oi.status) AS status
//        FROM order_items oi
//        JOIN menu_items m ON oi.menu_item_id = m.id
//        WHERE oi.status IN ('PENDING','COOKING')
//        GROUP BY oi.order_id, m.name
//        ORDER BY oi.order_id
//    """;
//
//    try (Connection conn = DBUtility.getConnection();
//         PreparedStatement ps = conn.prepareStatement(sql);
//         ResultSet rs = ps.executeQuery()) {
//
//        while (rs.next()) {
//            list.add(new ChefView(
//                    rs.getInt("order_id"),   // 🔥 thêm field này
//                    rs.getString("name"),
//                    rs.getInt("total_quantity"),
//                    rs.getString("status")
//            ));
//        }
//
//    } catch (Exception e) {
//        e.printStackTrace();
//    }
//
//    return list;
//}
@Override
public List<OrderItemFullView> getAllItemsWithTable() {
    List<OrderItemFullView> list = new ArrayList<>();

    String sql = """
        SELECT o.table_id, m.name, oi.quantity, oi.status
        FROM order_items oi
        JOIN orders o ON oi.order_id = o.id
        JOIN menu_items m ON oi.menu_item_id = m.id
        WHERE oi.status != 'SERVED'
        ORDER BY o.table_id
    """;

    try (Connection conn = DBUtility.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            list.add(new OrderItemFullView(
                    rs.getInt("table_id"),
                    rs.getString("name"),
                    rs.getInt("quantity"),
                    rs.getString("status")
            ));
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return list;
}
    @Override
    public List<OrderItemFullView> getItemsByOrder(int orderId) {
        List<OrderItemFullView> list = new ArrayList<>();

        String sql = """
        SELECT o.table_id, m.name, oi.quantity, oi.status
        FROM order_items oi
        JOIN orders o ON oi.order_id = o.id
        JOIN menu_items m ON oi.menu_item_id = m.id
        WHERE oi.order_id = ?
    """;

        try (Connection conn = DBUtility.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, orderId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new OrderItemFullView(
                        rs.getInt("table_id"),
                        rs.getString("name"),
                        rs.getInt("quantity"),
                        rs.getString("status")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}