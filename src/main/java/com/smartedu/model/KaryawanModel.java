/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartedu.model;

import java.sql.*;
import javax.swing.JOptionPane;
/**
 *
 * @author Alghifari Ramadhan
 */
public class KaryawanModel {
    private Connection conn;
    
    public KaryawanModel(){
        conn = DBConnection.getConnection();
    }
    public void simpan(Karyawan k){
        try {
            String sql = "INSERT INTO karyawan (id, nama, pekerjaan, gaji_umr) VALUES (?,?,?,?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, k.getId());
            stmt.setString(2, k.getNama());
            stmt.setString(3, k.getPekerjaan());
            stmt.setBoolean(4, k.isGajiUmr());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public void delete(int id){
        try{
            String sql = "DELETE FROM karyawan WHERE id=?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }catch(SQLException e){
            e.printStackTrace();
        }
    }
}
