/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartedu.controller;

import com.smartedu.model.KerjakanSoalModel;
import com.smartedu.model.SoalLatihan;
import com.smartedu.model.SoalLatihanModel;
import com.smartedu.view.KerjakanSoalPanel;
import java.awt.event.*;
import java.util.*;
import javax.swing.JOptionPane;

/**
 *
 * @author Alghifari Ramadhan
 */
public class SoalLatihanController {
    private KerjakanSoalPanel view;
    private SoalLatihanModel model;

    private ArrayList<SoalLatihan> listSoal;
    private HashMap<String, String> jawabanSiswa = new HashMap<>();

    private int index = 0;
    private String idPengguna;
    private String kodeMateri;

    public SoalLatihanController(KerjakanSoalPanel view, String idPengguna, String kodeMateri) {
        this.view = view;
        this.model = new SoalLatihanModel();
        this.idPengguna = idPengguna;
        this.kodeMateri = kodeMateri;

        view.addSebelumnyaListener(new SebelumnyaListener());
        view.addSelanjutnyaListener(new SelanjutnyaListener());
        view.addSubmitListener(new SubmitListener());

        loadSoal();
    }

    private void loadSoal() {
        listSoal = model.getSoalByMateri(kodeMateri);

        if (listSoal.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Soal belum tersedia.");
            return;
        }

        view.setNavigasiNomor(listSoal.size(), nomor -> {
            simpanJawabanSementara();
            index = nomor;
            tampilkanSoal();
        });

        tampilkanSoal();
    }

    private void tampilkanSoal() {
        SoalLatihan soal = listSoal.get(index);

        view.setNoSoal(index + 1, listSoal.size());
        view.setPertanyaan(soal.getPertanyaan());
        view.setPilihan(soal.getOpsiA(), soal.getOpsiB(), soal.getOpsiC());

        String jawaban = jawabanSiswa.get(soal.getKodeSoal());
        view.setJawabanTerpilih(jawaban);

        view.setButtonState(index > 0, index < listSoal.size() - 1);
    }

    private void simpanJawabanSementara() {
        if (listSoal == null || listSoal.isEmpty()) return;

        String jawaban = view.getJawabanTerpilih();

        if (jawaban != null) {
            String kodeSoal = listSoal.get(index).getKodeSoal();
            jawabanSiswa.put(kodeSoal, jawaban);
        }
    }

    class SebelumnyaListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            simpanJawabanSementara();

            if (index > 0) {
                index--;
                tampilkanSoal();
            }
        }
    }

    class SelanjutnyaListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            simpanJawabanSementara();

            if (index < listSoal.size() - 1) {
                index++;
                tampilkanSoal();
            }
        }
    }

    class SubmitListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            simpanJawabanSementara();

            if (jawabanSiswa.size() < listSoal.size()) {
                int konfirmasi = JOptionPane.showConfirmDialog(
                        view,
                        "Masih ada soal yang belum dijawab. Tetap submit?",
                        "Konfirmasi",
                        JOptionPane.YES_NO_OPTION
                );

                if (konfirmasi != JOptionPane.YES_OPTION) return;
            }

            int benar = 0;

            for (SoalLatihan soal : listSoal) {
                String jawab = jawabanSiswa.get(soal.getKodeSoal());

                if (jawab == null) {
                    jawab = "-";
                }

                String status = jawab.equalsIgnoreCase(soal.getJawabanBenar())
                        ? "Benar"
                        : "Salah";

                if (status.equals("Benar")) {
                    benar++;
                }

                String kodeJawabanSis = "JWS-" + System.currentTimeMillis();
                model.simpanJawabanSiswa(
                        kodeJawabanSis,
                        idPengguna,
                        soal.getKodeSoal(),
                        jawab
                );
            }

            model.updateProgressMateri(idPengguna, kodeMateri);

            JOptionPane.showMessageDialog(
                    view,
                    "Jawaban berhasil disubmit!\nNilai: " + benar + "/" + listSoal.size()
            );
        }
    }
}
