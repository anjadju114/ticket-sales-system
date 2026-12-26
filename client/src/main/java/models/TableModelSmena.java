package models;

import controller.ClientController;
import domen.Smena;
import form_smena.SmenaForm;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.AbstractTableModel;


public class TableModelSmena extends AbstractTableModel implements Runnable {

    private final String[] kolone = {"ID", "Tip smene", "Napomena", "Trajanje (h)"};
    private ArrayList<Smena> lista = new ArrayList<>();
    private Smena parametarPretrage = new Smena();
    private SmenaForm prikazSmene;

    public TableModelSmena(SmenaForm prikazSmene) {
        try {
            this.prikazSmene = prikazSmene;
            lista = ClientController.getInstance().pretraziSmenu(new Smena());
        } catch (Exception greska) {
            Logger.getLogger(TableModelSmena.class.getName()).log(Level.SEVERE, null, greska);
        }
    }

    public ArrayList<Smena> getLista() {
        return lista;
    }

    public void setLista(ArrayList<Smena> lista) {
        this.lista = lista;
        fireTableDataChanged();
    }

    public Smena getSmenaAt(int red) {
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
        Smena s = lista.get(red);

        switch (kolona) {
            case 0: return s.getIdSmena();
            case 1: return s.getTipSmene();
            case 2: return s.getNapomena();
            case 3: return s.getTrajanjeSmene();
            default: return "";
        }
    }

    public void obrisiSmenu(Smena smenaZaBrisanje) {
        lista.remove(smenaZaBrisanje);
        fireTableDataChanged();
    }

    public void setParametarPretrage(Smena parametarPretrage) {
        this.parametarPretrage = parametarPretrage;
        osveziTabelu();
    }

    public void osveziTabelu() {
        try {
            if (parametarPretrage != null) {
                  lista = ClientController.getInstance().pretraziSmenu(parametarPretrage);
            }
            else{
                  lista = ClientController.getInstance().pretraziSmenu(new Smena());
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