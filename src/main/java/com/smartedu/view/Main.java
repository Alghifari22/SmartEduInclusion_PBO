/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.smartedu.view;

import com.smartedu.controller.DashboardOrangTuaController;
import com.smartedu.controller.LaporanPerkembanganSiswaController;
import com.smartedu.controller.ModulPembelajaranController;
import com.smartedu.controller.DashboardGuruController;
import com.smartedu.controller.LoginController;
import java.awt.BorderLayout;
import java.awt.Dimension;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;
import java.awt.GridLayout;
import java.awt.Image;
import javax.swing.BoxLayout;

/**
 *
 * @author Alghifari Ramadhan
 */
public class Main extends javax.swing.JFrame {
    private String namaUser;
    private String roleUser;
    private String idUser;
    private String jk;
    
    public Main(String namaUser, String role, String jk, String idUser) {
        initComponents();

        this.namaUser = namaUser;
        this.roleUser = role;
        this.idUser = idUser;
        this.jk = jk;

        lblUsername.setText(namaUser);
        lblRole.setText(role);

        contentPanel.setLayout(new BorderLayout());
        menuPanel.setLayout(
            new BoxLayout(menuPanel, BoxLayout.Y_AXIS)
        );

        loadDashboardByRole(role);
        loadMenuByRole(role);
    }
    
    private void loadDashboardByRole(String role){

    switch(role.toLowerCase()){

        case "staff tu":
            showPanel(new DashboardAdminPanel());
            break;

        case "guru":
            DashboardGuruPanel dashboardGuru = new DashboardGuruPanel();
            new DashboardGuruController(dashboardGuru, idUser);
            showPanel(dashboardGuru);
            break;
            
        case "orang tua":
            DashboardOrangTuaPanel dashboardOrtu = new DashboardOrangTuaPanel();
            new DashboardOrangTuaController(dashboardOrtu, idUser);
            showPanel(dashboardOrtu);
            break;    
    }
}
    
    private void loadMenuByRole(String role) {
        menuPanel.removeAll();

        if(role.equalsIgnoreCase("Staff TU")) {
            setProfileImage("/Assets/StaffTU.png");

            addMenu("Dashboard");
            addMenu("Manajemen Pengguna");
            addMenu("Mata Pelajaran");
            addMenu("Assign Mata Pelajaran");
        }
        else if(role.equalsIgnoreCase("Guru")) {
            if(jk.equalsIgnoreCase("Laki-laki")){
                setProfileImage("/Assets/avatarGuru(L).png");
            } else {
                setProfileImage("/Assets/avatarGuru(P).png");
            }

            addMenu("Dashboard");
            addMenu("Manajemen Modul");
//            addMenu("Manajemen Materi");
            addMenu("Manajemen Soal");
            addMenu("Laporan Siswa");
        }
        else if(role.equalsIgnoreCase("Siswa")) {
            if(jk.equalsIgnoreCase("Laki-laki")){
                setProfileImage("/Assets/Siswa.png");
            } else {
                setProfileImage("/Assets/Siswi.png");
            }

            addMenu("Dashboard");
            addMenu("Modul");
            addMenu("Kerjakan Soal");
//            addMenu("Gamifikasi");
        }
        else if(role.equalsIgnoreCase("Orang Tua")) {
            addMenu("Dashboard");
//            addMenu("Laporan");
        }

        menuPanel.revalidate();
        menuPanel.repaint();
    }
    
    private void setProfileImage(String path) {
        java.net.URL imgURL = getClass().getResource(path);

        if (imgURL == null) {
            System.out.println("Gambar tidak ditemukan: " + path);
            return;
        }

        ImageIcon icon = new ImageIcon(imgURL);

        java.awt.Image img = icon.getImage().getScaledInstance(
                50,
                50,
                java.awt.Image.SCALE_SMOOTH
        );

        imageProfile.setIcon(new ImageIcon(img));
        imageProfile.setText("");
    }
    
    private void bukaHalaman(String menu) {
        switch (menu) {

            case "Dashboard":
                loadDashboardByRole(roleUser);
                break;

            case "Manajemen Pengguna":
                showPanel(new ManajemenPengguna());
                break;

            case "Mata Pelajaran":
                showPanel(new ManajemenMataPelajaran());
                break;

            case "Assign Mata Pelajaran":
                showPanel(new AssignMapel());
                break;
            
            case "Modul":
                showPanel(new ModulPanel(this));
                break;
                
            case "Kerjakan Soal":
                showPanel(new SoalPanel(this, idUser));
                break;
                
            case "Manajemen Modul":
                ManajemenModulPembelajaran modulPanel = new ManajemenModulPembelajaran();
                new ModulPembelajaranController(modulPanel);
                showPanel(modulPanel);
                break;
                
            case "Manajemen Soal":
                showPanel(new ManajemenSoal());
                break;
                
            case "Laporan Siswa":
    ManajemenLaporanPerkembanganSiswa laporanPanel = new ManajemenLaporanPerkembanganSiswa();
    new LaporanPerkembanganSiswaController(laporanPanel);
    showPanel(laporanPanel);
    break;
        }
    } 
    
    private void addMenu(String namaMenu){

        JButton btn = new JButton(namaMenu);

        btn.setMaximumSize(
            new Dimension(180, 45)
        );

        btn.setPreferredSize(
            new Dimension(180, 45)
        );

        btn.setAlignmentX(
            JButton.CENTER_ALIGNMENT
        );
        btn.addActionListener(e -> {
            bukaHalaman(namaMenu);
        });

        menuPanel.add(btn);
    }
    
    public void showPanel(JPanel panel){
        contentPanel.removeAll();
        contentPanel.add(panel, BorderLayout.CENTER);
        
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        sidebarPanel = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        imageProfile = new javax.swing.JLabel();
        lblUsername = new javax.swing.JLabel();
        lblRole = new javax.swing.JLabel();
        menuPanel = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        contentPanel = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        sidebarPanel.setPreferredSize(new java.awt.Dimension(200, 253));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setText("SmartEdu Inclusion");

        imageProfile.setText("image");
        imageProfile.setMaximumSize(new java.awt.Dimension(512, 512));
        imageProfile.setMinimumSize(new java.awt.Dimension(50, 50));
        imageProfile.setPreferredSize(new java.awt.Dimension(50, 50));

        lblUsername.setText("[username]");

        lblRole.setText("[role]");

        javax.swing.GroupLayout menuPanelLayout = new javax.swing.GroupLayout(menuPanel);
        menuPanel.setLayout(menuPanelLayout);
        menuPanelLayout.setHorizontalGroup(
            menuPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        menuPanelLayout.setVerticalGroup(
            menuPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        jButton1.setText("Logout");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout sidebarPanelLayout = new javax.swing.GroupLayout(sidebarPanel);
        sidebarPanel.setLayout(sidebarPanelLayout);
        sidebarPanelLayout.setHorizontalGroup(
            sidebarPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(sidebarPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(sidebarPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(menuPanel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, sidebarPanelLayout.createSequentialGroup()
                        .addGap(9, 9, 9)
                        .addGroup(sidebarPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(sidebarPanelLayout.createSequentialGroup()
                                .addComponent(imageProfile, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addGroup(sidebarPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblUsername, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addGroup(sidebarPanelLayout.createSequentialGroup()
                                        .addComponent(lblRole, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(0, 12, Short.MAX_VALUE))))
                            .addGroup(sidebarPanelLayout.createSequentialGroup()
                                .addComponent(jLabel3)
                                .addGap(0, 0, Short.MAX_VALUE))))
                    .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        sidebarPanelLayout.setVerticalGroup(
            sidebarPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(sidebarPanelLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(sidebarPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(imageProfile, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(sidebarPanelLayout.createSequentialGroup()
                        .addComponent(lblUsername)
                        .addGap(18, 18, 18)
                        .addComponent(lblRole)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(menuPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12))
        );

        jLabel2.setText("Content Panel");

        javax.swing.GroupLayout contentPanelLayout = new javax.swing.GroupLayout(contentPanel);
        contentPanel.setLayout(contentPanelLayout);
        contentPanelLayout.setHorizontalGroup(
            contentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, contentPanelLayout.createSequentialGroup()
                .addContainerGap(369, Short.MAX_VALUE)
                .addComponent(jLabel2)
                .addGap(317, 317, 317))
        );
        contentPanelLayout.setVerticalGroup(
            contentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(contentPanelLayout.createSequentialGroup()
                .addGap(240, 240, 240)
                .addComponent(jLabel2)
                .addContainerGap(285, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(sidebarPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(contentPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(sidebarPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 541, Short.MAX_VALUE)
            .addComponent(contentPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        LoginFrame view = new LoginFrame();
        new LoginController(view);
        view.setVisible(true);
        
        this.dispose();
    }//GEN-LAST:event_jButton1ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Main.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Main.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Main.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Main.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel contentPanel;
    private javax.swing.JLabel imageProfile;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel lblRole;
    private javax.swing.JLabel lblUsername;
    private javax.swing.JPanel menuPanel;
    private javax.swing.JPanel sidebarPanel;
    // End of variables declaration//GEN-END:variables
}
