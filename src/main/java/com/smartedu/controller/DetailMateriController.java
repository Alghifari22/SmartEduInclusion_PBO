/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartedu.controller;

import com.smartedu.model.DetailMateri;
import com.smartedu.model.DetailMateriModel;
import com.smartedu.view.DetailMateriPanel;
/**
 *
 * @author Alghifari Ramadhan
 */
public class DetailMateriController {
    private DetailMateriPanel view;
    private DetailMateriModel model;

    public DetailMateriController(DetailMateriPanel view, String kodeMateri) {
        this.view = view;
        this.model = new DetailMateriModel();

        loadData(kodeMateri);
    }

    private void loadData(String kodeMateri) {
        DetailMateri detail = model.getDetailMateri(kodeMateri);

        if (detail != null) {
            view.setJudulMateri(detail.getJudulMateri());
            view.setNamaModul(detail.getNamaModul());
            view.setIsiMateri(detail.getIsiMateri());
        }
    }
}
