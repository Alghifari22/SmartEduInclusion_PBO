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
public class DetailModulModel {
    private Connection conn;

    public DetailModulModel() {
        conn = DBConnection.getConnection();
    }

    public DetailModul getDetailModul(
            String kodeModul) {

        DetailModul modul = null;

        try {

            String sql =
                    "SELECT m.*, mp.nama_mapel " +
                    "FROM modul m " +
                    "JOIN mata_pelajaran mp " +
                    "ON m.kode_mapel = mp.kode_mapel " +
                    "WHERE m.kode_modul=?";

            PreparedStatement stmt =
                    conn.prepareStatement(sql);

            stmt.setString(1, kodeModul);

            ResultSet rs =
                    stmt.executeQuery();

            if (rs.next()) {

                modul =
                        new DetailModul(
                                rs.getString("kode_modul"),
                                rs.getString("judul"),
                                rs.getString("deskripsi"),
                                rs.getString("nama_mapel")
                        );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return modul;
    }

    public ArrayList<Materi> getMateriByModul(
            String kodeModul) {

        ArrayList<Materi> list =
                new ArrayList<>();

        try {

            String sql =
                    "SELECT * FROM materi " +
                    "WHERE kode_modul=?";

            PreparedStatement stmt =
                    conn.prepareStatement(sql);

            stmt.setString(1, kodeModul);

            ResultSet rs =
                    stmt.executeQuery();

            while (rs.next()) {

                list.add(
                        new Materi(
                                rs.getString("kode_materi"),
                                rs.getString("judul")
                        )
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
}
