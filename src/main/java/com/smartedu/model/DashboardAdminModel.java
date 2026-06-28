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
public class DashboardAdminModel {
    private Connection conn;

    public DashboardAdminModel() {
        conn = DBConnection.getConnection();
    }

    public int getTotalPengguna() {
        return getCount("SELECT COUNT(*) FROM users");
    }

    public int getTotalGuru() {
        return getCount("SELECT COUNT(*) FROM users WHERE role='Guru'");
    }

    public int getTotalMapel() {
        return getCount("SELECT COUNT(*) FROM mata_pelajaran");
    }

    private int getCount(String sql) {
        int total = 0;

        try {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            if (rs.next()) {
                total = rs.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return total;
    }
}
