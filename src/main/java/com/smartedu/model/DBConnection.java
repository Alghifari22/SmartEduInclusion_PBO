package com.smartedu.model;

import java.sql.*;
import javax.swing.JOptionPane;

/**
 * Utility class untuk koneksi database terpusat.
 * Semua model menggunakan getConnection() dari class ini.
 */
public class DBConnection {

    private static final String URL      = "jdbc:mysql://localhost:3306/db_smartedu?serverTimezone=Asia/Jakarta";
    private static final String USER     = "root";
    private static final String PASSWORD = "";

    public static Connection getConnection() {
        Connection conn = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            JOptionPane.showMessageDialog(null,
                "Driver MySQL tidak ditemukan!\n" +
                "Pastikan mysql-connector-j sudah ada di library.",
                "Error Driver", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                "Gagal konek ke database!\n\n" +
                "Pastikan:\n" +
                "  1. XAMPP / MySQL sudah dijalankan\n" +
                "  2. Database 'db_smartedu' sudah dibuat\n" +
                "  3. Username: root, Password: (kosong)\n\n" +
                "Detail: " + e.getMessage(),
                "Error Koneksi Database", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
        return conn;
    }
}
