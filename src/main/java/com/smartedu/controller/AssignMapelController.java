/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartedu.controller;

import com.smartedu.model.AssignMapelModel;
import com.smartedu.view.AssignMapel;
import java.awt.event.*;
import java.sql.*;
import javax.swing.JOptionPane;
/**
 *
 * @author Alghifari Ramadhan
 */
public class AssignMapelController {
    private AssignMapelModel model;
    private AssignMapel view;

    public AssignMapelController(AssignMapel view) {
        this.view = view;
        this.model = new AssignMapelModel();

        view.addSimpanListener(new SimpanListener());
        view.addUpdateListener(new UpdateListener());
        view.addDeleteListener(new DeleteListener());
        view.addTableMouseListener(new TableListener());

        loadCombo();
        updateTable();
    }

    private void loadCombo() {
        view.setGuruCombo(model.getGuru());
        view.setMapelCombo(model.getMapel());
    }

    private void updateTable() {
        try {
            view.setTabelData(model.getDataGuruMapel());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    class SimpanListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            model.assignMapel(view.getIdGuru(), view.getKodeMapel());
            updateTable();
            JOptionPane.showMessageDialog(view, "Mata pelajaran berhasil di-assign!");
        }
    }

    class UpdateListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            model.assignMapel(view.getIdGuru(), view.getKodeMapel());
            updateTable();
            JOptionPane.showMessageDialog(view, "Assign mapel berhasil diupdate!");
        }
    }

    class DeleteListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            model.hapusAssign(view.getIdGuru());
            updateTable();
            JOptionPane.showMessageDialog(view, "Assign mapel berhasil dihapus!");
        }
    }

    class TableListener extends MouseAdapter {
        @Override
        public void mouseClicked(MouseEvent e) {
            int row = view.getSelectedRow();

            if (row >= 0) {

                String idGuru = view.getValueAt(row, 1).toString();
                try {
                    ResultSet rs =
                        model.getById(idGuru);

                    if(rs.next()){
                        view.setSelectedGuru(rs.getString("id_pengguna"));
                        view.setSelectedMapel(rs.getString("kode_mapel"));
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        }
    }
}
