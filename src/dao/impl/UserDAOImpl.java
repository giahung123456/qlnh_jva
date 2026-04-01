package dao.impl;



import dao.itf.UserDAO;
import db.DBUtility;
import entity.User;
import entity.Role;
import entity.Status;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDAOImpl implements UserDAO {

    @Override
    public boolean addUser(User user) {
        boolean result = false;

        Connection conn = null;
        PreparedStatement pstmt = null;

        conn = DBUtility.getConnection();

        String sql = "INSERT INTO users(username, password, role, status, created_at) VALUES (?, ?, ?, ?, ?)";

        try {
            pstmt = conn.prepareStatement(sql);

            pstmt.setString(1, user.getUsername());
            pstmt.setString(2, user.getPassword());
            pstmt.setString(3, user.getRole().name());     // enum -> String
            pstmt.setString(4, user.getStatus().name());   // enum -> String
            pstmt.setTimestamp(5, Timestamp.valueOf(user.getCreatedAt()));

            int i = pstmt.executeUpdate();
            if (i > 0) {
                result = true;
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            DBUtility.clossAll(conn, pstmt, null);
        }

        return result;
    }

    @Override
    public List<User> getUsers() {
        List<User> users = new ArrayList<>();

        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        conn = DBUtility.getConnection();

        String sql = "SELECT * FROM users";

        try {
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                User user = new User();

                user.setId(rs.getInt("id"));
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));

                // String -> enum
                user.setRole(Role.valueOf(rs.getString("role")));
                user.setStatus(Status.valueOf(rs.getString("status")));

                user.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());

                users.add(user);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            DBUtility.clossAll(conn, pstmt, rs);
        }

        return users;
    }
    @Override
    public boolean existsByUsername(String username) {
        String sql = "SELECT COUNT(*) FROM users WHERE username = ?";

        try (Connection conn = DBUtility.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1) > 0; // >0 là đã tồn tại
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return false;
    }
    @Override
    public boolean updateUser(User user) {
        String sql = "UPDATE users SET password=?, role=?, status=? WHERE id=?";

        try (Connection conn = DBUtility.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, user.getPassword());
            ps.setString(2, user.getRole().name());
            ps.setString(3, user.getStatus().name());
            ps.setInt(4, user.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}