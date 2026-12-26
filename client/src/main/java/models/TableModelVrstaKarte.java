package models;

import controller.ClientController;
import domen.VrstaKarte;
import form_vrstakarte.VrstaKarteForm;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.AbstractTableModel;

public class TableModelVrstaKarte extends AbstractTableModel implements Runnable{
    private final String[] kolone = {"ID", "Tip", "Cena", "Opis"};
    private ArrayList<VrstaKarte> lista = new ArrayList<>();
    private VrstaKarte parametarPretrage ;
    private VrstaKarteForm prikazVrsteKarte;

    public TableModelVrstaKarte(VrstaKarteForm prikazVrsteKarte) {
        try {
            this.prikazVrsteKarte = prikazVrsteKarte;
            lista = ClientController.getInstance().pretraziVrstuKarte(new VrstaKarte());
        } catch (Exception greska) {
            Logger.getLogger(TableModelVrstaKarte.class.getName()).log(Level.SEVERE, null, greska);
        }
    }

    public ArrayList<VrstaKarte> getLista() {
        return lista;
    }
    

    public void setLista(ArrayList<VrstaKarte> lista) {
        this.lista = lista;
        fireTableDataChanged();
    }

    public VrstaKarte getVrstaKarteAt(int red) {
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
        VrstaKarte vk = lista.get(red);
        switch (kolona) {
            case 0: return vk.getIdVrstaKarte();
            case 1: return vk.getTip();
            case 2: return vk.getCena();
            case 3: return vk.getOpis();
            default: return "";
        }
    }

    public void obrisiVrstuKarte(VrstaKarte vrstaKarteZaBrisanje) {
        lista.remove(vrstaKarteZaBrisanje);
        fireTableDataChanged();
    }

    public void setParametarPretrage(VrstaKarte parametarPretrage) {
        this.parametarPretrage = parametarPretrage;
        osveziTabelu();
    }

    public void osveziTabelu() {
        try {
            if (parametarPretrage!=null) {
                 lista = ClientController.getInstance().pretraziVrstuKarte(parametarPretrage);
            }
            else{
                  lista = ClientController.getInstance().pretraziVrstuKarte(new VrstaKarte());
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
