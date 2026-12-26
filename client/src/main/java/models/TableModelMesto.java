package models;

import controller.ClientController;
import domen.Mesto;
import form_mesto.MestoForm;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.AbstractTableModel;

public class TableModelMesto extends AbstractTableModel implements Runnable{

    private final String[] kolone = {"ID", "Naziv", "Postanski broj"};
    private ArrayList<Mesto> lista = new ArrayList<>();
    private Mesto parametarPretrage = new Mesto();
    private MestoForm prikazMesta;
    
    public TableModelMesto(MestoForm prikazMesta) {
        try {
            this.prikazMesta = prikazMesta;
            lista = ClientController.getInstance().pretraziMesto(new Mesto());
        } catch (Exception greska) {
            Logger.getLogger(TableModelMesto.class.getName()).log(Level.SEVERE, null, greska);
        }
    }

    public void setLista(ArrayList<Mesto> lista) {
        this.lista = lista;
        fireTableDataChanged();
    }

    public ArrayList<Mesto> getLista() {
        return lista;
    }

    public Mesto getMestoAt(int red) {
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
        Mesto m = lista.get(red);
        switch (kolona) {
            case 0: return m.getIdMesto();
            case 1: return m.getNaziv();
            case 2: return m.getPostanskiBroj();
            default: return "";
        }
    }

    public void obrisiMesto(Mesto mestoZaBrisanje) {
        lista.remove(mestoZaBrisanje);
        fireTableDataChanged();
    }

    public void setParametarPretrage(Mesto parametarPretrage) {
        this.parametarPretrage = parametarPretrage;

        osveziTabelu();
    }

    public void osveziTabelu() {
        try {
            lista = ClientController.getInstance().pretraziMesto(new Mesto());
            
            if (parametarPretrage!=null) {
                lista = ClientController.getInstance().pretraziMesto(parametarPretrage);
            }
            else{
                 lista = ClientController.getInstance().pretraziMesto(new Mesto());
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
            Logger.getLogger(TableModelMesto.class.getName()).log(Level.SEVERE, null, greska);
        }
    }

}
