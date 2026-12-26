/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 *
 * @author Administrator
 */
public class VrstaKarte implements ApstraktniDomenskiObjekat {

    private long idVrstaKarte;
    private String tip;
    private double cena;
    private String opis;

    public VrstaKarte() {
    }

    public VrstaKarte(long idVrstaKarte, String tip, double cena, String opis) {
        this.idVrstaKarte = idVrstaKarte;
        this.tip = tip;
        this.cena = cena;
        this.opis = opis;
    }

    public long getIdVrstaKarte() {
        return idVrstaKarte;
    }

    public void setIdVrstaKarte(long idVrstaKarte) {
        this.idVrstaKarte = idVrstaKarte;
    }

    public String getTip() {
        return tip;
    }

    public void setTip(String tip) {
        this.tip = tip;
    }

    public double getCena() {
        return cena;
    }

    public void setCena(double cena) {
        this.cena = cena;
    }

    public String getOpis() {
        return opis;
    }

    public void setOpis(String opis) {
        this.opis = opis;
    }

    @Override
    public String toString() {
        return tip;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        final VrstaKarte other = (VrstaKarte) obj;
        return this.idVrstaKarte == other.idVrstaKarte;
    }

    @Override
    public String nazivTabele() {
        return "vrstakarte";
    }

    @Override
    public String alijas() {
        return "v";
    }

    @Override
    public String join() {
        return "";
    }

    @Override
    public String koloneZaInsert() {
        return "(tip, cena, opis)";
    }

    @Override
    public String vrednostiZaInsert() {
         return "'" + tip + "'," + cena + "," + (opis == null || opis.trim().isEmpty() ? "NULL" : "'" + opis + "'");
    }

    @Override
    public String vrednostiZaUpdate() {
        return "tip = '" + tip + "', cena = " + cena + ", opis = " + (opis == null || opis.trim().isEmpty() ? "NULL" : "'" + opis + "'");
    }

    @Override
    public String uslov() {
         return " idVrstaKarte = " + idVrstaKarte;
    }

    @Override
    public String dodatniUslov() {
        StringBuilder uslov = new StringBuilder(" WHERE 1=1");
        if (tip != null && !tip.trim().isEmpty()) uslov.append(" AND v.tip LIKE '%").append(tip.trim()).append("%'");
        return uslov.toString();
    }

    @Override
    public ArrayList<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws SQLException {
        ArrayList<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        while (rs.next()) {
            VrstaKarte v = new VrstaKarte(
                    rs.getLong("idVrstaKarte"),
                    rs.getString("tip"),
                    rs.getDouble("cena"),
                    rs.getString("opis"));
            lista.add(v);
        }
        return lista;
    }

}
