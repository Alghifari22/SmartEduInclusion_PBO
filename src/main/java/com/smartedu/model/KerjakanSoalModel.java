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
public class KerjakanSoalModel {
    private Connection conn;

    public KerjakanSoalModel() {
        conn = DBConnection.getConnection();
    }

    public ArrayList<LatihanSoal> getAllLatihan() {
        ArrayList<LatihanSoal> list = new ArrayList<>();

        try {
            String sql =
                "SELECT mt.kode_materi, mt.judul AS judul_materi, " +
                "md.judul AS judul_modul, COUNT(s.kode_soal) AS jumlah_soal " +
                "FROM materi mt " +
                "JOIN modul md ON mt.kode_modul = md.kode_modul " +
                "JOIN soal s ON mt.kode_materi = s.kode_materi " +
                "GROUP BY mt.kode_materi, mt.judul, md.judul";

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                list.add(new LatihanSoal(
                        rs.getString("kode_materi"),
                        rs.getString("judul_materi"),
                        rs.getString("judul_modul"),
                        rs.getInt("jumlah_soal")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public ArrayList<LatihanSoal> cariLatihan(String keyword) {
        ArrayList<LatihanSoal> list = new ArrayList<>();

        try {
            String sql =
                "SELECT mt.kode_materi, mt.judul AS judul_materi, " +
                "md.judul AS judul_modul, COUNT(s.kode_soal) AS jumlah_soal " +
                "FROM materi mt " +
                "JOIN modul md ON mt.kode_modul = md.kode_modul " +
                "JOIN soal s ON mt.kode_materi = s.kode_materi " +
                "WHERE mt.judul LIKE ? OR md.judul LIKE ? " +
                "GROUP BY mt.kode_materi, mt.judul, md.judul";

            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, "%" + keyword + "%");
            stmt.setString(2, "%" + keyword + "%");

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                list.add(new LatihanSoal(
                        rs.getString("kode_materi"),
                        rs.getString("judul_materi"),
                        rs.getString("judul_modul"),
                        rs.getInt("jumlah_soal")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
}
