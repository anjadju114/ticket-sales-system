/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Objects;

/**
 *
 * @author Administrator
 */
public class StavkaRacuna implements ApstraktniDomenskiObjekat {
    private Long rb;
    private Racun racun;
    private int kolicina; 
    private double cena; 
    private double popust;
    private double iznos;
    private VrstaKarte vrstaKarte;

    public StavkaRacuna(Long rb, Racun racun, int kolicina, double cena, double popust, double iznos, VrstaKarte vrstaKarte) {
        this.rb = rb;
        this.racun = racun;
        this.kolicina = kolicina;
        this.cena = cena;
        this.popust = popust;
        this.iznos = iznos;
        this.vrstaKarte = vrstaKarte;
    }

    public StavkaRacuna() {
    }
    

    public Racun getRacun() {
        return racun;
    }

    public void setRacun(Racun racun) {
        this.racun = racun;
    }


    public VrstaKarte getVrstaKarte() {
        return vrstaKarte;
    }

    public void setVrstaKarte(VrstaKarte vrstaKarte) {
        this.vrstaKarte = vrstaKarte;
    }

    public StavkaRacuna(Long rb, int kolicina, double cena, double popust, double iznos, VrstaKarte vrstaKarte) {
        this.rb = rb;
        this.kolicina = kolicina;
        this.cena = cena;
        this.popust = popust;
        this.iznos = iznos;
        this.vrstaKarte = vrstaKarte;
    }

    public Long getRb() {
        return rb;
    }

    public void setRb(Long rb) {
        this.rb = rb;
    }

    public int getKolicina() {
        return kolicina;
    }

    public void setKolicina(int kolicina) {
        this.kolicina = kolicina;
    }

    public double getCena() {
        return cena;
    }

    public void setCena(double cena) {
        this.cena = cena;
    }

    public double getPopust() {
        return popust;
    }

    public void setPopust(double popust) {
        this.popust = popust;
    }

    public double getIznos() {
        return iznos;
    }

    public void setIznos(double iznos) {
        this.iznos = iznos;
    }
    
    @Override
    public String nazivTabele() {
        return "stavkaracuna";
    }

    @Override
    public String alijas() {
        return "sr";
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 67 * hash + Objects.hashCode(this.rb);
        hash = 67 * hash + Objects.hashCode(this.racun);
        hash = 67 * hash + this.kolicina;
        hash = 67 * hash + (int) (Double.doubleToLongBits(this.cena) ^ (Double.doubleToLongBits(this.cena) >>> 32));
        hash = 67 * hash + (int) (Double.doubleToLongBits(this.popust) ^ (Double.doubleToLongBits(this.popust) >>> 32));
        hash = 67 * hash + (int) (Double.doubleToLongBits(this.iznos) ^ (Double.doubleToLongBits(this.iznos) >>> 32));
        hash = 67 * hash + Objects.hashCode(this.vrstaKarte);
        return hash;
    }

    @Override
    public String toString() {
        return "StavkaRacuna{" + "rb=" + rb + ", racun=" + racun + '}';
    }
    
     @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        final StavkaRacuna other = (StavkaRacuna) obj;
        return java.util.Objects.equals(this.rb, other.rb) && java.util.Objects.equals(this.racun, other.racun);
    }
    

    @Override
    public String join() {
          return " JOIN vrstakarte v ON (sr.idVrstaKarte = v.idVrstaKarte)";
    }
    
     @Override
     public ArrayList<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws SQLException {
        ArrayList<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        while (rs.next()) {
            VrstaKarte vk = new VrstaKarte(rs.getInt("idVrstaKarte"), rs.getString("tip"),
                    rs.getDouble("cena"), rs.getString("opis"));
            Racun r = new Racun();
            r.setIdRacun(rs.getLong("sr.idRacun"));
            StavkaRacuna s = new StavkaRacuna();
            s.setRb(rs.getLong("sr.rb"));
            s.setRacun(r);
            s.setKolicina(rs.getInt("sr.kolicina"));
            s.setCena(rs.getDouble("sr.cena"));
            s.setPopust(rs.getDouble("sr.popust"));
            s.setIznos(rs.getDouble("sr.iznos"));
            s.setVrstaKarte(vk);
            lista.add(s);
        }
        return lista;
    }

  @Override
    public String koloneZaInsert() {
          return "(idRacun, kolicina, cena, popust, iznos, idVrstaKarte)";
    }

    @Override
    public String vrednostiZaInsert() {
         return racun.getIdRacun() + "," + kolicina + "," + cena + "," + popust + "," + iznos + "," + vrstaKarte.getIdVrstaKarte();
    }

    @Override
    public String vrednostiZaUpdate() {
             return "kolicina = " + kolicina + ", cena = " + cena + ", popust = " + popust + ", iznos = " + iznos
                + ", idVrstaKarte = " + vrstaKarte.getIdVrstaKarte();
    }

    @Override
    public String uslov() {
         return " idRacun = " + racun.getIdRacun() + " AND rb = " + rb;
    }

    @Override
    public String dodatniUslov() {
        return " WHERE sr.idRacun = " + racun.getIdRacun();
    }
    
}
