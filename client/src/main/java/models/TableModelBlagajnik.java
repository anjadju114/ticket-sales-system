package models;

import controller.ClientController;
import domen.Blagajnik;
import form_blagajnik.BlagajnikForm;
import form_blagajnik.NovBlagajnik;
import java.time.Duration;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.AbstractTableModel;

public class TableModelBlagajnik extends AbstractTableModel implements Runnable {

    private final String[] kolone = {"ID", "Ime", "Prezime", "Korisnicko ime"};
    private ArrayList<Blagajnik> lista = new ArrayList<>();
    private Blagajnik parametarPretrage = new Blagajnik();
    private BlagajnikForm prikazBlagajnika;

    public TableModelBlagajnik(BlagajnikForm prikazBlagajnika) {
        try {
            this.prikazBlagajnika = prikazBlagajnika;
            lista = ClientController.getInstance().pretraziBlagajnika(new Blagajnik());
        } catch (Exception greska) {
            Logger.getLogger(TableModelBlagajnik.class.getName()).log(Level.SEVERE, null, greska);
        }
    }

    public ArrayList<Blagajnik> getLista() {
        return lista;
    }
    

    public void setLista(ArrayList<Blagajnik> lista) {
        this.lista = lista;
        fireTableDataChanged();
    }

    public Blagajnik getBlagajnikAt(int red) {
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
        Blagajnik b = lista.get(red);
        switch (kolona) {
            case 0: return b.getIdBlagajnik();
            case 1: return b.getIme();
            case 2: return b.getPrezime();
            case 3: return b.getUsername();
            default: return "";
        }
    }
    

    public void obrisiBlagajnika(Blagajnik blagajnikZaBrisanje) {
        lista.remove(blagajnikZaBrisanje);
        fireTableDataChanged();
    }
    
    public void setParametarPretrage(Blagajnik parametarPretrage) {
        this.parametarPretrage = parametarPretrage;
        osveziTabelu();
    }

    public void osveziTabelu() {
        try { 
            if (parametarPretrage!=null) {
                 lista = ClientController.getInstance().pretraziBlagajnika(parametarPretrage);
            }
            else{
                 lista = ClientController.getInstance().pretraziBlagajnika(new Blagajnik());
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
            Logger.getLogger(TableModelBlagajnik.class.getName()).log(Level.SEVERE, null, greska);
        }
    }
}
