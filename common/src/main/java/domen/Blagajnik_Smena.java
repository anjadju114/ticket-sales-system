/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;

/**
 *
 * @author Administrator
 */
public class Blagajnik_Smena implements ApstraktniDomenskiObjekat{
     private Blagajnik blagajnik;
    private Smena smena;
    private Date datum;

    public Blagajnik_Smena() {
    }

    public Blagajnik_Smena(Blagajnik blagajnik, Smena smena, Date datum) {
        this.blagajnik = blagajnik;
        this.smena = smena;
        this.datum = datum;
    }

    public Blagajnik getBlagajnik() {
        return blagajnik;
    }

    public void setBlagajnik(Blagajnik blagajnik) {
        this.blagajnik = blagajnik;
    }

    public Smena getSmena() {
        return smena;
    }

    public void setSmena(Smena smena) {
        this.smena = smena;
    }

    public Date getDatum() {
        return datum;
    }

    public void setDatum(Date datum) {
        this.datum = datum;
    }
    
    @Override
    public String toString() {
        return "Smena: "+ smena + ", Blagajnik: " + blagajnik.getIme()  + " (" + datum + ")";
    }

    @Override
    public String nazivTabele() {
        return "blagajniksmena";
    }

    @Override
    public String alijas() {
        return "bs";
    }

    @Override
    public String join() {
        return " JOIN Blagajnik b ON (bs.idBlagajnik = b.idBlagajnik)"
                + " JOIN Smena s ON (bs.idSmena = s.idSmena)";
    }

    @Override
    public ArrayList<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws SQLException {
        ArrayList<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        while (rs.next()) {
            Blagajnik b = new Blagajnik();
            b.setIdBlagajnik(rs.getLong("idBlagajnik"));
            b.setIme(rs.getString("ime"));
            b.setPrezime(rs.getString("prezime"));
            b.setUsername(rs.getString("username"));
            b.setPassword(rs.getString("password"));
            Smena s = new Smena();
            s.setIdSmena(rs.getInt("idSmena"));
            s.setTipSmene(rs.getString("tipSmene"));
            s.setNapomena(rs.getString("napomena"));
            s.setTrajanjeSmene(rs.getDouble("trajanjeSmene"));
            Blagajnik_Smena bs = new Blagajnik_Smena(b, s, rs.getDate("datum"));
            lista.add(bs);
        }
        return lista;
    }

    @Override
    public String koloneZaInsert() {
        return "(idBlagajnik, idSmena, datum)";
    }

    @Override
    public String vrednostiZaInsert() {
        return blagajnik.getIdBlagajnik() + ", " + smena.getIdSmena() + ", '"
                + new java.sql.Date(datum.getTime()) + "'";
    }

    @Override
    public String vrednostiZaUpdate() {
        return "";
    }

    @Override
    public String uslov() {
        return " idBlagajnik =" + blagajnik.getIdBlagajnik() + " AND idSmena =" + smena.getIdSmena()
                + " AND datum ='" + new java.sql.Date(datum.getTime()) + "'";
    }

    @Override
    public String dodatniUslov() {
        return " WHERE bs.idBlagajnik =" + blagajnik.getIdBlagajnik() + " ORDER BY bs.datum ASC ";
    }
    
}
