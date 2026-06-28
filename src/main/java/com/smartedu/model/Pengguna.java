/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartedu.model;

import java.util.Date;

/**
 *
 * @author Alghifari Ramadhan
 */
public class Pengguna {
    private String nipNisn;
    private String nama;
    private String email;
    private String tempatLahir;
    private Date tanggalLahir;
    private String role;
    private String jenisKelamin;
    private String password;
    private String alamat;

    public Pengguna(String nipNisn, String nama, String email, String tempatLahir,
                    Date tanggalLahir, String role, String jenisKelamin,
                    String password, String alamat) {
        this.nipNisn = nipNisn;
        this.nama = nama;
        this.email = email;
        this.tempatLahir = tempatLahir;
        this.tanggalLahir = tanggalLahir;
        this.role = role;
        this.jenisKelamin = jenisKelamin;
        this.password = password;
        this.alamat = alamat;
    }

    public String getNipNisn() { return nipNisn; }
    public String getNama() { return nama; }
    public String getEmail() { return email; }
    public String getTempatLahir() { return tempatLahir; }
    public Date getTanggalLahir() { return tanggalLahir; }
    public String getRole() { return role; }
    public String getJenisKelamin() { return jenisKelamin; }
    public String getPassword() { return password; }
    public String getAlamat() { return alamat; }
}
