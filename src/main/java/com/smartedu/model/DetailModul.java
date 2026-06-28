/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartedu.model;

/**
 *
 * @author Alghifari Ramadhan
 */
public class DetailModul {
    private String kodeModul;
    private String judul;
    private String deskripsi;
    private String namaMapel;

    public DetailModul(String kodeModul, String judul, String deskripsi, String namaMapel) {
        this.kodeModul = kodeModul;
        this.judul = judul;
        this.deskripsi = deskripsi;
        this.namaMapel = namaMapel;
    }

    public String getKodeModul() {
        return kodeModul;
    }

    public String getJudul() {
        return judul;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public String getNamaMapel() {
        return namaMapel;
    }
}
