/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartedu.controller;


import com.smartedu.model.Pengguna;
import com.smartedu.model.PenggunaModel;
import com.smartedu.view.ManajemenPengguna;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.JOptionPane;
/**
 *
 * @author Alghifari Ramadhan
 */
public class PenggunaController {
    private PenggunaModel model;
    private ManajemenPengguna view;

    public PenggunaController(ManajemenPengguna view) {
        this.view = view;
        this.model = new PenggunaModel();

        view.addSimpanListener(new SimpanListener());
        view.addUpdateListener(new UpdateListener());
        view.addDeleteListener(new DeleteListener());
        view.addTableMouseListener(new TableListener());

        updateTable();
    }

    public void view(){
        view.setVisible(true);
    }
    
    class SimpanListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (view.getNipNisn().isEmpty() || view.getNama().isEmpty() || view.getEmail().isEmpty()) {
                JOptionPane.showMessageDialog(view, "NIP/NISN, Nama, dan Email harus diisi!");
                return;
            }

            Pengguna p = new Pengguna(
                    view.getNipNisn(),
                    view.getNama(),
                    view.getEmail(),
                    view.getTempatLahir(),
                    view.getTanggalLahir(),
                    view.getRole(),
                    view.getJenisKelamin(),
                    view.getPassword(),
                    view.getAlamat()
            );

            model.simpan(p);
            updateTable();
            view.clear();

            JOptionPane.showMessageDialog(view, "Data pengguna berhasil disimpan!");
        }
    }

    class UpdateListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            Pengguna p = new Pengguna(
                    view.getNipNisn(),
                    view.getNama(),
                    view.getEmail(),
                    view.getTempatLahir(),
                    view.getTanggalLahir(),
                    view.getRole(),
                    view.getJenisKelamin(),
                    view.getPassword(),
                    view.getAlamat()
            );

            model.update(p);
            updateTable();
            view.clear();

            JOptionPane.showMessageDialog(view, "Data pengguna berhasil diupdate!");
        }
    }

    class DeleteListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String id = view.getNipNisn();

            if (id.isEmpty()) {
                JOptionPane.showMessageDialog(view, "Pilih data terlebih dahulu!");
                return;
            }

            int konfirmasi = JOptionPane.showConfirmDialog(
                    view,
                    "Yakin ingin menghapus data ini?",
                    "Konfirmasi",
                    JOptionPane.YES_NO_OPTION
            );

            if (konfirmasi == JOptionPane.YES_OPTION) {
                model.delete(id);
                updateTable();
                view.clear();
                JOptionPane.showMessageDialog(view, "Data pengguna berhasil dihapus!");
            }
        }
    }

    class TableListener extends MouseAdapter {
        @Override
        public void mouseClicked(MouseEvent e) {
            int row = view.getSelectedRow();

            String nip = view.getValueAt(row,1).toString();
            
            Pengguna p = model.getById(nip);
            
            view.setNipNisn(p.getNipNisn());
            view.setNama(p.getNama());
            view.setEmail(p.getEmail());
            view.setTempatLahir(p.getTempatLahir());
            view.setTanggalLahir(p.getTanggalLahir());
            view.setRole(p.getRole());
            view.setJenisKelamin(p.getJenisKelamin());
            view.setPassword(p.getPassword());
            view.setAlamat(p.getAlamat());
            
            
        }
    }

    private void updateTable() {
        ArrayList<Pengguna> data = model.getAll();
        view.setTabelData(data);
    }
}
