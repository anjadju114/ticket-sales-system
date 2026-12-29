/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package form_racun;

import controller.ClientController;
import domen.Blagajnik;
import domen.Gledalac;
import domen.Racun;
import domen.StavkaRacuna;
import domen.VrstaKarte;
import forme.ModForme;
import java.awt.Frame;
import javax.swing.JOptionPane;
import models.TableModelStavkaRacuna;
import obracun.ObracunRacuna;

/**
 *
 * @author Administrator
 */
public class NovRacun extends javax.swing.JDialog {
    
    private TableModelStavkaRacuna tableModelStavki = new TableModelStavkaRacuna();
    private Racun racun;
    private final ModForme modForme;

    public NovRacun(Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();

        this.modForme = ModForme.KREIRAJ;
        this.racun = new Racun();

        inicijalizuj();
        pripremiIzgledForme();
    }

    public NovRacun(RacunForm parent, boolean modal, ModForme modForme, Racun izabraniRacun) {
        super(parent, modal);
        initComponents();

        this.modForme = modForme;
        this.racun = izabraniRacun;

        inicijalizuj();
        ucitajPodatke();
        pripremiIzgledForme();
        
    }
    
    private void inicijalizuj() {
        tabela.setModel(tableModelStavki);
        kolicinaBox.setModel(new javax.swing.SpinnerNumberModel(1, 1, 1000, 1));
        try {
            for (Blagajnik b : ClientController.getInstance().pretraziBlagajnika(new Blagajnik())) {
                blagajnikCombo.addItem(b);
            }

            for (Gledalac g : ClientController.getInstance().pretraziGledaoca(new Gledalac())) {
                gledalacCombo.addItem(g);
            }

            for (VrstaKarte vk : ClientController.getInstance().pretraziVrstuKarte(new VrstaKarte())) {
                karteCombo.addItem(vk);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,ex.getMessage(),"Greska",JOptionPane.ERROR_MESSAGE);
        }
    }

    private void ucitajPodatke() {
        if (racun == null) {
            return;
        }

        naziv.setText(racun.getNaziv());

        if (racun.getBlagajnik() != null) {
            for (int i = 0; i < blagajnikCombo.getItemCount(); i++) {
                Blagajnik b = blagajnikCombo.getItemAt(i);

                if (b.getIdBlagajnik().equals(racun.getBlagajnik().getIdBlagajnik())) {
                    blagajnikCombo.setSelectedIndex(i);
                    break;
                }
            }
        }

        if (racun.getGledalac() != null) {
            for (int i = 0; i < gledalacCombo.getItemCount(); i++) {
                Gledalac g = gledalacCombo.getItemAt(i);

                if (g.getIdGledalac().equals(racun.getGledalac().getIdGledalac())) {
                    gledalacCombo.setSelectedIndex(i);
                    break;
                }
            }
        }

        try {
            tableModelStavki.setLista(
                    ClientController.getInstance().getStavkeRacuna(racun)
            );
            osveziUkupno();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Greska",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        naziv = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        blagajnikCombo = new javax.swing.JComboBox<>();
        gledalacCombo = new javax.swing.JComboBox<>();
        dodaj = new javax.swing.JButton();
        ukloni = new javax.swing.JButton();
        karteCombo = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        kolicinaBox = new javax.swing.JSpinner();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabela = new javax.swing.JTable();
        ukupnoLabel = new javax.swing.JLabel();
        kreiraj = new javax.swing.JButton();
        izmeni = new javax.swing.JButton();
        otkazi = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel1.setText("Naziv racuna");

        jLabel2.setText("Gledalac");

        jLabel3.setText("Blagajnik");

        blagajnikCombo.addActionListener(this::blagajnikComboActionPerformed);

        gledalacCombo.addActionListener(this::gledalacComboActionPerformed);

        dodaj.setText("dodaj Stavku");
        dodaj.addActionListener(this::dodajActionPerformed);

        ukloni.setText("ukloni Izabranu Stavku");
        ukloni.addActionListener(this::ukloniActionPerformed);

        jLabel4.setText("Vrsta Karte");

        jLabel5.setText("Kolicina");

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

        ukupnoLabel.setText("0");

        kreiraj.setText("Kreiraj Racun");
        kreiraj.addActionListener(this::kreirajActionPerformed);

        izmeni.setText("Izmeni");
        izmeni.addActionListener(this::izmeniActionPerformed);

        otkazi.setText("Otkazi");
        otkazi.addActionListener(this::otkaziActionPerformed);

        jLabel6.setText("Ukupno");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(38, 38, 38)
                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(37, 37, 37)
                        .addComponent(ukupnoLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(161, 161, 161)
                        .addComponent(kreiraj)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(izmeni)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(otkazi))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(24, 24, 24)
                                .addComponent(karteCombo, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(blagajnikCombo, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(gledalacCombo, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(naziv, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(0, 0, Short.MAX_VALUE)))))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(34, 34, 34)
                                .addComponent(jLabel5)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(kolicinaBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(28, 28, 28)
                                .addComponent(ukloni, javax.swing.GroupLayout.PREFERRED_SIZE, 184, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(65, 65, 65)
                                .addComponent(dodaj))))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 732, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(31, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(naziv, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1)
                    .addComponent(dodaj))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(blagajnikCombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ukloni))
                .addGap(11, 11, 11)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(gledalacCombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5)
                    .addComponent(kolicinaBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(karteCombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 284, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(55, 55, 55))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(kreiraj)
                        .addComponent(izmeni)
                        .addComponent(otkazi)
                        .addComponent(ukupnoLabel)
                        .addComponent(jLabel6)))
                .addContainerGap(39, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void gledalacComboActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_gledalacComboActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_gledalacComboActionPerformed

    private void dodajActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dodajActionPerformed
        // TODO add your handling code here:
        VrstaKarte vk = (VrstaKarte) karteCombo.getSelectedItem();

        if (vk == null) {
            JOptionPane.showMessageDialog(
                this,
                "Ne postoje unesene vrste karata. Prvo dodajte vrstu karte u sifarnik."
            );
            return;
        }

        int kolicina = ((Number) kolicinaBox.getValue()).intValue();
        if (kolicina <= 0) {
            JOptionPane.showMessageDialog(this, "Kolicina mora biti veca od 0.", "Greska", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int indeksPostojece = tableModelStavki.pronadjiIndeksPoVrstiKarte(vk);

        if (indeksPostojece != -1) {
            StavkaRacuna postojeca = tableModelStavki.getStavkaAt(indeksPostojece);
            int novaKolicina = postojeca.getKolicina() + kolicina;
            double popust = ObracunRacuna.izracunajPopust(novaKolicina);

            postojeca.setKolicina(novaKolicina);
            postojeca.setPopust(popust);
            postojeca.setIznos(ObracunRacuna.izracunajIznos(novaKolicina, postojeca.getCena()));

            tableModelStavki.azurirajRed(indeksPostojece, postojeca);
        } else {
            StavkaRacuna sr = new StavkaRacuna();
            sr.setVrstaKarte(vk);
            sr.setKolicina(kolicina);

            double popust = ObracunRacuna.izracunajPopust(kolicina);

            sr.setCena(vk.getCena());
            sr.setPopust(popust);
            sr.setIznos(ObracunRacuna.izracunajIznos(kolicina, vk.getCena()));

            tableModelStavki.dodaj(sr);
        }

        osveziUkupno();
    }//GEN-LAST:event_dodajActionPerformed

     private void osveziUkupno() {
        double ukupno = 0;
        for (StavkaRacuna sr : tableModelStavki.getLista()) {
            ukupno += sr.getIznos();
        }
        ukupnoLabel.setText(Double.toString(ukupno));
        
    }
    private void ukloniActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ukloniActionPerformed
        // TODO add your handling code here:
        int red = tabela.getSelectedRow();
        if (red == -1) {
            JOptionPane.showMessageDialog(this, "Izaberite stavku za uklanjanje.");
            return;
        }
        tableModelStavki.ukloni(red);
        osveziUkupno();
    }//GEN-LAST:event_ukloniActionPerformed

    private void kreirajActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_kreirajActionPerformed
        // TODO add your handling code here:
        try {
            Racun racunProvera = new Racun();
            Blagajnik blagajnikProvera = (Blagajnik) blagajnikCombo.getSelectedItem();
            Gledalac gledalacProvera = (Gledalac) gledalacCombo.getSelectedItem();
            
            racunProvera.setNaziv(naziv.getText().trim());
            racunProvera.setBlagajnik(blagajnikProvera);
            racunProvera.setGledalac(gledalacProvera);
            racunProvera.setStavkeRacuna(tableModelStavki.getLista());
            
            if(!validiraj(racunProvera)){
                JOptionPane.showMessageDialog(this, "Loše uneti podaci.", "Greška", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            postaviPodatke();
            ClientController.getInstance().kreirajRacun(racun);
            JOptionPane.showMessageDialog(this, "Sistem je kreirao račun.", "Uspeh", JOptionPane.INFORMATION_MESSAGE);
            dispose();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,"Sistem ne moze da kreira racun" +ex.getMessage(), "Greska", JOptionPane.ERROR_MESSAGE);
             ex.printStackTrace();
        }
    }//GEN-LAST:event_kreirajActionPerformed

    private void blagajnikComboActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_blagajnikComboActionPerformed
        // TODO add your handling code here:
          
    }//GEN-LAST:event_blagajnikComboActionPerformed

    private void izmeniActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_izmeniActionPerformed
        // TODO add your handling code here:
        try {
            Racun racunProvera = new Racun();
            Blagajnik blagajnikProvera = (Blagajnik) blagajnikCombo.getSelectedItem();
            Gledalac gledalacProvera = (Gledalac) gledalacCombo.getSelectedItem();
            
            racunProvera.setNaziv(naziv.getText().trim());
            racunProvera.setBlagajnik(blagajnikProvera);
            racunProvera.setGledalac(gledalacProvera);
            racunProvera.setStavkeRacuna(tableModelStavki.getLista());
            
            if(!validiraj(racunProvera)){
                JOptionPane.showMessageDialog(this, "Loše uneti podaci.", "Greška", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            postaviPodatke();
            ClientController.getInstance().promeniRacun(racun);
            JOptionPane.showMessageDialog(this, "Sistem je zapamtio račun.", "Uspeh", JOptionPane.INFORMATION_MESSAGE);
            dispose();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,"Sistem ne moze da zapamti racun", "Greska", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }//GEN-LAST:event_izmeniActionPerformed

    private void otkaziActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_otkaziActionPerformed
        // TODO add your handling code here:
         dispose();
    }//GEN-LAST:event_otkaziActionPerformed
    
    public static boolean validiraj(Racun r) {
        if (r == null) {
            return false;
        }

        if (r.getNaziv() == null || r.getNaziv().isEmpty()) {
            return false;
        }

        if (r.getBlagajnik() == null) {
            return false;
        }

        if (r.getGledalac() == null) {
            return false;
        }

        if (r.getStavkeRacuna() == null) {
            return false;
        }
        return true;
    }
    
     private void pripremiIzgledForme() {

        setLocationRelativeTo(null);

        switch (modForme) {

            case KREIRAJ -> {
                setTitle("KREIRANJE RACUNA");

                kreiraj.setVisible(true);
                izmeni.setVisible(false);
                otkazi.setVisible(true);
            }

            case PRIKAZI -> {
                setTitle("PRIKAZ RACUNA");

                naziv.setEnabled(false);
                blagajnikCombo.setEnabled(false);
                gledalacCombo.setEnabled(false);
                karteCombo.setEnabled(false);
                kolicinaBox.setEnabled(false);
                dodaj.setVisible(false);
                ukloni.setVisible(false);

                kreiraj.setVisible(false);
                izmeni.setVisible(false);
                otkazi.setVisible(true);
            }

            case IZMENI -> {
                setTitle("IZMENA RACUNA");

                kreiraj.setVisible(false);
                izmeni.setVisible(true);
                otkazi.setVisible(true);
            }

            case OBRISI -> {
                setTitle("BRISANJE RACUNA");

                naziv.setEnabled(false);
                blagajnikCombo.setEnabled(false);
                gledalacCombo.setEnabled(false);
                karteCombo.setEnabled(false);
                kolicinaBox.setEnabled(false);
                dodaj.setVisible(false);
                ukloni.setVisible(false);

                kreiraj.setVisible(false);
                izmeni.setVisible(false);
                otkazi.setVisible(true);
            }

            default -> throw new AssertionError();
        }
     }
      private void postaviPodatke() {

        racun.setNaziv(naziv.getText().trim());

        racun.setBlagajnik(
                (Blagajnik) blagajnikCombo.getSelectedItem()
        );

        racun.setGledalac(
                (Gledalac) gledalacCombo.getSelectedItem()
        );

        racun.setStavkeRacuna(tableModelStavki.getLista() );
        
        racun.setUkupanIznos(Double.valueOf(ukupnoLabel.getText()));
    }
   
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<domen.Blagajnik> blagajnikCombo;
    private javax.swing.JButton dodaj;
    private javax.swing.JComboBox<domen.Gledalac> gledalacCombo;
    private javax.swing.JButton izmeni;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JComboBox<domen.VrstaKarte> karteCombo;
    private javax.swing.JSpinner kolicinaBox;
    private javax.swing.JButton kreiraj;
    private javax.swing.JTextField naziv;
    private javax.swing.JButton otkazi;
    private javax.swing.JTable tabela;
    private javax.swing.JButton ukloni;
    private javax.swing.JLabel ukupnoLabel;
    // End of variables declaration//GEN-END:variables
}
