/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartedu.model;

/**
 *
 * @author alvi agung maulana
 */
public class LaporanPerkembanganAnak {
     private String kodeLaporan;
    private String tahunAjaran;
    private double rataRataNilai;

    public LaporanPerkembanganAnak(String kodeLaporan, String tahunAjaran, double rataRataNilai) {
        this.kodeLaporan = kodeLaporan;
        this.tahunAjaran = tahunAjaran;
        this.rataRataNilai = rataRataNilai;
    }

    public String getKodeLaporan() {
        return kodeLaporan;
    }

    public String getTahunAjaran() {
        return tahunAjaran;
    }

    public double getRataRataNilai() {
        return rataRataNilai;
    }
}
