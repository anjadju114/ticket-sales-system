/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package form_smena;

import controller.ClientController;
import domen.Smena;
import form_racun.NovRacun;
import forme.ModForme;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import models.TableModelRacun;
import models.TableModelSmena;

/**
 *
 * @author Administrator
 */
public class SmenaForm extends javax.swing.JFrame {
    
    private TableModelSmena tableModel;
    private Smena izabranaSmena;
    private int indeksIzabraneSmene;
    private ArrayList<Smena> lista = new ArrayList();

    public SmenaForm() {
        initComponents();
        tableModel = new TableModelSmena(this);
        tabela.setModel(tableModel);
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        tipField = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabela = new javax.swing.JTable();
        prikaziSve = new javax.swing.JButton();
        pretrazi = new javax.swing.JButton();
        obrisi = new javax.swing.JButton();
        izmeni = new javax.swing.JButton();
        detalji = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("tip smene");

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

        prikaziSve.setText("prikaziSve");
        prikaziSve.addActionListener(this::prikaziSveActionPerformed);

        pretrazi.setText("pretrazi");
        pretrazi.addActionListener(this::pretraziActionPerformed);

        obrisi.setText("obrisi");
        obrisi.addActionListener(this::obrisiActionPerformed);

        izmeni.setText("izmeni");
        izmeni.addActionListener(this::izmeniActionPerformed);

        detalji.setText("detalji");
        detalji.addActionListener(this::detaljiActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 376, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(tipField, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(26, 26, 26)
                        .addComponent(pretrazi)
                        .addGap(101, 101, 101)))
                .addContainerGap(16, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(72, 72, 72)
                .addComponent(izmeni)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(obrisi)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(detalji)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(prikaziSve)
                .addGap(18, 18, 18))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pretrazi, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel1)
                        .addComponent(tipField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(obrisi)
                    .addComponent(izmeni)
                    .addComponent(detalji)
                    .addComponent(prikaziSve))
                .addContainerGap(14, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void prikaziSveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_prikaziSveActionPerformed
        // TODO add your handling code here:
        try {
            tableModel.setParametarPretrage(new Smena());
            lista = ((TableModelSmena) tabela.getModel()).getLista();
             if (lista.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Sistem ne moze da nadje smenu po zadatoj vrednosti", "GRESKA PRI PRETRAZIVANJU", JOptionPane.ERROR_MESSAGE);
                return;
            } else {
                JOptionPane.showMessageDialog(this, "Sistem je nasao smenu po zadatoj vrednosti", "USPESNA PRETRAGA", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Greska", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_prikaziSveActionPerformed

    private void pretraziActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pretraziActionPerformed
        // TODO add your handling code here:
         try {
            Smena s =  new Smena();
            s.setTipSmene(tipField.getText().trim());
            tableModel.setParametarPretrage(s);
            lista = ((TableModelSmena) tabela.getModel()).getLista();
             if (lista.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Sistem ne moze da nadje smenu po zadatoj vrednosti", "GRESKA PRI PRETRAZIVANJU", JOptionPane.ERROR_MESSAGE);
                return;
            } else {
                JOptionPane.showMessageDialog(this, "Sistem je nasao smenu po zadatoj vrednosti", "USPESNA PRETRAGA", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Greska", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_pretraziActionPerformed

    private void obrisiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_obrisiActionPerformed
        // TODO add your handling code here:
        int odgovor = JOptionPane.showConfirmDialog(this, "Da li ste sigurni da zelite da obrisete ovu smenu?", "Brisanje", JOptionPane.YES_NO_OPTION);

        if (odgovor == JOptionPane.YES_OPTION) {
            izaberiSmenu(ModForme.OBRISI);
            osveziTabeluSmena();
        } else if (odgovor == JOptionPane.NO_OPTION) {
            return;
        }
    }//GEN-LAST:event_obrisiActionPerformed

    private void izmeniActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_izmeniActionPerformed
        // TODO add your handling code here:
        izaberiSmenu(ModForme.IZMENI);
    }//GEN-LAST:event_izmeniActionPerformed

    private void detaljiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_detaljiActionPerformed
        // TODO add your handling code here:
        izaberiSmenu(ModForme.PRIKAZI);
    }//GEN-LAST:event_detaljiActionPerformed

    private void izaberiSmenu(ModForme modForme) {
        indeksIzabraneSmene = tabela.getSelectedRow();

        if (indeksIzabraneSmene < 0) {
            JOptionPane.showMessageDialog(this, "Sistem ne moze da ucita smenu", "GRESKA PRI UCITAVANJU", JOptionPane.ERROR_MESSAGE);
            return;
        }

        izabranaSmena = ((TableModelSmena) tabela.getModel()).getSmenaAt(indeksIzabraneSmene);
        JOptionPane.showMessageDialog(this, "Sistem je ucitao smenu", "USPESNO UCITAVANJE", JOptionPane.INFORMATION_MESSAGE);
        new NovaSmena(this, true, modForme, izabranaSmena).setVisible(true);
        osveziTabeluSmena();
    }

    public void obrisiSmenu() {
        tableModel.obrisiSmenu(izabranaSmena);
        osveziTabeluSmena();
    }

    public void osveziTabeluSmena() {
        tableModel.osveziTabelu();
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton detalji;
    private javax.swing.JButton izmeni;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton obrisi;
    private javax.swing.JButton pretrazi;
    private javax.swing.JButton prikaziSve;
    private javax.swing.JTable tabela;
    private javax.swing.JTextField tipField;
    // End of variables declaration//GEN-END:variables
}
