/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartedu.controller;

import com.smartedu.model.*;
import com.smartedu.view.DetailModulPanel;
/**
 *
 * @author Alghifari Ramadhan
 */
public class DetailModulController {
    private DetailModulPanel view;
    private DetailModulModel model;

    public DetailModulController(
            DetailModulPanel view,
            String kodeModul){

        this.view = view;
        this.model = new DetailModulModel();

        loadData(kodeModul);
    }

    private void loadData(
            String kodeModul){

        DetailModul modul =
                model.getDetailModul(
                        kodeModul
                );

        if (modul == null) {
            return;
        }

        view.setJudulModul(
                modul.getJudul()
        );

        view.setNamaMapel(
                modul.getNamaMapel()
        );

        view.setDeskripsi(
                modul.getDeskripsi()
        );

        view.setDaftarMateri(
                model.getMateriByModul(
                        kodeModul
                )
        );
    }
}
