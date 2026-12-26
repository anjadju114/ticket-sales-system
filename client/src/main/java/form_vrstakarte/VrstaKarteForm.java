/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package form_vrstakarte;

import controller.ClientController;
import domen.VrstaKarte;
import form_smena.NovaSmena;
import forme.ModForme;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import models.TableModelSmena;
import models.TableModelVrstaKarte;

/**
 *
 * @author Administrator
 */
public class VrstaKarteForm extends javax.swing.JFrame {
    
    private TableModelVrstaKarte tableModel;
    private VrstaKarte izabranaVrstaKarte;
    private int indeksIzabraneVrsteKarte;
    private ArrayList<VrstaKarte> lista = new ArrayList();
        
    public VrstaKarteForm() {
        initComponents();
        tableModel = new TableModelVrstaKarte(this);
        tabela.setModel(tableModel);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        tipField = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabela = new javax.swing.JTable();
        pretrazi = new javax.swing.JButton();
        prikazi = new javax.swing.JButton();
        obirsi = new javax.swing.JButton();
        izmeni = new javax.swing.JButton();
        detalji = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("tip");

        tabela.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tabela);

        pretrazi.setText("pretrazi");
        pretrazi.setToolTipText("");
        pretrazi.addActionListener(this::pretraziActionPerformed);

        prikazi.setText("prikazi sve");
        prikazi.addActionListener(this::prikaziActionPerformed);

        obirsi.setText("obrisi");
        obirsi.addActionListener(this::obirsiActionPerformed);

        izmeni.setText("izmeni");
        izmeni.addActionListener(this::izmeniActionPerformed);

        detalji.setText("detalji");
        detalji.addActionListener(this::detaljiActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 361, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(48, 48, 48)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(tipField, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(26, 26, 26)
                        .addComponent(pretrazi))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addComponent(izmeni)
                        .addGap(18, 18, 18)
                        .addComponent(obirsi)
                        .addGap(12, 12, 12)
                        .addComponent(detalji)
                        .addGap(18, 18, 18)
                        .addComponent(prikazi)))
                .addContainerGap(60, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(tipField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pretrazi))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 270, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(izmeni)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(obirsi)
                        .addComponent(prikazi)
                        .addComponent(detalji)))
                .addContainerGap(14, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void pretraziActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pretraziActionPerformed
        // TODO add your handling code here:
         try {
            VrstaKarte vk = new VrstaKarte();
            vk.setTip(tipField.getText());
            tableModel.setParametarPretrage(vk);
            lista = ((TableModelVrstaKarte) tabela.getModel()).getLista();
             if (lista.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Sistem ne moze da nadje vrstu karte po zadatoj vrednosti", "GRESKA PRI PRETRAZIVANJU", JOptionPane.ERROR_MESSAGE);
                return;
            } else {
                JOptionPane.showMessageDialog(this, "Sistem je nasao vrstu karte po zadatoj vrednosti", "USPESNA PRETRAGA", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Greska", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_pretraziActionPerformed
    
    private void prikaziSve() {
        try {
            tableModel.setParametarPretrage(new VrstaKarte());  
            lista = ((TableModelVrstaKarte) tabela.getModel()).getLista();
             if (lista.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Sistem ne moze da nadje vrstu karte po zadatoj vrednosti", "GRESKA PRI PRETRAZIVANJU", JOptionPane.ERROR_MESSAGE);
                return;
            } else {
                JOptionPane.showMessageDialog(this, "Sistem je nasao vrstu karte po zadatoj vrednosti", "USPESNA PRETRAGA", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Greska", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void prikaziActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_prikaziActionPerformed
        // TODO add your handling code here:
        prikaziSve();
    }//GEN-LAST:event_prikaziActionPerformed

    private void obirsiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_obirsiActionPerformed
        int odgovor = JOptionPane.showConfirmDialog(this,
            "Da li ste sigurni da zelite da obrisete ovu vrstu karte?",
            "Brisanje", JOptionPane.YES_NO_OPTION);
        if (odgovor == JOptionPane.YES_OPTION) {
            izaberiVrstuKarte(ModForme.OBRISI);
            osveziTabeluVrstaKarata();
        } else if (odgovor == JOptionPane.NO_OPTION) {
            return;
        }
    }//GEN-LAST:event_obirsiActionPerformed

    private void izmeniActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_izmeniActionPerformed
        // TODO add your handling code here:
       izaberiVrstuKarte(ModForme.IZMENI);
    }//GEN-LAST:event_izmeniActionPerformed

    private void detaljiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_detaljiActionPerformed
        // TODO add your handling code here:
        izaberiVrstuKarte(ModForme.PRIKAZI);
    }//GEN-LAST:event_detaljiActionPerformed

    private void izaberiVrstuKarte(ModForme modForme) {
        indeksIzabraneVrsteKarte = tabela.getSelectedRow();

        if (indeksIzabraneVrsteKarte < 0) {
            JOptionPane.showMessageDialog(this,"Sistem ne moze da ucita vrstu karte","GRESKA PRI UCITAVANJU", JOptionPane.ERROR_MESSAGE);
            return;
        }

        izabranaVrstaKarte = ((TableModelVrstaKarte) tabela.getModel()).getVrstaKarteAt(indeksIzabraneVrsteKarte);
        JOptionPane.showMessageDialog(this, "Sistem je ucitao vrstu karte", "USPESNO UCITAVANJE",JOptionPane.INFORMATION_MESSAGE);
        
        new NovaVrstaKarte(this, true, modForme, izabranaVrstaKarte).setVisible(true);
        osveziTabeluVrstaKarata();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton detalji;
    private javax.swing.JButton izmeni;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton obirsi;
    private javax.swing.JButton pretrazi;
    private javax.swing.JButton prikazi;
    private javax.swing.JTable tabela;
    private javax.swing.JTextField tipField;
    // End of variables declaration//GEN-END:variables

    private void osveziTabeluVrstaKarata() {
        tableModel.osveziTabelu();
    }
}
