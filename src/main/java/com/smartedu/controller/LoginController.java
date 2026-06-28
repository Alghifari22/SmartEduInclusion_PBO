/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartedu.controller;

import com.smartedu.model.LoginModel;
import com.smartedu.model.Pengguna;
import com.smartedu.view.LoginFrame;
import com.smartedu.view.Main;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

/**
 *
 * @author Alghifari Ramadhan
 */
public class LoginController {
    private LoginFrame view;
    private LoginModel model;

    public LoginController(LoginFrame view) {
        this.view = view;
        this.model = new LoginModel();

        this.view.addLoginListener(new LoginListener());
    }

    class LoginListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String email = view.getEmail();
            String password = view.getPassword();

            if (email.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(view, "Email dan password harus diisi!");
                return;
            }

            Pengguna pengguna = model.login(email, password);

            if (pengguna == null) {
                JOptionPane.showMessageDialog(view, "Email atau password salah!");
                return;
            }
            
            Main main = new Main(
                    pengguna.getNama(),
                    pengguna.getRole(),
                    pengguna.getJenisKelamin(),
                    pengguna.getNipNisn()
            );

            main.setVisible(true);
            view.dispose();
        }
    }
}
