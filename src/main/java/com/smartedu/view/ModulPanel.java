/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.smartedu.view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import com.smartedu.controller.ModulController;
import com.smartedu.model.Modul;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.util.ArrayList;
import java.awt.GridLayout;
import java.awt.Insets;
import javax.swing.JScrollPane;

/**
 *
 * @author Alghifari Ramadhan
 */
public class ModulPanel extends javax.swing.JPanel {
    private Main mainFrame;
    /**
     * Creates new form ModulPanel
     */
    public ModulPanel(Main mainFrame) {
        initComponents();
        jScrollPane1.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        jScrollPane1.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        this.mainFrame = mainFrame;
        new ModulController(this);
    }
    
    public String getKeyword() {
        return txtCari.getText();
    }
    
    public void addCariListener(java.awt.event.ActionListener listener) {
        btnCari.addActionListener(listener);
    }
    
    public void setDataModul(ArrayList<Modul> list) {
        panelCardModul.removeAll();
        panelCardModul.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.anchor = GridBagConstraints.NORTHWEST;

        int kolom = 3; 

        for (int i = 0; i < list.size(); i++) {
            Modul m = list.get(i);

            gbc.gridx = i % kolom;
            gbc.gridy = i / kolom;

            panelCardModul.add(
                createModulCard(
                    m.getKodeModul(),
                    m.getJudul(),
                    m.getNamaMapel()
                ),
                gbc
            );
        }

        gbc.gridx = 0;
        gbc.gridy = (list.size() / kolom) + 1;
        gbc.weighty = 1;
        panelCardModul.add(new JPanel(), gbc);

        panelCardModul.revalidate();
        panelCardModul.repaint();
    }

    private JPanel createModulCard(String kodeModul, String judul, String mapel) {
        JPanel card = new JPanel();
        card.setLayout(null);

        card.setPreferredSize(new Dimension(220, 160));
        card.setMinimumSize(new Dimension(220, 160));
        card.setMaximumSize(new Dimension(220, 160));

        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        JLabel lblJudul = new JLabel(judul);
        lblJudul.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblJudul.setBounds(20, 25, 180, 25);

        JLabel lblMapel = new JLabel(mapel);
        lblMapel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblMapel.setBounds(20, 55, 180, 25);

        JButton btnDetail = new JButton("Lihat Detail");
        btnDetail.setBounds(20, 105, 130, 30);
        btnDetail.addActionListener(e -> {
            mainFrame.showPanel(new DetailModulPanel(mainFrame, kodeModul));
        });

        card.add(lblJudul);
        card.add(lblMapel);
        card.add(btnDetail);

        return card;
    }
    
    private void loadCardModul() {
        panelCardModul.removeAll();
        panelCardModul.setLayout(new GridLayout(0, 3, 15, 15));

        String[][] data = {
            {"MOD001", "Matematika Dasar", "Matematika"},
            {"MOD002", "Bahasa Indonesia Dasar", "Bahasa Indonesia"},
            {"MOD003", "IPA Dasar", "IPA"},
            {"MOD004", "IPA Lanjutan", "IPA"},
            {"MOD005", "Bahasa Dasar", "Bahasa Indonesia"},
            {"MOD006", "Pengenalan Hewan", "IPA"},
            {"MOD007", "Perkalian Dasar", "Matematika"},
            {"MOD008", "Membaca Kata", "Bahasa Indonesia"},
            {"MOD009", "Pengenalan Tumbuhan", "IPA"}
        };

        for (String[] d : data) {
            panelCardModul.add(createModulCard(d[0], d[1], d[2]));
        }

        int jumlahData = data.length;
        int kolom = 3;
        int cardWidth = 220;
        int cardHeight = 160;
        int gap = 15;

        int baris = (int) Math.ceil(jumlahData / (double) kolom);

        int panelWidth = (cardWidth * kolom) + (gap * (kolom + 1));
        int panelHeight = (cardHeight * baris) + (gap * (baris + 1));

        panelCardModul.setPreferredSize(new Dimension(panelWidth, panelHeight));

        panelCardModul.revalidate();
        panelCardModul.repaint();
    }
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel9 = new javax.swing.JLabel();
        txtCari = new javax.swing.JTextField();
        btnCari = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        panelCardModul = new javax.swing.JPanel();

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel9.setText("Daftar Modul");

        btnCari.setText("Cari");

        javax.swing.GroupLayout panelCardModulLayout = new javax.swing.GroupLayout(panelCardModul);
        panelCardModul.setLayout(panelCardModulLayout);
        panelCardModulLayout.setHorizontalGroup(
            panelCardModulLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 746, Short.MAX_VALUE)
        );
        panelCardModulLayout.setVerticalGroup(
            panelCardModulLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 496, Short.MAX_VALUE)
        );

        jScrollPane1.setViewportView(panelCardModul);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnCari)))
                        .addGap(0, 518, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCari))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 498, Short.MAX_VALUE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCari;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel panelCardModul;
    private javax.swing.JTextField txtCari;
    // End of variables declaration//GEN-END:variables
}
