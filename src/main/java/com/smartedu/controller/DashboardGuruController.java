package com.smartedu.controller;

import com.smartedu.model.DashboardGuruModel;
import com.smartedu.view.DashboardGuruPanel;
import java.util.ArrayList;

public class DashboardGuruController {

    private DashboardGuruPanel view;
    private DashboardGuruModel model;
    private String idGuru;

    public DashboardGuruController(DashboardGuruPanel view, String idGuru) {
        this.view = view;
        this.idGuru = idGuru;
        this.model = new DashboardGuruModel();

        loadDashboard();
    }

    private void loadDashboard() {
        view.setTotalSiswa(model.getTotalSiswa());
        view.setTotalMateri(model.getTotalMateriGuru(idGuru));
        view.setSiswaTertinggal(model.getSiswaTertinggal(idGuru));

        ArrayList<Object[]> data = model.getDaftarSiswaProgress(idGuru);
        view.setTabelData(data);
    }
}