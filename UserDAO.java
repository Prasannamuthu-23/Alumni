package com.alumni;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {

    // Register new alumni
    public String register(User u) {

        String sql = "INSERT INTO alumni_users "
            + "(username, password, email, batch, company, city, mentoring) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, u.getUsername());
            ps.setString(2, u.getPassword());
            ps.setString(3, u.getEmail());
            ps.setString(4, u.getBatch());
            ps.setString(5, u.getCompany());
            ps.setString(6, u.getCity());
            ps.setString(7, u.getMentoring());

            int result = ps.executeUpdate();

            if (result > 0) {
                return "SUCCESS";
            }

            return "Registration failed";

        } catch (SQLException e) {

            e.printStackTrace();

            if (e.getErrorCode() == 1062) {
                return "Username already exists";
            }

            return "Database error: " + e.getMessage();

        } catch (Exception e) {

            e.printStackTrace();
            return "Connection error: " + e.getMessage();
        }
    }

    // Login existing alumni
    public boolean login(String username, String password) {

        String sql = "SELECT id FROM alumni_users "
                   + "WHERE username = ? AND password = ?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }

    // Get all alumni
    public List<User> getAllUsers() {

        List<User> users = new ArrayList<>();

        String sql = "SELECT id, username, email, batch, "
                   + "company, city, mentoring "
                   + "FROM alumni_users ORDER BY id";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                User u = new User();

                u.setId(rs.getInt("id"));
                u.setUsername(rs.getString("username"));
                u.setEmail(rs.getString("email"));
                u.setBatch(rs.getString("batch"));
                u.setCompany(rs.getString("company"));
                u.setCity(rs.getString("city"));
                u.setMentoring(rs.getString("mentoring"));

                users.add(u);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return users;
    }
}