
package dao.impl;
import dao.itf.MenuItemDAO;

import db.DBUtility;
import entity.MenuItem;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MenuItemDAOImpl implements MenuItemDAO {

    @Override
    public List<MenuItem> getMenuItems() {
        List<MenuItem> list = new ArrayList<>();

        Connection conn = null;
        CallableStatement cstmt = null;
        ResultSet rs = null;

        conn = DBUtility.getConnection();

        try {
            cstmt = conn.prepareCall("{ call proc_get_all_menu_items() }");
            rs = cstmt.executeQuery();

            while (rs.next()) {
                MenuItem item = new MenuItem();

                item.setId(rs.getInt("id"));
                item.setName(rs.getString("name"));
                item.setPrice(rs.getDouble("price"));
                item.setType(rs.getString("type"));

                // ⚠️ stock có thể null
                int stock = rs.getInt("stock");
                if (rs.wasNull()) {
                    item.setStock(null);
                } else {
                    item.setStock(stock);
                }

                item.setStatus(rs.getString("status"));

                list.add(item);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            DBUtility.clossAll(conn, cstmt, rs);
        }

        return list;
    }

    @Override
    public boolean createMenuItem(MenuItem item) {
        boolean result = false;

        Connection conn = null;
        CallableStatement cstmt = null;

        conn = DBUtility.getConnection();

        try {
            cstmt = conn.prepareCall("{ call proc_add_menu_item(?,?,?,?,?) }");

            cstmt.setString(1, item.getName());
            cstmt.setDouble(2, item.getPrice());
            cstmt.setString(3, item.getType());

            // ⚠️ xử lý null cho stock
            if (item.getStock() == null) {
                cstmt.setNull(4, Types.INTEGER);
            } else {
                cstmt.setInt(4, item.getStock());
            }

            cstmt.setString(5, item.getStatus());

            int i = cstmt.executeUpdate();
            if (i > 0) {
                result = true;
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            DBUtility.clossAll(conn, cstmt, null);
        }

        return result;
    }
    @Override
    public boolean updateMenuItem(MenuItem item) {
        boolean result = false;

        try (Connection conn = DBUtility.getConnection();
             CallableStatement cstmt = conn.prepareCall("{ call proc_update_menu_item(?,?,?,?,?,?) }")) {

            cstmt.setInt(1, item.getId());
            cstmt.setString(2, item.getName());
            cstmt.setDouble(3, item.getPrice());
            cstmt.setString(4, item.getType());

            if (item.getStock() == null) {
                cstmt.setNull(5, Types.INTEGER);
            } else {
                cstmt.setInt(5, item.getStock());
            }

            cstmt.setString(6, item.getStatus());

            result = cstmt.executeUpdate() > 0;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return result;
    }
    @Override
    public boolean deleteMenuItem(int id) {
        boolean result = false;

        try (Connection conn = DBUtility.getConnection();
             CallableStatement cstmt = conn.prepareCall("{ call proc_delete_menu_item(?) }")) {

            cstmt.setInt(1, id);
            result = cstmt.executeUpdate() > 0;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return result;
    }
    @Override
    public List<MenuItem> searchMenuItem(String name) {
        List<MenuItem> list = new ArrayList<>();

        try (Connection conn = DBUtility.getConnection();
             CallableStatement cstmt = conn.prepareCall("{ call proc_search_menu_item(?) }")) {

            cstmt.setString(1, name);
            ResultSet rs = cstmt.executeQuery();

            while (rs.next()) {
                MenuItem item = new MenuItem();

                item.setId(rs.getInt("id"));
                item.setName(rs.getString("name"));
                item.setPrice(rs.getDouble("price"));
                item.setType(rs.getString("type"));

                int stock = rs.getInt("stock");
                if (rs.wasNull()) item.setStock(null);
                else item.setStock(stock);

                item.setStatus(rs.getString("status"));

                list.add(item);
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return list;
    }
}