/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package form_smena;

import controller.ClientController;
import domen.Smena;
import forme.ModForme;
import java.awt.Frame;
import javax.swing.JOptionPane;

/**
 *
 * @author Administrator
 */
public class NovaSmena extends javax.swing.JDialog {
    
    private Smena smena;
    private final ModForme modForme;

    public NovaSmena(Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();

        this.modForme = ModForme.KREIRAJ;
        this.smena = new Smena();
        trajanje.setModel(new javax.swing.SpinnerNumberModel(1.0, 0.1, 24.0, 0.5));

        pripremiIzgledForme();
    }

    public NovaSmena(SmenaForm parent, boolean jesteModalna,
            ModForme modForme, Smena izabranaSmena) {

        super(parent, jesteModalna);
        initComponents();

        this.modForme = modForme;
        this.smena = izabranaSmena;

        trajanje.setModel(new javax.swing.SpinnerNumberModel(1.0, 0.1, 24.0, 0.5));

        pripremiIzgledForme();

        if (smena != null) {
            tipField.setText(smena.getTipSmene());
            napomenaField.setText(smena.getNapomena());
            trajanje.setValue(smena.getTrajanjeSmene());
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        tipField = new javax.swing.JTextField();
        napomenaField = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        trajanje = new javax.swing.JSpinner();
        kriraj = new javax.swing.JButton();
        izmeni = new javax.swing.JButton();
        obrisi = new javax.swing.JButton();
        otkazi = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel1.setText("tip");

        jLabel2.setText("napomena");

        jLabel3.setText("trajanje");

        kriraj.setText("kreiraj");
        kriraj.addActionListener(this::krirajActionPerformed);

        izmeni.setText("izmeni");
        izmeni.addActionListener(this::izmeniActionPerformed);

        obrisi.setText("obrisi");
        obrisi.addActionListener(this::obrisiActionPerformed);

        otkazi.setText("otkazi");
        otkazi.addActionListener(this::otkaziActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(81, 81, 81)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(napomenaField, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(tipField, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(trajanje, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addComponent(kriraj)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(izmeni)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(obrisi)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(otkazi)))
                .addContainerGap(30, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(tipField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(napomenaField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(trajanje, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(27, 27, 27)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(kriraj)
                    .addComponent(izmeni)
                    .addComponent(obrisi)
                    .addComponent(otkazi))
                .addContainerGap(48, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void krirajActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_krirajActionPerformed
        // TODO add your handling code here:
         try {
            Smena smenaProvera = new Smena();
            smenaProvera.setTipSmene(tipField.getText().trim());
            smenaProvera.setNapomena(napomenaField.getText().trim());
            smenaProvera.setTrajanjeSmene(((Number) trajanje.getValue()).doubleValue());
            if(!validiraj(smenaProvera)){
                JOptionPane.showMessageDialog(this, "Sistem ne moze da zapamti smenu.", "Greška", JOptionPane.ERROR_MESSAGE);
                JOptionPane.showMessageDialog(this, "Pogresno uneti podaci.", "Greška", JOptionPane.ERROR_MESSAGE);
                return;
            }
            postaviPodatke();
            ClientController.getInstance().ubaciSmenu(smena);
            JOptionPane.showMessageDialog(this, "Sistem je zapamtio smenu.", "Uspeh", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Sistem ne moze da zapamti smenu", "Greska", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_krirajActionPerformed

    private void obrisiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_obrisiActionPerformed
        // TODO add your handling code here:
         try {
            ClientController.getInstance().obrisiSmenu(smena);
            JOptionPane.showMessageDialog(this, "Sistem je obrisao smenu.", "Uspeh", JOptionPane.INFORMATION_MESSAGE);
            dispose();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),"Greska",JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_obrisiActionPerformed

    private void izmeniActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_izmeniActionPerformed
        // TODO add your handling code here:
         try {
            Smena smenaProvera = new Smena();
            smenaProvera.setTipSmene(tipField.getText().trim());
            smenaProvera.setNapomena(napomenaField.getText().trim());
            smenaProvera.setTrajanjeSmene(((Number) trajanje.getValue()).doubleValue());
            if(!validiraj(smenaProvera)){
                JOptionPane.showMessageDialog(this, "Loše uneti podaci.", "Greška", JOptionPane.ERROR_MESSAGE);
                return;
            }
            postaviPodatke();
            ClientController.getInstance().promeniSmenu(smena);
            JOptionPane.showMessageDialog(this, "Sistem je zapamtio smenu.", "Uspeh", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } catch (NumberFormatException nfe) {
            JOptionPane.showMessageDialog(this, "Trajanje mora biti broj!", "Greska", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Greska", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_izmeniActionPerformed

    private void otkaziActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_otkaziActionPerformed
        // TODO add your handling code here:
        dispose();
    }//GEN-LAST:event_otkaziActionPerformed

     public static boolean validiraj(Smena s) {
        if (s == null) {
            return false;
        }
        
        if (s.getTipSmene() == null || s.getTipSmene().trim().isEmpty()) {
            return false;
        }

        if (s.getTrajanjeSmene() <= 0) {
            return false;
        }
        return true;
    }
     
    private void pripremiIzgledForme() {

        setLocationRelativeTo(null);

        switch (modForme) {

            case KREIRAJ -> {
                setTitle("KREIRANJE SMENE");

                kriraj.setVisible(true);
                izmeni.setVisible(false);
                obrisi.setVisible(false);
                otkazi.setVisible(true);
            }

            case PRIKAZI -> {
                setTitle("PRIKAZ SMENE");

                tipField.setEnabled(false);
                napomenaField.setEnabled(false);
                trajanje.setEnabled(false);

                kriraj.setVisible(false);
                izmeni.setVisible(false);
                obrisi.setVisible(false);
                otkazi.setVisible(true);
            }

            case IZMENI -> {
                setTitle("IZMENA SMENE");

                kriraj.setVisible(false);
                izmeni.setVisible(true);
                obrisi.setVisible(false);
                otkazi.setVisible(true);
            }

            case OBRISI -> {
                setTitle("BRISANJE SMENE");

                tipField.setEnabled(false);
                napomenaField.setEnabled(false);
                trajanje.setEnabled(false);

                kriraj.setVisible(false);
                izmeni.setVisible(false);
                obrisi.setVisible(true);
                otkazi.setVisible(true);
            }

            default -> throw new AssertionError();
        }
    }

    private void postaviPodatke() {
        smena.setTipSmene(tipField.getText().trim());
        smena.setNapomena(napomenaField.getText().trim());
        smena.setTrajanjeSmene(((Number) trajanje.getValue()).doubleValue());
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton izmeni;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JButton kriraj;
    private javax.swing.JTextField napomenaField;
    private javax.swing.JButton obrisi;
    private javax.swing.JButton otkazi;
    private javax.swing.JTextField tipField;
    private javax.swing.JSpinner trajanje;
    // End of variables declaration//GEN-END:variables
}
