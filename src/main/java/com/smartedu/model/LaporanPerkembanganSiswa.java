/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartedu.model;

import com.smartedu.controller.LaporanPerkembanganSiswaController;

/**
 *
 * @author alvi agung maulana
 */
public class LaporanPerkembanganSiswa {
    private String kodeLaporan;
    private String tahunAjaran;
    private double rataRataNilai;

    public LaporanPerkembanganSiswa(String kodeLaporan, String tahunAjaran, double rataRataNilai) {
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
