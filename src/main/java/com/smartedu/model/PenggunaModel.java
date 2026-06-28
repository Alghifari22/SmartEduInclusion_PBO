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
public class PenggunaModel {
    private Connection conn;

    public PenggunaModel() {
        conn = DBConnection.getConnection();
    }

    public void simpan(Pengguna p) {
        try {
            String sql = "INSERT INTO users "
                    + "(id_pengguna, nama, email, tempat_lahir, tanggal_lahir, role, jenis_kelamin, password, alamat) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, p.getNipNisn());
            stmt.setString(2, p.getNama());
            stmt.setString(3, p.getEmail());
            stmt.setString(4, p.getTempatLahir());
            stmt.setDate(
                5,
                new java.sql.Date(
                    p.getTanggalLahir().getTime()
                )
            );
            stmt.setString(6, p.getRole());
            stmt.setString(7, p.getJenisKelamin());
            stmt.setString(8, p.getPassword());
            stmt.setString(9, p.getAlamat());
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void update(Pengguna p) {
        try {
            String sql = "UPDATE users SET nama=?, email=?, tempat_lahir=?, tanggal_lahir=?, "
                    + "role=?, jenis_kelamin=?, password=?, alamat=? WHERE id_pengguna=?";

            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, p.getNama());
            stmt.setString(2, p.getEmail());
            stmt.setString(3, p.getTempatLahir());
            stmt.setDate(
                4,
                new java.sql.Date(
                    p.getTanggalLahir().getTime()
                )
            );
            stmt.setString(5, p.getRole());
            stmt.setString(6, p.getJenisKelamin());
            stmt.setString(7, p.getPassword());
            stmt.setString(8, p.getAlamat());
            stmt.setString(9, p.getNipNisn());
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void delete(String nipNisn) {
        try {
            String sql = "DELETE FROM users WHERE id_pengguna=?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, nipNisn);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public ArrayList<Pengguna> getAll() {
        ArrayList<Pengguna> list = new ArrayList<>();

        try {
            String sql = "SELECT * FROM users";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                list.add(new Pengguna(
                        rs.getString("id_pengguna"),
                        rs.getString("nama"),
                        rs.getString("email"),
                        rs.getString("tempat_lahir"),
                        rs.getDate("tanggal_lahir"),
                        rs.getString("role"),
                        rs.getString("jenis_kelamin"),
                        rs.getString("password"),
                        rs.getString("alamat")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
    
    public Pengguna getById(String nip){
        Pengguna p = null;

        try{
            String sql =
                "SELECT * FROM users WHERE id_pengguna=?";

            PreparedStatement stmt =
                conn.prepareStatement(sql);

            stmt.setString(1, nip);

            ResultSet rs = stmt.executeQuery();

            if(rs.next()){
                p = new Pengguna(
                    rs.getString("id_pengguna"),
                    rs.getString("nama"),
                    rs.getString("email"),
                    rs.getString("tempat_lahir"),
                    rs.getDate("tanggal_lahir"),
                    rs.getString("role"),
                    rs.getString("jenis_kelamin"),
                    rs.getString("password"),
                    rs.getString("alamat")
                );
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        return p;
    }
}
