package com.smartedu.model;

/**
 *
 * @author alvi agung maulana
 * Kolom tipe_soal dihapus karena tidak ada di tabel soal di database.
 * Tabel soal: kode_soal, pertanyaan, gambar, kode_materi
 */
public class Soal {
    private String kodeSoal;
    private String pertanyaan;
    private String kodeMateri;

    public Soal(String kodeSoal, String pertanyaan, String kodeMateri) {
        this.kodeSoal = kodeSoal;
        this.pertanyaan = pertanyaan;
        this.kodeMateri = kodeMateri;
    }

    public String getKodeSoal() {
        return kodeSoal;
    }

    public String getPertanyaan() {
        return pertanyaan;
    }

    public String getKodeMateri() {
        return kodeMateri;
    }
}
