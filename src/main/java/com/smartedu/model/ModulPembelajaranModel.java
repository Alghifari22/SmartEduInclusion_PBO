package com.smartedu.model;

/**
 *
 * @author alvi agung maulana
 */
import java.sql.*;
import java.util.ArrayList;

public class ModulPembelajaranModel {
    private Connection conn;

    public ModulPembelajaranModel() {
        conn = DBConnection.getConnection();
    }

    public void simpan(ModulPembelajaran modul) {
        try {
            // Tabel di database: modul
            String sql = "INSERT INTO modul (kode_modul, judul, deskripsi, kode_mapel, tanggal_dibuat) "
                       + "VALUES (?, ?, ?, ?, NOW())";

            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, modul.getKodeModul());
            stmt.setString(2, modul.getJudul());
            stmt.setString(3, modul.getDeskripsi());
            stmt.setString(4, modul.getKodeMapel());
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void update(ModulPembelajaran modul) {
        try {
            String sql = "UPDATE modul SET judul=?, deskripsi=?, kode_mapel=? WHERE kode_modul=?";

            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, modul.getJudul());
            stmt.setString(2, modul.getDeskripsi());
            stmt.setString(3, modul.getKodeMapel());
            stmt.setString(4, modul.getKodeModul());
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void delete(String kodeModul) {
        try {
            String sql = "DELETE FROM modul WHERE kode_modul=?";

            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, kodeModul);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public ArrayList<ModulPembelajaran> getAll() {
        ArrayList<ModulPembelajaran> list = new ArrayList<>();

        try {
            String sql = "SELECT m.kode_modul, m.judul, m.deskripsi, m.kode_mapel, "
                       + "m.tanggal_dibuat, mp.nama_mapel "
                       + "FROM modul m "
                       + "JOIN mata_pelajaran mp ON m.kode_mapel = mp.kode_mapel "
                       + "ORDER BY m.tanggal_dibuat DESC";

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                list.add(new ModulPembelajaran(
                    rs.getString("kode_modul"),
                    rs.getString("judul"),
                    rs.getString("deskripsi"),
                    rs.getString("kode_mapel"),
                    rs.getString("tanggal_dibuat"),
                    rs.getString("nama_mapel")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
}
