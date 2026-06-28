package com.smartedu.model;

/**
 *
 * @author alvi agung maulana
 */
import java.sql.*;
import java.util.ArrayList;

public class SoalModel {
    private Connection conn;

    public SoalModel() {
        conn = DBConnection.getConnection();
    }

    public void simpan(Soal soal) {
        try {
            // Tabel soal: kode_soal, pertanyaan, gambar, kode_materi (tidak ada tipe_soal)
            String sql = "INSERT INTO soal (kode_soal, pertanyaan, kode_materi) VALUES (?, ?, ?)";

            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, soal.getKodeSoal());
            stmt.setString(2, soal.getPertanyaan());
            stmt.setString(3, soal.getKodeMateri());
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void update(Soal soal) {
        try {
            String sql = "UPDATE soal SET pertanyaan=?, kode_materi=? WHERE kode_soal=?";

            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, soal.getPertanyaan());
            stmt.setString(2, soal.getKodeMateri());
            stmt.setString(3, soal.getKodeSoal());
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void delete(String kodeSoal) {
        try {
            String sql = "DELETE FROM soal WHERE kode_soal=?";

            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, kodeSoal);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public ArrayList<Soal> getAll() {
        ArrayList<Soal> list = new ArrayList<>();

        try {
            String sql = "SELECT kode_soal, pertanyaan, kode_materi FROM soal";

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                list.add(new Soal(
                    rs.getString("kode_soal"),
                    rs.getString("pertanyaan"),
                    rs.getString("kode_materi")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public ArrayList<String> getAllKodeMateri() {
        ArrayList<String> list = new ArrayList<>();

        try {
            String sql = "SELECT kode_materi, judul FROM materi ORDER BY kode_materi";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                list.add(rs.getString("kode_materi") + " - " + rs.getString("judul"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
}
