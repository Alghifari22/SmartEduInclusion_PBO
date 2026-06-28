    /*
     * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
     * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
     */
    package com.smartedu.controller;

    /**
     *
     * @author alvi agung maulana
     */
import com.smartedu.model.ModulPembelajaran;
import com.smartedu.model.ModulPembelajaranModel;
import com.smartedu.model.MataPelajaranModel;
import com.smartedu.model.ComboItem;
import com.smartedu.view.ManajemenModulPembelajaran;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.JOptionPane;
    
   public class ModulPembelajaranController {
       private ModulPembelajaranModel model;
       private ManajemenModulPembelajaran view;

    public ModulPembelajaranController(ManajemenModulPembelajaran view) {
        this.view = view;
        this.model = new ModulPembelajaranModel();

        view.addSimpanListener(new SimpanListener());
        view.addUpdateListener(new UpdateListener());
        view.addDeleteListener(new DeleteListener());
        view.addTableMouseListener(new TableListener());

        loadKodeMapelCombo();
        updateTable();
    }

    private void loadKodeMapelCombo() {
        MataPelajaranModel mapelModel = new MataPelajaranModel();
        ArrayList<com.smartedu.model.MataPelajaran> listMapel = mapelModel.getAll();
        ArrayList<ComboItem> comboList = new ArrayList<>();
        for (com.smartedu.model.MataPelajaran m : listMapel) {
            comboList.add(new ComboItem(m.getKodeMapel(), m.getNamaMapel()));
        }
        view.setKodeMapelCombo(comboList);
    }

    class SimpanListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            ModulPembelajaran modul = new ModulPembelajaran(
                view.getKodeModul(),
                view.getJudul(),
                view.getDeskripsi(),
                view.getKodeMapel(),
                view.getNamaMapel()
            );

            model.simpan(modul);
            updateTable();
            view.clear();

            JOptionPane.showMessageDialog(view, "Data modul berhasil disimpan");
        }
    }

    class UpdateListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            ModulPembelajaran modul = new ModulPembelajaran(
                view.getKodeModul(),
                view.getJudul(),
                view.getDeskripsi(),
                view.getKodeMapel(),
                view.getNamaMapel()
            );

            model.update(modul);
            updateTable();
            view.clear();

            JOptionPane.showMessageDialog(view, "Data modul berhasil diupdate");
        }
    }

    class DeleteListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String kodeModul = view.getKodeModul();

            if (kodeModul.isEmpty()) {
                JOptionPane.showMessageDialog(view, "Pilih data terlebih dahulu!");
                return;
            }

            int konfirmasi = JOptionPane.showConfirmDialog(
                view,
                "Yakin ingin menghapus modul ini?",
                "Konfirmasi",
                JOptionPane.YES_NO_OPTION
            );

            if (konfirmasi == JOptionPane.YES_OPTION) {
                model.delete(kodeModul);
                updateTable();
                view.clear();

                JOptionPane.showMessageDialog(view, "Data modul berhasil dihapus");
            }
        }
    }

    class TableListener extends MouseAdapter {
        @Override
        public void mouseClicked(MouseEvent e) {
            int row = view.getSelectedRow();

            if (row >= 0) {
                view.setKodeModul(view.getValueAt(row, 1).toString());
                view.setJudul(view.getValueAt(row, 2).toString());
                view.setDeskripsi(view.getValueAt(row, 3).toString());
                view.setKodeMapel(view.getValueAt(row, 4).toString());
                view.setNamaMapel(view.getValueAt(row, 5).toString());
            }
        }
    }

    private void updateTable() {
        ArrayList<ModulPembelajaran> data = model.getAll();
        view.setTabelData(data);
    }
    }
