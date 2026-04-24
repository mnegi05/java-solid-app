package com.mnegi05.repository;

import com.mnegi05.config.DatabaseConfig;
import com.mnegi05.model.User;

import java.sql.*;

public class UserRepositoryImpl implements UserRepository {

    @Override
    public User findByUsername(String username) throws Exception {
        Connection conn = DatabaseConfig.getConnection();
        PreparedStatement stmt = conn.prepareStatement(
                "SELECT * FROM users WHERE username = ?");
        stmt.setString(1, username);

        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            return new User(
                    rs.getInt("id"),
                    rs.getString("username"),
                    rs.getString("password"));
        }
        return null;
    }

    @Override
    public void save(User user) throws Exception {
        Connection conn = DatabaseConfig.getConnection();
        PreparedStatement stmt = conn.prepareStatement(
                "INSERT INTO users(username, password) VALUES (?, ?)");
        stmt.setString(1, user.getUsername());
        stmt.setString(2, user.getPassword());
        stmt.executeUpdate();
    }
}
