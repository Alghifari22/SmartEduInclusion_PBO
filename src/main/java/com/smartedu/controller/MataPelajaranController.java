/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartedu.controller;

import com.smartedu.model.MataPelajaran;
import com.smartedu.model.MataPelajaranModel;
import com.smartedu.view.ManajemenMataPelajaran;
import com.smartedu.view.ManajemenMataPelajaran;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author Alghifari Ramadhan
 */
public class MataPelajaranController {
    private MataPelajaranModel model;
    private ManajemenMataPelajaran view;

    public MataPelajaranController(
        ManajemenMataPelajaran view){

        this.view = view;
        this.model = new MataPelajaranModel();

        view.addSimpanListener(new SimpanListener());
        view.addUpdateListener(new UpdateListener());
        view.addDeleteListener(new DeleteListener());
        view.addTableMouseListener(new TableListener());

        updateTable();
    }

    class SimpanListener implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent e){

            MataPelajaran mapel = new MataPelajaran(
                view.getKodeMapel(),
                view.getNamaMapel()
            );

            model.simpan(mapel);

            updateTable();
            view.clear();

            JOptionPane.showMessageDialog(view,"Data Mata Pelajaran berhasil disimpan");
        }
    }

    class UpdateListener implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent e){

            MataPelajaran mapel = new MataPelajaran(
                view.getKodeMapel(),
                view.getNamaMapel()
            );

            model.update(mapel);

            updateTable();
            view.clear();
            JOptionPane.showMessageDialog(view, "Data Mata Pelajaran berhasil diupdate!");
        }
    }

    class DeleteListener implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent e){
            String id = view.getKodeMapel();
            
            if(id.isEmpty()){
                JOptionPane.showMessageDialog(view, "Pilih data terlebih dahulu!");
                return;
            }
            
            int konfirmasi = JOptionPane.showConfirmDialog(
                    view,
                    "Yakin ingin menghapus data ini?",
                    "Konfirmasi",
                    JOptionPane.YES_NO_OPTION
            );
            
            if(konfirmasi == JOptionPane.YES_OPTION){
                model.delete(view.getKodeMapel());
                updateTable();
                view.clear();
                JOptionPane.showMessageDialog(view, "Data Mata Pelajaran berhasil dihapus!");
            }
        }
    }

    class TableListener extends MouseAdapter{
        @Override
        public void mouseClicked(MouseEvent e){

            int row = view.getSelectedRow();
            if(row >= 0){
                view.setKodeMapel(view.getValueAt(row,1).toString());
                view.setNamaMapel(view.getValueAt(row,2).toString());
            }
        }
    }

    private void updateTable(){
        ArrayList<MataPelajaran> data = model.getAll();
        view.setTabelData(data);
    }
}
