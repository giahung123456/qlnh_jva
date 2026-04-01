package dao.impl;
import dao.itf.TableDAO;
import db.DBUtility;
import entity.DiningTable;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TableDAOImpl implements TableDAO {

    @Override
    public boolean addTable(DiningTable table) {
        try (Connection conn = DBUtility.getConnection();
             CallableStatement cstmt = conn.prepareCall("{call proc_add_table(?,?,?)}")) {

            cstmt.setInt(1, table.getTableNumber());
            cstmt.setInt(2, table.getCapacity());
            cstmt.setString(3, table.getStatus());

            return cstmt.executeUpdate() > 0;

        } catch (SQLException e) {

            // Lỗi trùng (duplicate key)
            if (e.getMessage().toLowerCase().contains("duplicate")
                    || e.getMessage().toLowerCase().contains("unique")) {

                System.out.println("Bàn đã tồn tại, không thể thêm!");

            } else {
                // Lỗi DB khác
                System.out.println("Lỗi cơ sở dữ liệu: " + e.getMessage());
            }

            return false;

        } catch (Exception e) {
            System.out.println("Lỗi hệ thống!");
            return false;
        }
    }

    @Override
    public List<DiningTable> getTables() {
        List<DiningTable> list = new ArrayList<>();

        try (Connection conn = DBUtility.getConnection();
             CallableStatement cstmt = conn.prepareCall("{call proc_get_tables()}")) {

            ResultSet rs = cstmt.executeQuery();

            while (rs.next()) {
                DiningTable t = new DiningTable();
                t.setId(rs.getInt("id"));
                t.setTableNumber(rs.getInt("table_number"));
                t.setCapacity(rs.getInt("capacity"));
                t.setStatus(rs.getString("status"));

                list.add(t);
            }

        } catch (Exception e) {
            System.out.println("Lỗi khi lấy danh sách bàn: " + e.getMessage());
        }

        return list;
    }

    @Override
    public boolean updateTable(DiningTable table) {
        try (Connection conn = DBUtility.getConnection();
             CallableStatement cstmt = conn.prepareCall("{call proc_update_table(?,?,?,?)}")) {

            cstmt.setInt(1, table.getId());
            cstmt.setInt(2, table.getTableNumber());
            cstmt.setInt(3, table.getCapacity());
            cstmt.setString(4, table.getStatus());

            return cstmt.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println(" Lỗi khi cập nhật bàn: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean deleteTable(int id) {
        try (Connection conn = DBUtility.getConnection();
             CallableStatement cstmt = conn.prepareCall("{call proc_delete_table(?)}")) {

            cstmt.setInt(1, id);
            return cstmt.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println(" Lỗi khi xóa bàn: " + e.getMessage());
            return false;
        }
    }
}