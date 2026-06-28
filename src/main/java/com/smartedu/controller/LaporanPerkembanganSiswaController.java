/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartedu.controller;

/**
 *
 * @author alvi agung maulana
 */
import com.smartedu.model.LaporanPerkembanganSiswa;
import com.smartedu.model.LaporanPerkembanganSiswaModel;
import com.smartedu.view.ManajemenLaporanPerkembanganSiswa;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class LaporanPerkembanganSiswaController {
     private LaporanPerkembanganSiswaModel model;
    private ManajemenLaporanPerkembanganSiswa view;

    public LaporanPerkembanganSiswaController(ManajemenLaporanPerkembanganSiswa view) {
        this.view = view;
        this.model = new LaporanPerkembanganSiswaModel();

        view.addSimpanListener(new SimpanListener());
        view.addSimpanListener(e -> {
    System.out.println("Tombol simpan diklik");
});
        view.addUpdateListener(new UpdateListener());
        view.addDeleteListener(new DeleteListener());
        view.addTableMouseListener(new TableListener());

        updateTable();
    }

    private class SimpanListener implements ActionListener {
    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            LaporanPerkembanganSiswa laporan = new LaporanPerkembanganSiswa(
            view.getKodeLaporan(),
            view.getTahunAjaran(),
            view.getRataNilai()
        );

            boolean berhasil = model.simpan(laporan);

            if (berhasil) {
                JOptionPane.showMessageDialog(view, "Data laporan berhasil disimpan");
                loadData();
                view.clear();
            } else {
                JOptionPane.showMessageDialog(view, "Data laporan gagal disimpan");
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(view, "Rata-rata nilai harus berupa angka");
        }
    }
}

    class UpdateListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            LaporanPerkembanganSiswa laporan = new LaporanPerkembanganSiswa(
                view.getKodeLaporan(),
                view.getTahunAjaran(),
                view.getRataNilai()
            );

            model.update(laporan);
            updateTable();
            view.clear();

            JOptionPane.showMessageDialog(view, "Data laporan berhasil diupdate");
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

                JOptionPane.showMessageDialog(view, "Data laporan berhasil dihapus");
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
        ArrayList<LaporanPerkembanganSiswa> data = model.getAll();
        view.setTabelData(data);
    }
    
    private void loadData() {
    view.setTabelData(model.getAll());
    }
}
