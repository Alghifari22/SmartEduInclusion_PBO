/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartedu.model;

/**
 *
 * @author Alghifari Ramadhan
 */
public class SoalLatihan {
    private String kodeSoal;
    private String pertanyaan;
    private String gambar;
    private String opsiA;
    private String opsiB;
    private String opsiC;
    private String jawabanBenar;
    
    public SoalLatihan(String kodeSoal, String pertanyaan, String gambar,
                       String opsiA, String opsiB, String opsiC, String jawabanBenar) {
        this.kodeSoal = kodeSoal;
        this.pertanyaan = pertanyaan;
        this.gambar = gambar;
        this.opsiA = opsiA;
        this.opsiB = opsiB;
        this.opsiC = opsiC;
        this.jawabanBenar = jawabanBenar;
    }

    public String getKodeSoal() { return kodeSoal; }
    public String getPertanyaan() { return pertanyaan; }
    public String getGambar() { return gambar; }
    public String getOpsiA() { return opsiA; }
    public String getOpsiB() { return opsiB; }
    public String getOpsiC() { return opsiC; }
    public String getJawabanBenar() { return jawabanBenar; }
}
