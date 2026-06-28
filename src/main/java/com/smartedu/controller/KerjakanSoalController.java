/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartedu.controller;

import com.smartedu.model.KerjakanSoalModel;
import com.smartedu.model.LatihanSoal;
import com.smartedu.view.SoalPanel;
import java.awt.event.*;
import java.util.ArrayList;
/**
 *
 * @author Alghifari Ramadhan
 */
public class KerjakanSoalController {
    private SoalPanel view;
    private KerjakanSoalModel model;

    public KerjakanSoalController(SoalPanel view) {
        this.view = view;
        this.model = new KerjakanSoalModel();

        view.addCariListener(new CariListener());

        loadData();
    }

    private void loadData() {
        view.setDataLatihan(model.getAllLatihan());
    }

    class CariListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String keyword = view.getKeyword();

            if (keyword.isEmpty()) {
                loadData();
            } else {
                ArrayList<LatihanSoal> hasil = model.cariLatihan(keyword);
                view.setDataLatihan(hasil);
            }
        }
    }
}
