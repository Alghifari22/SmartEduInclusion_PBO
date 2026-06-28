/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartedu.model;

/**
 *
 * @author Alghifari Ramadhan
 */
public class DetailMateri {
    private String kodeMateri;
    private String judulMateri;
    private String namaModul;
    private String isiMateri;
    
    public DetailMateri(String kodeMateri, String judulMateri, String namaModul, String isiMateri) {
        this.kodeMateri = kodeMateri;
        this.judulMateri = judulMateri;
        this.namaModul = namaModul;
        this.isiMateri = isiMateri;
    }

    public String getKodeMateri() {
        return kodeMateri;
    }

    public String getJudulMateri() {
        return judulMateri;
    }

    public String getNamaModul() {
        return namaModul;
    }

    public String getIsiMateri() {
        return isiMateri;
    }
}
