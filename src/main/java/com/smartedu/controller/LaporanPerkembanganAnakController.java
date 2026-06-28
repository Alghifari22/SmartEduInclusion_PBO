/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartedu.controller;

/**
 *
 * @author alvi agung maulana
 */
import com.smartedu.model.LaporanPerkembanganAnak;
import com.smartedu.model.LaporanPerkembanganAnakModel;
import com.smartedu.view.ManajemenLaporanPerkembanganAnak;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class LaporanPerkembanganAnakController {
     private LaporanPerkembanganAnakModel model;
    private ManajemenLaporanPerkembanganAnak view;

    public LaporanPerkembanganAnakController(ManajemenLaporanPerkembanganAnak view) {
        this.view = view;
        this.model = new LaporanPerkembanganAnakModel();

        view.addSimpanListener(new SimpanListener());
        view.addUpdateListener(new UpdateListener());
        view.addDeleteListener(new DeleteListener());
        view.addTableMouseListener(new TableListener());

        updateTable();
    }

    class SimpanListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            LaporanPerkembanganAnak laporan = new LaporanPerkembanganAnak(
                view.getKodeLaporan(),
                view.getTahunAjaran(),
                view.getRataRataNilai()
            );

            model.simpan(laporan);
            updateTable();
            view.clear();

            JOptionPane.showMessageDialog(view, "Data laporan anak berhasil disimpan");
        }
    }

    class UpdateListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            LaporanPerkembanganAnak laporan = new LaporanPerkembanganAnak(
                view.getKodeLaporan(),
                view.getTahunAjaran(),
                view.getRataRataNilai()
            );

            model.update(laporan);
            updateTable();
            view.clear();

            JOptionPane.showMessageDialog(view, "Data laporan anak berhasil diupdate");
        }
    }

    class DeleteListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String kodeLaporan = view.getKodeLaporan();

            if (kodeLaporan.isEmpty()) {
                JOptionPane.showMessageDialog(view, "Pilih data terlebih dahulu!");
                return;
            }

            int konfirmasi = JOptionPane.showConfirmDialog(
                view,
                "Yakin ingin menghapus laporan ini?",
                "Konfirmasi",
                JOptionPane.YES_NO_OPTION
            );

            if (konfirmasi == JOptionPane.YES_OPTION) {
                model.delete(kodeLaporan);
                updateTable();
                view.clear();

                JOptionPane.showMessageDialog(view, "Data laporan anak berhasil dihapus");
            }
        }
    }

    class TableListener extends MouseAdapter {
        @Override
        public void mouseClicked(MouseEvent e) {
            int row = view.getSelectedRow();

            if (row >= 0) {
                view.setKodeLaporan(view.getValueAt(row, 1).toString());
                view.setTahunAjaran(view.getValueAt(row, 2).toString());
                view.setRataNilai(view.getValueAt(row, 3).toString());
            }
        }
    }

    private void updateTable() {
        ArrayList<LaporanPerkembanganAnak> data = model.getAll();
        view.setTabelData(data);
    }
}
