    package com.smartedu.model;

/**
 *
 * @author alvi agung maulana
 */
import java.sql.*;
import java.util.ArrayList;

public class LaporanPerkembanganSiswaModel {
    private Connection conn;

    public LaporanPerkembanganSiswaModel() {
        conn = DBConnection.getConnection();
    }

   public boolean simpan(LaporanPerkembanganSiswa laporan) {
    String sql = "INSERT INTO laporan_siswa "
            + "(kode_laporan, tahun_ajaran, rata_rata_nilai) "
            + "VALUES (?, ?, ?)";

    try {
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, laporan.getKodeLaporan());
        ps.setString(2, laporan.getTahunAjaran());
        ps.setDouble(3, laporan.getRataRataNilai());
        ps.executeUpdate();
        return true;
    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}

public boolean update(LaporanPerkembanganSiswa laporan) {
    String sql = "UPDATE laporan_siswa "
            + "SET tahun_ajaran=?, rata_rata_nilai=? "
            + "WHERE kode_laporan=?";

    try {
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, laporan.getTahunAjaran());
        ps.setDouble(2, laporan.getRataRataNilai());
        ps.setString(3, laporan.getKodeLaporan());
        ps.executeUpdate();
        return true;
    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}

public boolean delete(String kodeLaporan) {
    String sql = "DELETE FROM laporan_siswa WHERE kode_laporan=?";

    try {
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, kodeLaporan);
        ps.executeUpdate();
        return true;
    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}

public ArrayList<LaporanPerkembanganSiswa> getAll() {
    ArrayList<LaporanPerkembanganSiswa> list = new ArrayList<>();

    String sql = "SELECT kode_laporan, tahun_ajaran, rata_rata_nilai "
            + "FROM laporan_siswa";

    try {
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            list.add(new LaporanPerkembanganSiswa(
                    rs.getString("kode_laporan"),
                    rs.getString("tahun_ajaran"),
                    rs.getDouble("rata_rata_nilai")
            ));
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }

    return list;
}
}