/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartedu.controller;

import com.smartedu.model.Modul;
import com.smartedu.model.ModulModel;
import com.smartedu.view.ModulPanel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

/**
 *
 * @author Alghifari Ramadhan
 */
public class ModulController {
    private ModulPanel view;
    private ModulModel model;

    public ModulController(ModulPanel view) {
        this.view = view;
        this.model = new ModulModel();

        this.view.addCariListener(new CariListener());

        loadModul();
    }

    private void loadModul() {
        ArrayList<Modul> data = model.getAllModul();
        view.setDataModul(data);
    }

    class CariListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String keyword = view.getKeyword();

            if (keyword.isEmpty()) {
                loadModul();
            } else {
                ArrayList<Modul> hasil = model.cariModul(keyword);
                view.setDataModul(hasil);
            }
        }
    }
}
