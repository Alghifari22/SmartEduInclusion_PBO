package com.smartedu.controller;

/**
 *
 * @author alvi agung maulana
 */
import com.smartedu.model.Soal;
import com.smartedu.model.SoalModel;
import com.smartedu.view.ManajemenSoal;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class SoalController {
    private SoalModel model;
    private ManajemenSoal view;

    public SoalController(ManajemenSoal view) {
        this.view = view;
        this.model = new SoalModel();

        view.addSimpanListener(new SimpanListener());
        view.addUpdateListener(new UpdateListener());
        view.addDeleteListener(new DeleteListener());
        view.addTableMouseListener(new TableListener());

        loadKodeMateriCombo();
        updateTable();
    }

    private void loadKodeMateriCombo() {
        ArrayList<String> listMateri = model.getAllKodeMateri();
        view.setKodeMateriCombo(listMateri);
    }

    class SimpanListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (view.getKodeSoal().isEmpty() || view.getPertanyaan().isEmpty()) {
                JOptionPane.showMessageDialog(view, "Kode Soal dan Pertanyaan harus diisi!");
                return;
            }
            Soal soal = new Soal(
                view.getKodeSoal(),
                view.getPertanyaan(),
                view.getKodeMateri()
            );
            model.simpan(soal);
            updateTable();
            view.clear();
            JOptionPane.showMessageDialog(view, "Data soal berhasil disimpan");
        }
    }

    class UpdateListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            Soal soal = new Soal(
                view.getKodeSoal(),
                view.getPertanyaan(),
                view.getKodeMateri()
            );
            model.update(soal);
            updateTable();
            view.clear();
            JOptionPane.showMessageDialog(view, "Data soal berhasil diupdate");
        }
    }

    class DeleteListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String kodeSoal = view.getKodeSoal();
            if (kodeSoal.isEmpty()) {
                JOptionPane.showMessageDialog(view, "Pilih data terlebih dahulu!");
                return;
            }
            int konfirmasi = JOptionPane.showConfirmDialog(
                view, "Yakin ingin menghapus soal ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION
            );
            if (konfirmasi == JOptionPane.YES_OPTION) {
                model.delete(kodeSoal);
                updateTable();
                view.clear();
                JOptionPane.showMessageDialog(view, "Data soal berhasil dihapus");
            }
        }
    }

    class TableListener extends MouseAdapter {
        @Override
        public void mouseClicked(MouseEvent e) {
            int row = view.getSelectedRow();
            if (row >= 0) {
                // kolom tabel: 0=No, 1=KodeSoal, 2=Pertanyaan, 3=KodeMateri
                view.setKodeSoal(view.getValueAt(row, 1).toString());
                view.setPertanyaan(view.getValueAt(row, 2).toString());
                view.setKodeMateri(view.getValueAt(row, 3).toString());
            }
        }
    }

    private void updateTable() {
        ArrayList<Soal> data = model.getAll();
        view.setTabelData(data);
    }
}
