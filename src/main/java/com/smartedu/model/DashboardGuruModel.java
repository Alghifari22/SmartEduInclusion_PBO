package com.smartedu.model;

import java.sql.*;
import java.util.ArrayList;

public class DashboardGuruModel {

    private Connection conn;

    public DashboardGuruModel() {
        try {
            String url = "jdbc:mysql://localhost:3306/db_smartedu?serverTimezone=Asia/Jakarta";
            conn = DriverManager.getConnection(url, "root", "");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public String getKodeMapelGuru(String idGuru) {
        String sql = "SELECT kode_mapel FROM users WHERE id_pengguna = ? AND role = 'Guru'";

        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, idGuru);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getString("kode_mapel");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    public int getTotalSiswa() {
        String sql = "SELECT COUNT(*) FROM users WHERE role = 'Siswa'";
        return getCount(sql);
    }

    public int getTotalMateriGuru(String idGuru) {
        String kodeMapel = getKodeMapelGuru(idGuru);

        if (kodeMapel == null) {
            return 0;
        }

        String sql = """
            SELECT COUNT(*)
            FROM materi m
            JOIN modul mo ON mo.kode_modul = m.kode_modul
            WHERE mo.kode_mapel = ?
        """;

        return getCountParam(sql, kodeMapel);
    }

    public int getSiswaTertinggal(String idGuru) {
        String kodeMapel = getKodeMapelGuru(idGuru);

        if (kodeMapel == null) {
            return 0;
        }

        String sql = """
            SELECT COUNT(DISTINCT p.id_pengguna)
            FROM progres_materi_siswa p
            JOIN users u ON u.id_pengguna = p.id_pengguna
            JOIN materi m ON m.kode_materi = p.kode_materi
            JOIN modul mo ON mo.kode_modul = m.kode_modul
            WHERE u.role = 'Siswa'
            AND mo.kode_mapel = ?
            AND p.status = 'Belum Selesai'
        """;

        return getCountParam(sql, kodeMapel);
    }

    public ArrayList<Object[]> getDaftarSiswaProgress(String idGuru) {
        ArrayList<Object[]> list = new ArrayList<>();

        String kodeMapel = getKodeMapelGuru(idGuru);

        if (kodeMapel == null) {
            return list;
        }

        int totalMateri = getTotalMateriGuru(idGuru);

        String sql = """
            SELECT 
                u.nama,
                COUNT(DISTINCT CASE WHEN p.status = 'Selesai' THEN p.kode_materi END) AS materi_selesai,
                COUNT(DISTINCT js.kode_jawabansis) AS total_jawaban
            FROM users u
            LEFT JOIN progres_materi_siswa p 
                ON p.id_pengguna = u.id_pengguna
            LEFT JOIN materi m 
                ON m.kode_materi = p.kode_materi
            LEFT JOIN modul mo 
                ON mo.kode_modul = m.kode_modul
            LEFT JOIN soal s 
                ON s.kode_materi = m.kode_materi
            LEFT JOIN jawaban_siswa js 
                ON js.id_pengguna = u.id_pengguna 
                AND js.kode_soal = s.kode_soal
            WHERE u.role = 'Siswa'
            AND (mo.kode_mapel = ? OR mo.kode_mapel IS NULL)
            GROUP BY u.id_pengguna, u.nama
            ORDER BY u.nama
        """;

        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, kodeMapel);

            ResultSet rs = ps.executeQuery();

            int no = 1;

            while (rs.next()) {
                int selesai = rs.getInt("materi_selesai");

                int progress = totalMateri == 0
                        ? 0
                        : (int) Math.round((selesai * 100.0) / totalMateri);

                int totalJawaban = rs.getInt("total_jawaban");

                String kuisTerakhir = totalJawaban == 0
                        ? "Belum mengerjakan"
                        : totalJawaban + " jawaban";

                list.add(new Object[]{
                    no++,
                    rs.getString("nama"),
                    progress + "%",
                    kuisTerakhir
                });
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    private int getCount(String sql) {
        try {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;
    }

    private int getCountParam(String sql, String param) {
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, param);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;
    }
}