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
public class DetailMateriModel {
   private Connection conn;

    public DetailMateriModel() {
        conn = DBConnection.getConnection();
    }

    public DetailMateri getDetailMateri(String kodeMateri) {

        DetailMateri detail = null;

        try {

            String sql =
                "SELECT mt.kode_materi, " +
                "mt.judul AS judul_materi, " +
                "md.judul AS nama_modul, " +
                "mt.isi_materi " +
                "FROM materi mt " +
                "JOIN modul md ON mt.kode_modul = md.kode_modul " +
                "WHERE mt.kode_materi = ?";

            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, kodeMateri);

            System.out.println("==========================");
            System.out.println("Kode materi : " + kodeMateri);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {

                System.out.println("Data ditemukan");
                System.out.println("Judul       : " + rs.getString("judul_materi"));
                System.out.println("Modul       : " + rs.getString("nama_modul"));
                System.out.println("Isi Materi  : " + rs.getString("isi_materi"));

                detail = new DetailMateri(
                        rs.getString("kode_materi"),
                        rs.getString("judul_materi"),
                        rs.getString("nama_modul"),
                        rs.getString("isi_materi")
                );

            } else {

                System.out.println("Data TIDAK ditemukan untuk kode : " + kodeMateri);

            }

            System.out.println("==========================");

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return detail;
    }
}
