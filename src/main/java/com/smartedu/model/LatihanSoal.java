/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartedu.model;

/**
 *
 * @author Alghifari Ramadhan
 */
public class LatihanSoal {
    private String kodeMateri;
    private String judulMateri;
    private String judulModul;
    private int jumlahSoal;

    public LatihanSoal(String kodeMateri, String judulMateri, String judulModul, int jumlahSoal) {
        this.kodeMateri = kodeMateri;
        this.judulMateri = judulMateri;
        this.judulModul = judulModul;
        this.jumlahSoal = jumlahSoal;
    }

    public String getKodeMateri() { return kodeMateri; }
    public String getJudulMateri() { return judulMateri; }
    public String getJudulModul() { return judulModul; }
    public int getJumlahSoal() { return jumlahSoal; }
}
