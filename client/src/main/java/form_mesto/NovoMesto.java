/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package form_mesto;

import controller.ClientController;
import domen.Mesto;
import forme.ModForme;
import java.awt.Frame;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class NovoMesto extends javax.swing.JDialog {
    
    private Mesto mesto;
    private final ModForme modForme;

    public NovoMesto(Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        this.modForme = ModForme.KREIRAJ;
        this.mesto = new Mesto();
        pripremiIzgledForme();
    }

    public NovoMesto(MestoForm parent, boolean jesteModalna, ModForme modForme, Mesto izabranoMesto) {
        super(parent, jesteModalna);
        initComponents();
        this.modForme = modForme;
        this.mesto = izabranoMesto;
        pripremiIzgledForme();

        if (mesto != null) {
            nazivField.setText(mesto.getNaziv());
            brojField.setText(mesto.getPostanskiBroj());
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        kriraj = new javax.swing.JButton();
        nazivField = new javax.swing.JTextField();
        brojField = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        izmeni = new javax.swing.JButton();
        obrisi = new javax.swing.JButton();
        otkazi = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        kriraj.setText("krieiraj");
        kriraj.addActionListener(this::krirajActionPerformed);

        brojField.addActionListener(this::brojFieldActionPerformed);

        jLabel1.setText("naziv");

        jLabel2.setText("postanski broj");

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
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(33, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(42, 42, 42))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(nazivField, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(brojField, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(kriraj)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(izmeni)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(obrisi)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(otkazi)))
                .addGap(21, 21, 21))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(28, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(nazivField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(brojField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addGap(27, 27, 27)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(kriraj)
                    .addComponent(izmeni)
                    .addComponent(obrisi)
                    .addComponent(otkazi))
                .addGap(30, 30, 30))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void brojFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_brojFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_brojFieldActionPerformed

    private void krirajActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_krirajActionPerformed
        // TODO add your handling code here:
        try {
            Mesto mestoProvera = new Mesto();
            mestoProvera.setNaziv(nazivField.getText().trim());
            mestoProvera.setPostanskiBroj(brojField.getText().trim());
            
            if(!validiraj(mestoProvera)){
                JOptionPane.showMessageDialog(this, "Loše uneti podaci.", "Greška", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            postaviPodatke();
            ClientController.getInstance().kreirajMesto(mesto);
            JOptionPane.showMessageDialog(this, "Sistem je kreirao mesto.", "Uspeh", JOptionPane.INFORMATION_MESSAGE);
            dispose();
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Greska", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_krirajActionPerformed

    private void izmeniActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_izmeniActionPerformed
        // TODO add your handling code here:
        try {
            Mesto mestoProvera = new Mesto();
            mestoProvera.setNaziv(nazivField.getText().trim());
            mestoProvera.setPostanskiBroj(brojField.getText().trim());
            
            if(!validiraj(mestoProvera)){
                JOptionPane.showMessageDialog(this, "Loše uneti podaci.", "Greška", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            postaviPodatke();
            ClientController.getInstance().promeniMesto(mesto);
            JOptionPane.showMessageDialog(this, "Sistem je zapamtio mesto.", "Uspeh", JOptionPane.INFORMATION_MESSAGE);
            dispose();
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Greska", JOptionPane.ERROR_MESSAGE);
        }
        
    }//GEN-LAST:event_izmeniActionPerformed

    private void obrisiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_obrisiActionPerformed
        // TODO add your handling code here:
        try {
            ClientController.getInstance().obrisiMesto(mesto);
            JOptionPane.showMessageDialog(this, "Sistem je obrisao mesto.", "Uspeh", JOptionPane.INFORMATION_MESSAGE );
            dispose();
        } catch (Exception ex) {
            if(ex instanceof SQLException){
                 JOptionPane.showMessageDialog(this, ex.getMessage(),"Greska",JOptionPane.ERROR_MESSAGE);
                 return;
            }
            else{
                JOptionPane.showMessageDialog(this, "Sistem ne može da obriše mesto.","Greska",JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        }
        
    }//GEN-LAST:event_obrisiActionPerformed

    private void otkaziActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_otkaziActionPerformed
        // TODO add your handling code here:
         dispose();
    }//GEN-LAST:event_otkaziActionPerformed
    public static boolean validiraj(Mesto m) {
        if (m == null) {
            return false;
        }

        if (m.getNaziv() == null || m.getNaziv().trim().isEmpty()) {
            return false;
        }

        if (!m.getNaziv().trim().matches(
                "[a-zA-ZšđčćžŠĐČĆŽ ]+")) {
            return false;
        }

        if (m.getPostanskiBroj() == null || m.getPostanskiBroj().trim().isEmpty()) {
            return false;
        }

        if (!m.getPostanskiBroj().matches("[0-9]+")) {
            return false;
        }

        return true;
    }
    
    private void pripremiIzgledForme() {
        setLocationRelativeTo(null);
        switch (modForme) {

            case KREIRAJ -> {
                setTitle("KREIRANJE MESTA");

                kriraj.setVisible(true);
                izmeni.setVisible(false);
                obrisi.setVisible(false);
                otkazi.setVisible(true);
            }

            case PRIKAZI -> {
                setTitle("PRIKAZ MESTA");

                nazivField.setEnabled(false);
                brojField.setEnabled(false);

                kriraj.setVisible(false);
                izmeni.setVisible(false);
                obrisi.setVisible(false);
                otkazi.setVisible(true);
            }

            case IZMENI -> {
                setTitle("IZMENA MESTA");

                kriraj.setVisible(false);
                izmeni.setVisible(true);
                obrisi.setVisible(false);
                otkazi.setVisible(true);
            }

            case OBRISI -> {
                setTitle("BRISANJE MESTA");

                nazivField.setEnabled(false);
                brojField.setEnabled(false);

                kriraj.setVisible(false);
                izmeni.setVisible(false);
                obrisi.setVisible(true);
                otkazi.setVisible(true);
            }

            default -> throw new AssertionError();
        }
    }
    
    private void postaviPodatke() {
        mesto.setNaziv(nazivField.getText().trim());
        mesto.setPostanskiBroj(brojField.getText().trim());
    }   

  
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField brojField;
    private javax.swing.JButton izmeni;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JButton kriraj;
    private javax.swing.JTextField nazivField;
    private javax.swing.JButton obrisi;
    private javax.swing.JButton otkazi;
    // End of variables declaration//GEN-END:variables
}
