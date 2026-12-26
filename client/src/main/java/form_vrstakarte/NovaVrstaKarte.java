/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package form_vrstakarte;

import controller.ClientController;
import domen.VrstaKarte;
import forme.ModForme;
import java.awt.Frame;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author Administrator
 */
public class NovaVrstaKarte extends javax.swing.JDialog {

    private VrstaKarteForm vrstaKarteForm;
    private boolean modal;
    private ModForme modForme;
    private VrstaKarte vrstaKarte;
    

    public NovaVrstaKarte(Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        this.modForme = ModForme.KREIRAJ;
        this.vrstaKarte = new VrstaKarte();
        pripremiIzgledForme();
    }

    public NovaVrstaKarte(VrstaKarteForm parent, boolean jesteModalna,
            ModForme modForme, VrstaKarte izabranaVrstaKarte) {

        super(parent, jesteModalna);
        initComponents();

        this.modForme = modForme;
        this.vrstaKarte = izabranaVrstaKarte;

        pripremiIzgledForme();

        if (vrstaKarte != null) {
            tipFlied.setText(vrstaKarte.getTip());
            cenaField.setText(String.valueOf(vrstaKarte.getCena()));
            opisField.setText(vrstaKarte.getOpis());
        }
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        kreiraj = new javax.swing.JButton();
        tipFlied = new javax.swing.JTextField();
        cenaField = new javax.swing.JTextField();
        opisField = new javax.swing.JTextField();
        izmeni = new javax.swing.JButton();
        obrisi = new javax.swing.JButton();
        otkazi = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel1.setText("tip");

        jLabel2.setText("cena");

        jLabel3.setText("opis");

        kreiraj.setText("kreiraj");
        kreiraj.addActionListener(this::kreirajActionPerformed);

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
                        .addGap(65, 65, 65)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(opisField, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(cenaField, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(tipFlied, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(kreiraj)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(izmeni)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(obrisi)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(otkazi)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(tipFlied, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(cenaField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(opisField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(32, 32, 32)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(kreiraj)
                    .addComponent(izmeni)
                    .addComponent(obrisi)
                    .addComponent(otkazi))
                .addContainerGap(60, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void kreirajActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_kreirajActionPerformed
        // TODO add your handling code here:
        try {
            VrstaKarte vrstaKarteProvera = new VrstaKarte();
            vrstaKarteProvera.setTip(tipFlied.getText().trim());
            vrstaKarteProvera.setCena(Double.parseDouble(cenaField.getText().trim()));
            vrstaKarteProvera.setOpis(opisField.getText().trim());
            
            if(!validiraj(vrstaKarteProvera)){
                JOptionPane.showMessageDialog(this, "Loše uneti podaci.", "Greška", JOptionPane.ERROR_MESSAGE);
                return;
            }
            postaviPodatke();
            ClientController.getInstance().kreirajVrstuKarte(vrstaKarte);
            JOptionPane.showMessageDialog(this, "Sistem je kreirao vrstu karte.", "Uspeh", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } catch (NumberFormatException nfe) {
            JOptionPane.showMessageDialog(this, "Cena mora biti broj!", "Greska", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Greska", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_kreirajActionPerformed

    private void izmeniActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_izmeniActionPerformed
        // TODO add your handling code here:
        try {
            VrstaKarte vrstaKarteProvera = new VrstaKarte();
            vrstaKarteProvera.setTip(tipFlied.getText().trim());
            vrstaKarteProvera.setCena(Double.parseDouble(cenaField.getText().trim()));
            vrstaKarteProvera.setOpis(opisField.getText().trim());
            
            if(!validiraj(vrstaKarteProvera)){
                JOptionPane.showMessageDialog(this, "Loše uneti podaci.", "Greška", JOptionPane.ERROR_MESSAGE);
                return;
            }
            postaviPodatke();
            ClientController.getInstance().promeniVrstuKarte(vrstaKarte);
            JOptionPane.showMessageDialog(this, "Sistem je zapamtio vrstu karte.", "Uspeh", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } catch (NumberFormatException nfe) {
            JOptionPane.showMessageDialog(this, "Cena mora biti broj!", "Greska", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Greska", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_izmeniActionPerformed

    private void obrisiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_obrisiActionPerformed
        // TODO add your handling code here:
        try {
            ClientController.getInstance().obrisiVrstuKarte(vrstaKarte);

            JOptionPane.showMessageDialog(this,"Sistem je obrisao vrstu karte.","Uspeh",JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } catch (Exception ex) {
           if(ex instanceof SQLException){
                 JOptionPane.showMessageDialog(this, ex.getMessage(),"Greska",JOptionPane.ERROR_MESSAGE);
                 return;
            }
            else{
                JOptionPane.showMessageDialog(this, "Sistem ne može da obriše vrstu karte.","Greska",JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        }   
    }//GEN-LAST:event_obrisiActionPerformed

    private void otkaziActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_otkaziActionPerformed
        // TODO add your handling code here:
        dispose();
    }//GEN-LAST:event_otkaziActionPerformed
   
    public static boolean validiraj(VrstaKarte vk) {
            if (vk == null) {
                return false;
            }

            if (vk.getTip() == null || vk.getTip().trim().isEmpty()) {
                return false;
            }
            
            if (vk.getCena() < 0) {
                return false;
            }
            return true;
    }
    
    private void postaviPodatke() {
        vrstaKarte.setTip(tipFlied.getText().trim());
        vrstaKarte.setCena(Double.parseDouble(cenaField.getText().trim()));
        vrstaKarte.setOpis(opisField.getText().trim());
    }
    
    private void pripremiIzgledForme() {

        setLocationRelativeTo(null);

        switch (modForme) {

            case KREIRAJ -> {
                setTitle("KREIRANJE VRSTE KARTE");

                kreiraj.setVisible(true);
                izmeni.setVisible(false);
                obrisi.setVisible(false);
                otkazi.setVisible(true);
            }

            case PRIKAZI -> {
                setTitle("PRIKAZ VRSTE KARTE");

                tipFlied.setEnabled(false);
                cenaField.setEnabled(false);
                opisField.setEnabled(false);

                kreiraj.setVisible(false);
                izmeni.setVisible(false);
                obrisi.setVisible(false);
                otkazi.setVisible(true);
            }

            case IZMENI -> {
                setTitle("IZMENA VRSTE KARTE");

                kreiraj.setVisible(false);
                izmeni.setVisible(true);
                obrisi.setVisible(false);
                otkazi.setVisible(true);
            }

            case OBRISI -> {
                setTitle("BRISANJE VRSTE KARTE");

                tipFlied.setEnabled(false);
                cenaField.setEnabled(false);
                opisField.setEnabled(false);

                kreiraj.setVisible(false);
                izmeni.setVisible(false);
                obrisi.setVisible(true);
                otkazi.setVisible(true);
            }

            default -> throw new AssertionError();
        }
    }
    
    
  
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField cenaField;
    private javax.swing.JButton izmeni;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JButton kreiraj;
    private javax.swing.JButton obrisi;
    private javax.swing.JTextField opisField;
    private javax.swing.JButton otkazi;
    private javax.swing.JTextField tipFlied;
    // End of variables declaration//GEN-END:variables

}
