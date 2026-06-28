/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartedu.model;

/**
 *
 * @author Alghifari Ramadhan
 */
public class Materi {
    private String kodeMateri;
    private String judul;

    public Materi(String kodeMateri, String judul) {
        this.kodeMateri = kodeMateri;
        this.judul = judul;
    }

    public String getKodeMateri() {
        return kodeMateri;
    }

    public String getJudul() {
        return judul;
    }
}
