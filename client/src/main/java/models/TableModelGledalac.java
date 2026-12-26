package models;

import controller.ClientController;
import domen.Gledalac;
import form_gledalac.GledalacForm;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.AbstractTableModel;

public class TableModelGledalac extends AbstractTableModel implements Runnable {
    
    private final String[] kolone = { "ID", "Naziv", "Email", "Telefon", "Mesto"};

    private ArrayList<Gledalac> lista = new ArrayList<>();
    private Gledalac parametarPretrage = new Gledalac();
    private GledalacForm prikazGledalaca;

    public TableModelGledalac(GledalacForm prikazGledalaca) {
        try {
            this.prikazGledalaca = prikazGledalaca;
            lista = ClientController.getInstance().pretraziGledaoca(new Gledalac());
        } catch (Exception greska) {
            Logger.getLogger(TableModelGledalac.class.getName()).log(Level.SEVERE, null, greska);
        }
    }

    public void setLista(ArrayList<Gledalac> lista) {
        this.lista = lista;
        fireTableDataChanged();
    }

    public ArrayList<Gledalac> getLista() {
        return lista;
    }

    public Gledalac getGledalacAt(int red) {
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
        Gledalac g = lista.get(red);

        switch (kolona) {
            case 0:
                return g.getIdGledalac();
            case 1:
                return g.getNaziv();
            case 2:
                return g.getEmail();
            case 3:
                return g.getTelefon();
            case 4:
                return g.getMesto() != null ? g.getMesto().getNaziv() : "";
            default:
                return "";
        }
    }

    public void obrisiGledaoca(Gledalac gledalacZaBrisanje) {
        lista.remove(gledalacZaBrisanje);
        fireTableDataChanged();
    }

    public void setParametarPretrage(Gledalac parametarPretrage) {
        this.parametarPretrage = parametarPretrage;
        osveziTabelu();
    }

    public void osveziTabelu() {
        try {
            lista = ClientController.getInstance().pretraziGledaoca(new Gledalac());

            if (parametarPretrage !=null) {

                ArrayList<Gledalac> pomocnaLista = new ArrayList<>();
                pomocnaLista = ClientController.getInstance().pretraziGledaoca(parametarPretrage);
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
