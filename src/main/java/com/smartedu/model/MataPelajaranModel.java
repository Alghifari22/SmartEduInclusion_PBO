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
public class MataPelajaranModel {
    private Connection conn;

    public MataPelajaranModel() {
        conn = DBConnection.getConnection();
    }

    public void simpan(MataPelajaran mapel) {

        try {
            String sql =
                    "INSERT INTO mata_pelajaran(kode_mapel,nama_mapel) VALUES (?,?)";

            PreparedStatement stmt =
                    conn.prepareStatement(sql);

            stmt.setString(1, mapel.getKodeMapel());
            stmt.setString(2, mapel.getNamaMapel());

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void update(MataPelajaran mapel) {

        try {

            String sql =
                    "UPDATE mata_pelajaran SET nama_mapel=? WHERE kode_mapel=?";

            PreparedStatement stmt =
                    conn.prepareStatement(sql);

            stmt.setString(1, mapel.getNamaMapel());
            stmt.setString(2, mapel.getKodeMapel());

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void delete(String kodeMapel) {

        try {

            String sql =
                    "DELETE FROM mata_pelajaran WHERE kode_mapel=?";

            PreparedStatement stmt =
                    conn.prepareStatement(sql);

            stmt.setString(1, kodeMapel);

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public ArrayList<MataPelajaran> getAll() {

        ArrayList<MataPelajaran> list =
                new ArrayList<>();

        try {

            Statement stmt =
                    conn.createStatement();

            ResultSet rs =
                    stmt.executeQuery(
                            "SELECT * FROM mata_pelajaran");

            while (rs.next()) {

                list.add(
                        new MataPelajaran(
                                rs.getString("kode_mapel"),
                                rs.getString("nama_mapel")
                        )
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
}
