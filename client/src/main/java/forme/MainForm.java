/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package forme;

import controller.ClientController;
import domen.Blagajnik;
import form_blagajnik.BlagajnikForm;
import form_blagajnik.NovBlagajnik;
import form_gledalac.GledalacForm;
import form_gledalac.NovGledalac;
import form_mesto.MestoForm;
import form_mesto.NovoMesto;
import form_racun.NovRacun;
import form_racun.RacunForm;
import form_smena.NovaSmena;
import form_smena.SmenaForm;
import form_vrstakarte.NovaVrstaKarte;
import form_vrstakarte.VrstaKarteForm;
import java.awt.Font;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

/**
 *
 * @author Administrator
 */
public class MainForm extends javax.swing.JFrame {
    
    private final Blagajnik ulogovaniBlagajnik;
    public MainForm(Blagajnik blagajnik) {
        initComponents();
        ulogovaniBlagajnik = blagajnik;
        pripremiIzgledForme();
        jLabel1.setFont(new Font("Arial", Font.BOLD, 32));
        jLabel1.setText(blagajnik.getIme()+" " + blagajnik.getPrezime());
    }
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jMenu3 = new javax.swing.JMenu();
        jLabel1 = new javax.swing.JLabel();
        Logout = new javax.swing.JButton();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu4 = new javax.swing.JMenu();
        RacunMeni = new javax.swing.JMenuItem();
        dodajRacun = new javax.swing.JMenuItem();
        jMenu1 = new javax.swing.JMenu();
        GledalacMeni = new javax.swing.JMenuItem();
        DodajGledaoce = new javax.swing.JMenuItem();
        Dodaj = new javax.swing.JMenu();
        BlagajnikMeni = new javax.swing.JMenuItem();
        DodajBlagajnika = new javax.swing.JMenuItem();
        jMenu10 = new javax.swing.JMenu();
        VrstaKarteMeni = new javax.swing.JMenuItem();
        DodajVrstaKarte = new javax.swing.JMenuItem();
        MestoMeni = new javax.swing.JMenuItem();
        DodajMesto = new javax.swing.JMenuItem();
        SmenaMeni = new javax.swing.JMenuItem();
        DodajSmene = new javax.swing.JMenuItem();

        jMenu3.setText("jMenu3");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("Ulogovani");
        jLabel1.setPreferredSize(new java.awt.Dimension(50, 50));

        Logout.setText("Odjavi se");
        Logout.addActionListener(this::LogoutActionPerformed);

        jMenu4.setText("Dokumenti");

        RacunMeni.setText("Prikazi racune");
        RacunMeni.addActionListener(this::RacunMeniActionPerformed);
        jMenu4.add(RacunMeni);

        dodajRacun.setText("Dodaj racun");
        dodajRacun.addActionListener(this::dodajRacunActionPerformed);
        jMenu4.add(dodajRacun);

        jMenuBar1.add(jMenu4);

        jMenu1.setText("Primalac usluge");

        GledalacMeni.setText("Prikazi gledaoce");
        GledalacMeni.addActionListener(this::GledalacMeniActionPerformed);
        jMenu1.add(GledalacMeni);

        DodajGledaoce.setText("Dodaj gledaoce");
        DodajGledaoce.addActionListener(this::DodajGledaoceActionPerformed);
        jMenu1.add(DodajGledaoce);

        jMenuBar1.add(jMenu1);

        Dodaj.setText("Pruzalac usluge");

        BlagajnikMeni.setText("Blagajnici");
        BlagajnikMeni.addActionListener(this::BlagajnikMeniActionPerformed);
        Dodaj.add(BlagajnikMeni);

        DodajBlagajnika.setText("Dodaj blagajnike");
        DodajBlagajnika.addActionListener(this::DodajBlagajnikaActionPerformed);
        Dodaj.add(DodajBlagajnika);

        jMenuBar1.add(Dodaj);

        jMenu10.setText("Podaci");

        VrstaKarteMeni.setText("Vrste Karte");
        VrstaKarteMeni.addActionListener(this::VrstaKarteMeniActionPerformed);
        jMenu10.add(VrstaKarteMeni);

        DodajVrstaKarte.setText("Dodaj vrstu karte");
        DodajVrstaKarte.setToolTipText("");
        DodajVrstaKarte.addActionListener(this::DodajVrstaKarteActionPerformed);
        jMenu10.add(DodajVrstaKarte);

        MestoMeni.setText("Mesto");
        MestoMeni.addActionListener(this::MestoMeniActionPerformed);
        jMenu10.add(MestoMeni);

        DodajMesto.setText("Dodaj mesto");
        DodajMesto.addActionListener(this::DodajMestoActionPerformed);
        jMenu10.add(DodajMesto);

        SmenaMeni.setText("Smene");
        SmenaMeni.addActionListener(this::SmenaMeniActionPerformed);
        jMenu10.add(SmenaMeni);

        DodajSmene.setText("Dodaj smene");
        DodajSmene.addActionListener(this::DodajSmeneActionPerformed);
        jMenu10.add(DodajSmene);

        jMenuBar1.add(jMenu10);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(Logout)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 297, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(102, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(115, 115, 115)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32)
                .addComponent(Logout)
                .addContainerGap(57, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void RacunMeniActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RacunMeniActionPerformed
        try {
            // TODO add your handling code here:
            new RacunForm().setVisible(true);
        } catch (Exception ex) {
            System.getLogger(MainForm.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        
    }//GEN-LAST:event_RacunMeniActionPerformed

    private void GledalacMeniActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_GledalacMeniActionPerformed
        try {
            // TODO add your handling code here:
            new GledalacForm().setVisible(true);
        } catch (Exception ex) {
            System.getLogger(MainForm.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }//GEN-LAST:event_GledalacMeniActionPerformed

    private void BlagajnikMeniActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BlagajnikMeniActionPerformed
        try {
            // TODO add your handling code here:
            new BlagajnikForm().setVisible(true);
        } catch (Exception ex) {
            System.getLogger(MainForm.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }//GEN-LAST:event_BlagajnikMeniActionPerformed

    private void MestoMeniActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MestoMeniActionPerformed
        // TODO add your handling code here:
        new MestoForm().setVisible(true);
    }//GEN-LAST:event_MestoMeniActionPerformed

    private void SmenaMeniActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SmenaMeniActionPerformed
        // TODO add your handling code here:
        new SmenaForm().setVisible(true);
    }//GEN-LAST:event_SmenaMeniActionPerformed

    private void VrstaKarteMeniActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_VrstaKarteMeniActionPerformed
        // TODO add your handling code here:
        new VrstaKarteForm().setVisible(true);
    }//GEN-LAST:event_VrstaKarteMeniActionPerformed

    private void dodajRacunActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dodajRacunActionPerformed
        // TODO add your handling code here:
        new NovRacun(this,true).setVisible(true);
    }//GEN-LAST:event_dodajRacunActionPerformed

    private void DodajGledaoceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DodajGledaoceActionPerformed
        // TODO add your handling code here:
        new NovGledalac(this,true).setVisible(true);
    }//GEN-LAST:event_DodajGledaoceActionPerformed

    private void DodajBlagajnikaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DodajBlagajnikaActionPerformed
        // TODO add your handling code here:
        new NovBlagajnik(this, true).setVisible(true);
    }//GEN-LAST:event_DodajBlagajnikaActionPerformed

    private void DodajVrstaKarteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DodajVrstaKarteActionPerformed
        // TODO add your handling code here:
        new NovaVrstaKarte(this, true).setVisible(true);
    }//GEN-LAST:event_DodajVrstaKarteActionPerformed

    private void DodajMestoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DodajMestoActionPerformed
        // TODO add your handling code here:
        new NovoMesto(this, true).setVisible(true);
    }//GEN-LAST:event_DodajMestoActionPerformed

    private void DodajSmeneActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DodajSmeneActionPerformed
        // TODO add your handling code here:
        new NovaSmena(this, true).setVisible(true);
    }//GEN-LAST:event_DodajSmeneActionPerformed

    private void LogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LogoutActionPerformed
        // TODO add your handling code here:
        try {
            ClientController.getInstance().odjava(ulogovaniBlagajnik);
            JOptionPane.showMessageDialog(this, "Uspesna odjava", "ODJAVA", JOptionPane.INFORMATION_MESSAGE);
            new LoginForm().setVisible(true);
            this.dispose();
        } catch (Exception ex) {
            Logger.getLogger(LoginForm.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(this, "Neuspesna odjava", "GRESKA ODJAVE", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_LogoutActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuItem BlagajnikMeni;
    private javax.swing.JMenu Dodaj;
    private javax.swing.JMenuItem DodajBlagajnika;
    private javax.swing.JMenuItem DodajGledaoce;
    private javax.swing.JMenuItem DodajMesto;
    private javax.swing.JMenuItem DodajSmene;
    private javax.swing.JMenuItem DodajVrstaKarte;
    private javax.swing.JMenuItem GledalacMeni;
    private javax.swing.JButton Logout;
    private javax.swing.JMenuItem MestoMeni;
    private javax.swing.JMenuItem RacunMeni;
    private javax.swing.JMenuItem SmenaMeni;
    private javax.swing.JMenuItem VrstaKarteMeni;
    private javax.swing.JMenuItem dodajRacun;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu10;
    private javax.swing.JMenu jMenu3;
    private javax.swing.JMenu jMenu4;
    private javax.swing.JMenuBar jMenuBar1;
    // End of variables declaration//GEN-END:variables

    private void pripremiIzgledForme() {
        jLabel1.setText("Dobrodosli " + ulogovaniBlagajnik);
        setTitle("GLAVNI MENI");
        setLocationRelativeTo(null);
    }
}
