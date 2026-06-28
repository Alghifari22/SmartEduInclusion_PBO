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
public class DashboardSiswaModel {
    private Connection conn;

    public DashboardSiswaModel() {
        conn = DBConnection.getConnection();
    }

    public int getTotalModul() {
        return getCount("SELECT COUNT(*) FROM modul");
    }

    public int getMateriSelesai(String idSiswa) {
        return getCount(
            "SELECT COUNT(*) FROM progres_materi_siswa " +
            "WHERE id_pengguna='" + idSiswa + "' " +
            "AND status='Selesai'"
        );
    }

    public int getMateriBelumSelesai(String idSiswa) {
        return getCount(
            "SELECT COUNT(*) FROM progres_materi_siswa " +
            "WHERE id_pengguna='" + idSiswa + "' " +
            "AND status='Belum Selesai'"
        );
    }

    public ArrayList<String[]> getMateriTerbaru() {
        ArrayList<String[]> list = new ArrayList<>();

        try {
            String sql =
                "SELECT mt.judul AS judul_materi, md.judul AS judul_modul " +
                "FROM materi mt " +
                "JOIN modul md ON mt.kode_modul = md.kode_modul " +
                "ORDER BY mt.kode_materi DESC LIMIT 10";

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                list.add(new String[]{
                    rs.getString("judul_materi"),
                    rs.getString("judul_modul")
                });
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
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
