package com.smartedu.model;

/**
 *
 * @author alvi agung maulana
 */
import java.sql.*;
import java.util.ArrayList;

public class LaporanPerkembanganAnakModel {
    private Connection conn;

    public LaporanPerkembanganAnakModel() {
        conn = DBConnection.getConnection();
    }

    public void simpan(LaporanPerkembanganAnak laporan) {
        try {
            // Tabel di database: laporan_siswa
            String sql = "INSERT INTO laporan_siswa (kode_laporan, tahun_ajaran, rata_rata_nilai) "
                       + "VALUES (?, ?, ?)";

            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, laporan.getKodeLaporan());
            stmt.setString(2, laporan.getTahunAjaran() + "-01-01");
            stmt.setDouble(3, laporan.getRataRataNilai());
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void update(LaporanPerkembanganAnak laporan) {
        try {
            String sql = "UPDATE laporan_siswa SET tahun_ajaran=?, rata_rata_nilai=? WHERE kode_laporan=?";

            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, laporan.getTahunAjaran() + "-01-01");
            stmt.setDouble(2, laporan.getRataRataNilai());
            stmt.setString(3, laporan.getKodeLaporan());
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void delete(String kodeLaporan) {
        try {
            String sql = "DELETE FROM laporan_siswa WHERE kode_laporan=?";

            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, kodeLaporan);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public ArrayList<LaporanPerkembanganAnak> getAll() {
        ArrayList<LaporanPerkembanganAnak> list = new ArrayList<>();

        try {
            String sql = "SELECT kode_laporan, tahun_ajaran, rata_rata_nilai FROM laporan_siswa";

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                String tglStr = rs.getString("tahun_ajaran");
                String tahun = (tglStr != null && tglStr.length() >= 4) ? tglStr.substring(0, 4) : tglStr;

                list.add(new LaporanPerkembanganAnak(
                    rs.getString("kode_laporan"),
                    tahun,
                    rs.getDouble("rata_rata_nilai")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
}
