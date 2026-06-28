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
public class ModulModel {
    private Connection conn;

    public ModulModel() {
        conn = DBConnection.getConnection();
    }

    public ArrayList<Modul> getAllModul() {
        ArrayList<Modul> list = new ArrayList<>();

        try {
            String sql = "SELECT m.kode_modul, m.judul, mp.nama_mapel " +
                         "FROM modul m " +
                         "JOIN mata_pelajaran mp ON m.kode_mapel = mp.kode_mapel";

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                list.add(new Modul(
                        rs.getString("kode_modul"),
                        rs.getString("judul"),
                        rs.getString("nama_mapel")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public ArrayList<Modul> cariModul(String keyword) {
        ArrayList<Modul> list = new ArrayList<>();

        try {
            String sql = "SELECT m.kode_modul, m.judul, mp.nama_mapel " +
                         "FROM modul m " +
                         "JOIN mata_pelajaran mp ON m.kode_mapel = mp.kode_mapel " +
                         "WHERE m.judul LIKE ? OR mp.nama_mapel LIKE ?";

            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, "%" + keyword + "%");
            stmt.setString(2, "%" + keyword + "%");

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                list.add(new Modul(
                        rs.getString("kode_modul"),
                        rs.getString("judul"),
                        rs.getString("nama_mapel")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
}
