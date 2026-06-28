/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartedu.model;

/**
 *
 * @author alvi agung maulana
 */
public class ModulPembelajaran {
    private String kodeModul;
    private String judul;
    private String deskripsi;
    private String kodeMapel;
    private String tanggalDibuat;
    private String namaMapel;

    public ModulPembelajaran(String kodeModul, String judul, String deskripsi, String kodeMapel, String namaMapel) {
        this.kodeModul = kodeModul;
        this.judul = judul;
        this.deskripsi = deskripsi;
        this.kodeMapel = kodeMapel;
        this.namaMapel = namaMapel;
    }

    public ModulPembelajaran(String kodeModul, String judul, String deskripsi,
                             String kodeMapel, String tanggalDibuat, String namaMapel) {
        this.kodeModul = kodeModul;
        this.judul = judul;
        this.deskripsi = deskripsi;
        this.kodeMapel = kodeMapel;
        this.tanggalDibuat = tanggalDibuat;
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

    public String getKodeMapel() {
        return kodeMapel;
    }

    public String getTanggalDibuat() {
        return tanggalDibuat;
    }

    public String getNamaMapel() {
        return namaMapel;
    }
}
