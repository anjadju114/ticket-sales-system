/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package form_mesto;

import controller.ClientController;
import domen.Mesto;
import form_racun.NovRacun;
import forme.ModForme;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import models.TableModelGledalac;
import models.TableModelMesto;

public class MestoForm extends javax.swing.JFrame {
    
    private TableModelMesto tableModel;
    private Mesto izabranoMesto;
    private int indeksIzabranogMesta;
    private ArrayList<Mesto> lista = new ArrayList();
    
    
     public MestoForm() {
          initComponents();
          tableModel = new TableModelMesto(this);
          tabela.setModel(tableModel);
      }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        nazivField = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabela = new javax.swing.JTable();
        pretrazi = new javax.swing.JButton();
        prikazi = new javax.swing.JButton();
        izmeni = new javax.swing.JButton();
        obrisi = new javax.swing.JButton();
        detalji = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("naziv");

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
        pretrazi.addActionListener(this::pretraziActionPerformed);

        prikazi.setText("prikazi sve");
        prikazi.addActionListener(this::prikaziActionPerformed);

        izmeni.setText("izmeni");
        izmeni.addActionListener(this::izmeniActionPerformed);

        obrisi.setText("obrisi");
        obrisi.addActionListener(this::obrisiActionPerformed);

        detalji.setText("detalji");
        detalji.addActionListener(this::detaljiActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 473, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(22, 22, 22)
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(3, 3, 3)
                                .addComponent(nazivField, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(pretrazi))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(77, 77, 77)
                                .addComponent(izmeni)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(obrisi, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(detalji)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(prikazi)))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(nazivField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pretrazi))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(izmeni)
                    .addComponent(obrisi)
                    .addComponent(detalji)
                    .addComponent(prikazi))
                .addContainerGap(28, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void pretraziActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pretraziActionPerformed
        // TODO add your handling code here:
         try {
             Mesto parametarPretrage = new Mesto();
            parametarPretrage.setNaziv(nazivField.getText().trim());
             ((TableModelMesto) tabela.getModel()).setParametarPretrage(parametarPretrage);
             lista = ((TableModelMesto) tabela.getModel()).getLista();
             if (lista.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Sistem ne moze da nadje mesto po zadatoj vrednosti", "GRESKA PRI PRETRAZIVANJU", JOptionPane.ERROR_MESSAGE);
                return;
            } else {
                JOptionPane.showMessageDialog(this, "Sistem je nasao mesto po zadatoj vrednosti", "USPESNA PRETRAGA", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Greska", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_pretraziActionPerformed

    private void prikaziActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_prikaziActionPerformed
        // TODO add your handling code here
        try {
            ((TableModelMesto) tabela.getModel()).setParametarPretrage(new Mesto());
             lista = ((TableModelMesto) tabela.getModel()).getLista();
             if (lista.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Sistem ne moze da nadje mesto po zadatoj vrednosti", "GRESKA PRI PRETRAZIVANJU", JOptionPane.ERROR_MESSAGE);
                return;
            } else {
                JOptionPane.showMessageDialog(this, "Sistem je nasao mesto po zadatoj vrednosti", "USPESNA PRETRAGA", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Greska", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_prikaziActionPerformed
   
    private void izmeniActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_izmeniActionPerformed
        // TODO add your handling code here:
         izaberiMesto(ModForme.IZMENI);
    }//GEN-LAST:event_izmeniActionPerformed

    private void obrisiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_obrisiActionPerformed
        // TODO add your handling code here:
        int odgovor = JOptionPane.showConfirmDialog(this, "Da li ste sigurni da zelite da obrisete ovo mesto", "Brisanje", JOptionPane.YES_NO_OPTION);
        if (odgovor == JOptionPane.YES_OPTION) {
            izaberiMesto(ModForme.OBRISI);
            osveziTabeluMesta();
        } else if (odgovor == JOptionPane.NO_OPTION) {
            return;
        }
    }//GEN-LAST:event_obrisiActionPerformed

    private void detaljiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_detaljiActionPerformed
        // TODO add your handling code here:
         izaberiMesto(ModForme.PRIKAZI);
    }//GEN-LAST:event_detaljiActionPerformed

    private void izaberiMesto(ModForme modForme) {
        indeksIzabranogMesta = tabela.getSelectedRow();
        if (indeksIzabranogMesta < 0) {
            JOptionPane.showMessageDialog(this, "Sistem ne moze da ucita mesto", "GRESKA PRI UCITAVANJU", JOptionPane.ERROR_MESSAGE);
            return;
        }

        izabranoMesto = ((TableModelMesto) tabela.getModel()).getMestoAt(indeksIzabranogMesta);

        JOptionPane.showMessageDialog(this,"Sistem je ucitao mesto","USPESNO UCITAVANJE",JOptionPane.INFORMATION_MESSAGE);
        new NovoMesto(this, true, modForme, izabranoMesto).setVisible(true);
        osveziTabeluMesta();
    }
    
    public void obrisiMesto() {
        tableModel.obrisiMesto(izabranoMesto);
        osveziTabeluMesta();
    }
    
    public void osveziTabeluMesta() {
        tableModel.osveziTabelu();
    }
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton detalji;
    private javax.swing.JButton izmeni;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField nazivField;
    private javax.swing.JButton obrisi;
    private javax.swing.JButton pretrazi;
    private javax.swing.JButton prikazi;
    private javax.swing.JTable tabela;
    // End of variables declaration//GEN-END:variables
}
