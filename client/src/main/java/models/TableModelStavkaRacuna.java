package models;

import controller.ClientController;
import domen.Racun;
import domen.StavkaRacuna;
import domen.VrstaKarte;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.table.AbstractTableModel;

public class TableModelStavkaRacuna extends AbstractTableModel implements Runnable {

    private final String[] kolone = {"Rb","Vrsta karte", "Kolicina", "Cena", "Popust", "Iznos"};
    private ArrayList<StavkaRacuna> lista = new ArrayList<>();

    public ArrayList<StavkaRacuna> getLista() {
        return lista;
    }
 

    public void setLista(ArrayList<StavkaRacuna> lista) {
        this.lista = lista != null ? lista : new ArrayList<>();
        fireTableDataChanged();
    }

    public void dodaj(StavkaRacuna sr) {
        lista.add(sr);
        fireTableDataChanged();
    }

    public void ukloni(int red) {
        lista.remove(red);
        fireTableDataChanged();
    }

    public StavkaRacuna getStavkaAt(int red) {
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
        StavkaRacuna sr = lista.get(red);
        int rb=1;
        switch (kolona) {
            case 0: return sr.getRb() !=null ? sr.getRb() : rb++;
            case 1: return sr.getVrstaKarte() != null ? sr.getVrstaKarte().toString() : "";
            case 2: return sr.getKolicina();
            case 3: return sr.getCena();
            case 4: return sr.getPopust();
            case 5: return sr.getIznos();
            default: return "";
        }
    }

    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                Thread.sleep(2000, 0);
                fireTableDataChanged();
            }

        } catch (Exception greska) {

            Logger.getLogger(TableModelGledalac.class.getName())
                    .log(Level.SEVERE, null, greska);
        }
    }
    
     public int pronadjiIndeksPoVrstiKarte(VrstaKarte vk) {
        for (int i = 0; i < lista.size(); i++) {
            VrstaKarte vkPostojece = lista.get(i).getVrstaKarte();
            if (vkPostojece != null && vkPostojece.equals(vk)) {
                return i;
            }
        }
        return -1;
    }

    public void azurirajRed(int red, StavkaRacuna sr) {
        lista.set(red, sr);
        fireTableRowsUpdated(red, red);
    }

    
}
