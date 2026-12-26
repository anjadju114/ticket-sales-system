package models;

import controller.ClientController;
import domen.Racun;
import form_racun.RacunForm;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.AbstractTableModel;

public class TableModelRacun extends AbstractTableModel implements Runnable{
    
    private final String[] kolone = {"ID", "Datum/vreme", "Naziv", "Ukupan iznos", "Blagajnik", "Gledalac"};
    private ArrayList<Racun> lista = new ArrayList<>();
    private final SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy HH:mm");
    private RacunForm prikazRacuna;
    private Racun parametarPretrage;

    public TableModelRacun(RacunForm prikazRacuna) {
        try {
            this.prikazRacuna = prikazRacuna;
            lista = ClientController.getInstance().pretraziRacun(new Racun());
        } catch (Exception greska) {
            Logger.getLogger(TableModelRacun.class.getName()).log(Level.SEVERE, null, greska);
        }
    }

    public ArrayList<Racun> getLista() {
        return lista;
    }

    public void setLista(ArrayList<Racun> lista) {
        this.lista = lista;
        fireTableDataChanged();
    }

    public Racun getRacunAt(int red) {
        return lista.get(red);
    }

    @Override
    public int getRowCount() {
        return lista.size();
    }

    @Override
    public int getColumnCount() {
        return kolone.length;
    }

    @Override
    public String getColumnName(int col) {
        return kolone[col];
    }

    @Override
    public Object getValueAt(int red, int kolona) {
        Racun r = lista.get(red);

        switch (kolona) {
            case 0: return r.getIdRacun();
            case 1: return r.getDatum() != null ? sdf.format(r.getDatum()) : "";
            case 2: return r.getNaziv();
            case 3: return r.getUkupanIznos();
            case 4: return r.getBlagajnik() != null ? r.getBlagajnik().toString() : "";
            case 5: return r.getGledalac() != null ? r.getGledalac().toString() : "";
            default: return "";
        }
    }
    
    public void setParametarPretrage(Racun parametarPretrage) {
        this.parametarPretrage = parametarPretrage;
        osveziTabelu();
    }

    public void obrisiRacun(Racun racunZaBrisanje) {
        lista.remove(racunZaBrisanje);
        fireTableDataChanged();
    }

    public void osveziTabelu() {
        try {
            lista = ClientController.getInstance().pretraziRacun(new Racun());
            if (parametarPretrage!=null) {
                ArrayList<Racun> pomocnaLista = ClientController.getInstance().pretraziRacun(parametarPretrage);
                lista = pomocnaLista;
            }
            fireTableDataChanged();

        } catch (Exception greska) {
            greska.printStackTrace();
        }
    }

    @Override
    public void run() {
         try {
            while (!Thread.currentThread().isInterrupted()) {
                Thread.sleep(2000, 0);
                osveziTabelu();
            }

        } catch (Exception greska) {

            Logger.getLogger(TableModelGledalac.class.getName())
                    .log(Level.SEVERE, null, greska);
        }
    }
}
