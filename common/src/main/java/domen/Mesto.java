/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import static javax.swing.UIManager.getString;

/**
 *
 * @author Administrator
 */
public class Mesto implements ApstraktniDomenskiObjekat {
    private long idMesto;
    private String naziv;
    private String postanskiBroj;

    public Mesto() {
    }

    public Mesto(long idMesto, String naziv, String postanskiBroj) {
        this.idMesto = idMesto;
        this.naziv = naziv;
        this.postanskiBroj = postanskiBroj;
    }

    public long getIdMesto() {
        return idMesto;
    }

    public void setIdMesto(int idMesto) {
        this.idMesto = idMesto;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public String getPostanskiBroj() {
        return postanskiBroj;
    }

    public void setPostanskiBroj(String postanskiBroj) {
        this.postanskiBroj = postanskiBroj;
    }
    
    @Override
    public String nazivTabele() {
        return "Mesto";
    }

    @Override
    public String alijas() {
        return "m";
    }

    @Override
    public String join() {
        return "";
    }

    @Override
    public String toString() {
        return  naziv;
    }
    
    @Override
       public ArrayList<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws SQLException {
           ArrayList<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
           while (rs.next()) {
               Mesto m = new Mesto(
                       rs.getLong("idMesto"),
                       rs.getString("naziv"),
                       rs.getString("postanskiBroj"));
               lista.add(m);
           }
           return lista;
       }

       @Override
       public String koloneZaInsert() {
           return "(naziv, postanskiBroj)";
       }

       @Override
       public String vrednostiZaInsert() {
           return "'" + naziv + "','" + postanskiBroj + "'";
       }

       @Override
       public String vrednostiZaUpdate() {
           return "naziv = '" + naziv + "', postanskiBroj = '" + postanskiBroj + "'";
       }

       @Override
       public String uslov() {
           return " idMesto = " + idMesto;
       }

       @Override
       public String dodatniUslov() {
           StringBuilder uslov = new StringBuilder(" WHERE 1=1");
           if (naziv != null && !naziv.trim().isEmpty()) uslov.append(" AND m.naziv LIKE '%").append(naziv.trim()).append("%'");
           return uslov.toString();
       }

}
