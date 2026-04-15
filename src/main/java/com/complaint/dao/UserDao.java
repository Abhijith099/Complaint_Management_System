package com.complaint.dao;

import com.complaint.model.User;
import com.complaint.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class UserDao {

    public boolean registerUser(User user) {

        boolean isRegistered = false;

        String sql = "INSERT INTO users (name, email, password, role) VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());
            ps.setString(4, user.getRole());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                isRegistered = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return isRegistered;
    }
}