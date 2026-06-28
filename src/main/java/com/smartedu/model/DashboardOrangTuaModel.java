/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartedu.model;

/**
 *
 * @author alvi agung maulana
 */
import java.sql.*;
import java.util.ArrayList;

public class DashboardOrangTuaModel {
    private Connection conn;

    public DashboardOrangTuaModel() {
        conn = DBConnection.getConnection();
    }

    private String getIdAnak(String idOrangTua) {
        String sql = """
            SELECT id_pengguna
            FROM users
            WHERE role = 'Siswa'
            AND id_orang_tua = ?
            LIMIT 1
        """;

        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, idOrangTua);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getString("id_pengguna");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    public int getProgressBelajar(String idOrangTua) {
        String idAnak = getIdAnak(idOrangTua);
        if (idAnak == null) return 0;

        String sql = """
            SELECT 
                COUNT(*) AS total_materi,
                SUM(CASE WHEN status = 'Selesai' THEN 1 ELSE 0 END) AS selesai
            FROM progres_materi_siswa
            WHERE id_pengguna = ?
        """;

        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, idAnak);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int total = rs.getInt("total_materi");
                int selesai = rs.getInt("selesai");
                return total == 0 ? 0 : (int) Math.round((selesai * 100.0) / total);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;
    }

    public double getNilaiRataRata(String idOrangTua) {
        String idAnak = getIdAnak(idOrangTua);
        if (idAnak == null) return 0;

        String sql = "SELECT AVG(nilai) AS rata FROM nilai_siswa WHERE id_pengguna=?";

        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, idAnak);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return Math.round(rs.getDouble("rata") * 100.0) / 100.0;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;
    }

    public double getKuisTerakhir(String idOrangTua) {
        String idAnak = getIdAnak(idOrangTua);
        if (idAnak == null) return 0;

        String sql = """
            SELECT nilai
            FROM nilai_siswa
            WHERE id_pengguna = ?
            ORDER BY kode_nilai DESC
            LIMIT 1
        """;

        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, idAnak);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getDouble("nilai");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;
    }

    public ArrayList<Object[]> getProgressAnak(String idOrangTua) {
        ArrayList<Object[]> list = new ArrayList<>();

        String idAnak = getIdAnak(idOrangTua);
        if (idAnak == null) return list;

        String sql = """
            SELECT 
                u.nama,
                COUNT(p.kode_materi) AS total_materi,
                SUM(CASE WHEN p.status = 'Selesai' THEN 1 ELSE 0 END) AS selesai,
                SUM(CASE WHEN p.status = 'Belum Selesai' THEN 1 ELSE 0 END) AS belum_selesai
            FROM users u
            LEFT JOIN progres_materi_siswa p 
                ON p.id_pengguna = u.id_pengguna
            WHERE u.id_pengguna = ?
            GROUP BY u.id_pengguna, u.nama
        """;

        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, idAnak);

            ResultSet rs = ps.executeQuery();
            int no = 1;

            while (rs.next()) {
                int total = rs.getInt("total_materi");
                int selesai = rs.getInt("selesai");

                int progress = total == 0 ? 0 : (int) Math.round((selesai * 100.0) / total);

                list.add(new Object[]{
                    no++,
                    rs.getString("nama"),
                    progress + "%",
                    rs.getInt("belum_selesai"),
                    "Data terbaru"
                });
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
}
