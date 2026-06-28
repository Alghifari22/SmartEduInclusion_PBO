/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartedu.model;

/**
 *
 * @author Alghifari Ramadhan
 */
public class Modul {
    private String kodeModul;
    private String judul;
    private String namaMapel;

    public Modul(String kodeModul, String judul, String namaMapel) {
        this.kodeModul = kodeModul;
        this.judul = judul;
        this.namaMapel = namaMapel;
    }

    public String getKodeModul() {
        return kodeModul;
    }

    public String getJudul() {
        return judul;
    }

    public String getNamaMapel() {
        return namaMapel;
    }
}
