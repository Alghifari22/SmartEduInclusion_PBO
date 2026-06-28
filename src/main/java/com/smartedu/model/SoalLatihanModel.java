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
public class SoalLatihanModel {
    private Connection conn;

    public SoalLatihanModel() {
        conn = DBConnection.getConnection();
    }

    public ArrayList<SoalLatihan> getSoalByMateri(String kodeMateri) {
        ArrayList<SoalLatihan> list = new ArrayList<>();

        try {
            String sql =
                "SELECT s.kode_soal, s.pertanyaan, s.gambar, " +
                "j.opsi_a, j.opsi_b, j.opsi_c, j.jawaban_benar " +
                "FROM soal s " +
                "JOIN jawaban j ON s.kode_soal = j.kode_soal " +
                "WHERE s.kode_materi = ?";

            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, kodeMateri);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                list.add(new SoalLatihan(
                        rs.getString("kode_soal"),
                        rs.getString("pertanyaan"),
                        rs.getString("gambar"),
                        rs.getString("opsi_a"),
                        rs.getString("opsi_b"),
                        rs.getString("opsi_c"),
                        rs.getString("jawaban_benar")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public void simpanJawabanSiswa(String kodeJawabanSis, String idPengguna, String kodeSoal, String jawabanSiswa) {
        try {
            String sql =
                "INSERT INTO jawaban_siswa(kode_jawabansis, id_pengguna, kode_soal, jawaban) " +
                "VALUES (?, ?, ?, ?)";

            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, kodeJawabanSis);
            stmt.setString(2, idPengguna);
            stmt.setString(3, kodeSoal);
            stmt.setString(4, jawabanSiswa);

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateProgressMateri(String idPengguna, String kodeMateri) {
        try {
            String cek =
                "SELECT * FROM progres_materi_siswa " +
                "WHERE id_pengguna=? AND kode_materi=?";

            PreparedStatement psCek = conn.prepareStatement(cek);
            psCek.setString(1, idPengguna);
            psCek.setString(2, kodeMateri);

            ResultSet rs = psCek.executeQuery();

            if (rs.next()) {
                String sql =
                    "UPDATE progres_materi_siswa " +
                    "SET status='Selesai', tanggal_selesai=NOW() " +
                    "WHERE id_pengguna=? AND kode_materi=?";

                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setString(1, idPengguna);
                stmt.setString(2, kodeMateri);
                stmt.executeUpdate();

            } else {
                String sql =
                    "INSERT INTO progres_materi_siswa " +
                    "(id_pengguna, kode_materi, status, tanggal_mulai, tanggal_selesai) " +
                    "VALUES (?, ?, 'Selesai', NOW(), NOW())";

                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setString(1, idPengguna);
                stmt.setString(2, kodeMateri);
                stmt.executeUpdate();
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
