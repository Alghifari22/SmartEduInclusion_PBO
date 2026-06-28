/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartedu.main;

import com.smartedu.controller.DashboardGuruController;
import com.smartedu.controller.LoginController;
import com.smartedu.view.LoginFrame;
/**
 *
 * @author Alghifari Ramadhan
 */
public class Main {
    public static void main(String[] args) {
        LoginFrame view = new LoginFrame();
        new LoginController(view);
        view.setVisible(true);
    }
}
