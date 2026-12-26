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
public class Smena implements  ApstraktniDomenskiObjekat{
    private long idSmena;
    private String tipSmene;
    private String napomena;
    private double trajanjeSmene;

    public Smena(long idSmena, String tipSmene, String napomena, double trajanjeSmene) {
        this.idSmena = idSmena;
        this.tipSmene = tipSmene;
        this.napomena = napomena;
        this.trajanjeSmene = trajanjeSmene;
    }

    public Smena() {
    }

    public long getIdSmena() {
        return idSmena;
    }

    public void setIdSmena(long idSmena) {
        this.idSmena = idSmena;
    }

    public String getTipSmene() {
        return tipSmene;
    }

    public void setTipSmene(String tipSmene) {
        this.tipSmene = tipSmene;
    }

    public String getNapomena() {
        return napomena;
    }

    public void setNapomena(String napomena) {
        this.napomena = napomena;
    }

    public double getTrajanjeSmene() {
        return trajanjeSmene;
    }

    public void setTrajanjeSmene(double trajanjeSmene) {
        this.trajanjeSmene = trajanjeSmene;
    }
    
    @Override
    public String nazivTabele() {
        return "Smena";
    }

    @Override
    public String alijas() {
        return "s";
    }

    @Override
    public String join() {
        return "";
    }

    @Override
    public ArrayList<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws SQLException {
        ArrayList<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        while (rs.next()) {
            Smena s = new Smena();
            s.setIdSmena(rs.getInt("idSmena"));
            s.setTipSmene(rs.getString("tipSmene"));
            s.setNapomena(rs.getString("napomena"));
            s.setTrajanjeSmene(rs.getDouble("trajanjeSmene"));
            lista.add(s);
        }
        return lista;
    }

    @Override
    public String toString() {
        return tipSmene;
    }
    

    @Override
    public String koloneZaInsert() {
          return "(tipSmene, napomena, trajanjeSmene)";
    }

    @Override
    public String vrednostiZaInsert() {
        String nap = napomena == null || napomena.trim().isEmpty() ? "NULL" : "'" + napomena + "'";
        return "'" + tipSmene + "'," + nap + "," + trajanjeSmene;
    }

    @Override
    public String vrednostiZaUpdate() {
        String nap = napomena == null || napomena.trim().isEmpty() ? "NULL" : "'" + napomena + "'";
        return "tipSmene='" + tipSmene + "',napomena=" + nap + ",trajanjeSmene=" + trajanjeSmene;
    }

    @Override
    public String uslov() {
        return "idSmena=" + idSmena;
    }

    @Override
    public String dodatniUslov() {
        StringBuilder uslov = new StringBuilder(" WHERE 1=1");
        if (tipSmene != null && !tipSmene.trim().isEmpty()) uslov.append(" AND s.tipSmene LIKE '%").append(tipSmene.trim()).append("%'");
        return uslov.toString();
    }
    
}
