/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartedu.model;

/**
 *
 * @author Alghifari Ramadhan
 */
public class Karyawan {
    private int id;
    private String nama;
    private String pekerjaan;
    private boolean gaji_umr;

    public Karyawan(int id, String nama, String pekerjaan, boolean gaji_umr) {
        this.id = id;
        this.nama = nama;
        this.pekerjaan = pekerjaan;
        this.gaji_umr = gaji_umr;
    }

    public int getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    public String getPekerjaan() {
        return pekerjaan;
    }

    public boolean isGajiUmr() {
        return gaji_umr;
    }
}
