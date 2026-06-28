/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartedu.controller;

/**
 *
 * @author alvi agung maulana
 */

import com.smartedu.model.DashboardOrangTuaModel;
import com.smartedu.view.DashboardOrangTuaPanel;
import java.util.ArrayList;

public class DashboardOrangTuaController {
      private DashboardOrangTuaPanel view;
    private DashboardOrangTuaModel model;
    private String idOrangTua;

    public DashboardOrangTuaController(DashboardOrangTuaPanel view, String idOrangTua) {
        this.view = view;
        this.idOrangTua = idOrangTua;
        this.model = new DashboardOrangTuaModel();

        loadDashboard();
    }

    private void loadDashboard() {
        view.setProgressBelajar(model.getProgressBelajar(idOrangTua));
        view.setNilaiRataRata(model.getNilaiRataRata(idOrangTua));
        view.setKuisTerakhir(model.getKuisTerakhir(idOrangTua));

        ArrayList<Object[]> data = model.getProgressAnak(idOrangTua);
        view.setTabelData(data);
    }

}
