/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartedu.model;

import java.sql.*;
/**
 *
 * @author Alghifari Ramadhan
 */
public class LoginModel {
    private Connection conn;

    public LoginModel() {
        conn = DBConnection.getConnection();
    }

    public Pengguna login(String email, String password) {
        if (conn == null) return null;

        Pengguna pengguna = null;

        try {
            String sql = "SELECT * FROM users WHERE email=? AND password=?";

            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, email);
            stmt.setString(2, password);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                pengguna = new Pengguna(
                        rs.getString("id_pengguna"),
                        rs.getString("nama"),
                        rs.getString("email"),
                        rs.getString("tempat_lahir"),
                        rs.getDate("tanggal_lahir"),
                        rs.getString("role"),
                        rs.getString("jenis_kelamin"),
                        rs.getString("password"),
                        rs.getString("alamat")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return pengguna;
    }
}
