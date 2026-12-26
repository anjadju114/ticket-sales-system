/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package form_blagajnik;

import controller.ClientController;
import domen.Blagajnik;
import domen.Blagajnik_Smena;
import domen.Smena;
import forme.ModForme;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import models.TableModelBlagajnik;

/**
 *
 * @author Administrator
 */
public class BlagajnikForm extends javax.swing.JFrame {
    private TableModelBlagajnik tableModel;
    private Blagajnik izabraniBlagajnik;
    private int indeksIzabranogBlagajnika;
    private ArrayList<Blagajnik> lista = new ArrayList();

    /**
     * Creates new form BlagajnikForm
     */
    public BlagajnikForm() throws Exception {
        initComponents();
        tableModel = new TableModelBlagajnik(this);
        tabela.setModel(tableModel);
        ArrayList<Smena> smene = ClientController.getInstance().pretraziSmenu(new Smena());
        for(Smena s: smene){
            smenaField.addItem(s.getTipSmene());
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        usernameField = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        pretrazi = new javax.swing.JButton();
        prikaziSve = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabela = new javax.swing.JTable();
        izmeni = new javax.swing.JButton();
        obrisi = new javax.swing.JButton();
        dodeliSmenu = new javax.swing.JButton();
        detalji = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        smenaField = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        pretrazi.setText("Pretrazi");
        pretrazi.addActionListener(this::pretraziActionPerformed);

        prikaziSve.setText("Prikazi sve");
        prikaziSve.addActionListener(this::prikaziSveActionPerformed);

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

        izmeni.setText("Izmeni");
        izmeni.addActionListener(this::izmeniActionPerformed);

        obrisi.setText("Obrisi");
        obrisi.addActionListener(this::obrisiActionPerformed);

        dodeliSmenu.setText("dodeli Smenu");
        dodeliSmenu.addActionListener(this::dodeliSmenuActionPerformed);

        detalji.setText("Detalji");
        detalji.addActionListener(this::detaljiActionPerformed);

        jLabel1.setText("Smena");

        jLabel3.setText("Username");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(60, 60, 60)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel3))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(usernameField, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(smenaField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(31, 31, 31)
                                .addComponent(pretrazi))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 542, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(izmeni)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(obrisi)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(detalji)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(prikaziSve)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(dodeliSmenu)
                                .addGap(38, 38, 38)))))
                .addGap(0, 12, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(11, 11, 11)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(usernameField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1)
                            .addComponent(smenaField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(pretrazi)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addGap(30, 30, 30)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(izmeni)
                    .addComponent(obrisi)
                    .addComponent(dodeliSmenu)
                    .addComponent(detalji)
                    .addComponent(prikaziSve))
                .addContainerGap(7, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void pretraziActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pretraziActionPerformed
        // TODO add your handling code here:
       try {
          Blagajnik parametarPretrage = new Blagajnik();
          parametarPretrage.setUsername(usernameField.getText());
          ((TableModelBlagajnik) tabela.getModel()).setParametarPretrage(parametarPretrage);
          lista = ((TableModelBlagajnik) tabela.getModel()).getLista();
          if (lista.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Sistem ne moze da nadje blagajnik po zadatoj vrednosti", "GRESKA PRI PRETRAZIVANJU", JOptionPane.ERROR_MESSAGE);
                return;
            } else {
                JOptionPane.showMessageDialog(this, "Sistem je nasao blagajnika po zadatoj vrednosti", "USPESNA PRETRAGA", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Greska", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_pretraziActionPerformed

    private void prikaziSveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_prikaziSveActionPerformed
        // TODO add your handling code here:
         try {
            ((TableModelBlagajnik) tabela.getModel()).setParametarPretrage(new Blagajnik());
             lista = ((TableModelBlagajnik) tabela.getModel()).getLista();
             if (lista.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Sistem ne moze da nadje blagajnik po zadatoj vrednosti", "GRESKA PRI PRETRAZIVANJU", JOptionPane.ERROR_MESSAGE);
                return;
            } else {
                JOptionPane.showMessageDialog(this, "Sistem je nasao blagajnika po zadatoj vrednosti", "USPESNA PRETRAGA", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Greska", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_prikaziSveActionPerformed

    private void izmeniActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_izmeniActionPerformed
        // TODO add your handling code here:
            izaberiBlagajnika(ModForme.IZMENI); 
        
    }//GEN-LAST:event_izmeniActionPerformed

    private void obrisiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_obrisiActionPerformed
        // TODO add your handling code here:
       int odgovor = JOptionPane.showConfirmDialog(this, "Da li ste sigurni da zelite da obrisete ovog blagajnika", "Brisanje", JOptionPane.YES_NO_OPTION);

        if (odgovor == JOptionPane.YES_OPTION) {
            izaberiBlagajnika(ModForme.OBRISI);
            osveziTabeluBlagajnika();
        } else if (odgovor == JOptionPane.NO_OPTION) {
            return;
        }
    }//GEN-LAST:event_obrisiActionPerformed

    private void dodeliSmenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dodeliSmenuActionPerformed
        // TODO add your handling code here:
        int red = tabela.getSelectedRow();
        if (red == -1) {
            JOptionPane.showMessageDialog(this, "Izaberite blagajnika iz tabele.");
            return;
        }
        new DodelaSmene(tableModel.getBlagajnikAt(red)).setVisible(true);
    }//GEN-LAST:event_dodeliSmenuActionPerformed

    private void detaljiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_detaljiActionPerformed
        // TODO add your handling code here:
         izaberiBlagajnika(ModForme.PRIKAZI);
    }//GEN-LAST:event_detaljiActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton detalji;
    private javax.swing.JButton dodeliSmenu;
    private javax.swing.JButton izmeni;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton obrisi;
    private javax.swing.JButton pretrazi;
    private javax.swing.JButton prikaziSve;
    private javax.swing.JComboBox<String> smenaField;
    private javax.swing.JTable tabela;
    private javax.swing.JTextField usernameField;
    // End of variables declaration//GEN-END:variables

    private void izaberiBlagajnika(ModForme modForme) {
        indeksIzabranogBlagajnika = tabela.getSelectedRow();

        if (indeksIzabranogBlagajnika < 0) {
            JOptionPane.showMessageDialog(this, "Sistem ne moze da ucita blagajnika", "GRESKA PRI UCITAVANJU", JOptionPane.ERROR_MESSAGE);
            return;
        }

        izabraniBlagajnik = ((TableModelBlagajnik) tabela.getModel()).getBlagajnikAt(indeksIzabranogBlagajnika);
        JOptionPane.showMessageDialog(this, "Sistem je ucitao blagajnika", "USPESNO UCITAVANJE", JOptionPane.INFORMATION_MESSAGE);

        new NovBlagajnik(this, true, modForme, izabraniBlagajnik).setVisible(true);
        osveziTabeluBlagajnika();
    }

    public void obrisiBlagajnika() {
        tableModel.obrisiBlagajnika(izabraniBlagajnik);
        osveziTabeluBlagajnika();
    }

    public void osveziTabeluBlagajnika() {
        tableModel.osveziTabelu();
    }
}

