/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartedu.model;

import java.sql.*;
import java.util.ArrayList;
/**
 *
 * @author Alghifari Ramadhan
 */
public class AssignMapelModel {
    private Connection conn;

    public AssignMapelModel() {
        conn = DBConnection.getConnection();
    }

    public ResultSet getDataGuruMapel() throws SQLException {
        String sql = "SELECT u.id_pengguna, u.nama, m.nama_mapel " +
                     "FROM users u " +
                     "LEFT JOIN mata_pelajaran m ON u.kode_mapel = m.kode_mapel " +
                     "WHERE u.role='Guru' " +
                     "AND u.kode_mapel IS NOT NULL";
        Statement stmt = conn.createStatement();
        return stmt.executeQuery(sql);
    }

    public ArrayList<ComboItem> getGuru() {
        ArrayList<ComboItem> list = new ArrayList<>();

        try {
            String sql = "SELECT id_pengguna, nama FROM users WHERE role='Guru'";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                list.add(new ComboItem(
                        rs.getString("id_pengguna"),
                        rs.getString("nama")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public ArrayList<ComboItem> getMapel() {
        ArrayList<ComboItem> list = new ArrayList<>();

        try {
            String sql = "SELECT kode_mapel, nama_mapel FROM mata_pelajaran";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                list.add(new ComboItem(
                        rs.getString("kode_mapel"),
                        rs.getString("nama_mapel")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
    
    public ResultSet getById(String idGuru) throws SQLException {
        String sql = "SELECT * FROM users WHERE id_pengguna=?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, idGuru);
        return stmt.executeQuery();
    }

    public void assignMapel(String idGuru, String kodeMapel) {
        try {
            String sql = "UPDATE users SET kode_mapel=? WHERE id_pengguna=? AND role='Guru'";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, kodeMapel);
            stmt.setString(2, idGuru);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void hapusAssign(String idGuru) {
        try {
            String sql = "UPDATE users SET kode_mapel=NULL WHERE id_pengguna=? AND role='Guru'";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, idGuru);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
