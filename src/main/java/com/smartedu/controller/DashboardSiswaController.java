/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartedu.controller;

import com.smartedu.model.DashboardSiswaModel;
import com.smartedu.view.DashboardSiswaPanel;
/**
 *
 * @author Alghifari Ramadhan
 */
public class DashboardSiswaController {
    private DashboardSiswaPanel view;
    private DashboardSiswaModel model;
    private String idSiswa;

    public DashboardSiswaController(DashboardSiswaPanel view, String idSiswa) {
        this.view = view;
        this.model = new DashboardSiswaModel();
        this.idSiswa = idSiswa;

        loadData();
    }

    private void loadData() {
        view.setTotalModul(model.getTotalModul());
        view.setMateriSelesai(model.getMateriSelesai(idSiswa));
        view.setMateriBelumSelesai(model.getMateriBelumSelesai(idSiswa));
        view.setTabelMateri(model.getMateriTerbaru());
    }
}
