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
public class Gledalac implements ApstraktniDomenskiObjekat {
    private Long idGledalac;
    private String naziv;
    private String email;
    private String telefon;
    private Mesto mesto;

    public Gledalac(Long idGledalac, String naziv, String email, String telefon, Mesto mesto) {
        this.idGledalac = idGledalac;
        this.naziv = naziv;
        this.email = email;
        this.telefon = telefon;
        this.mesto = mesto;
    }

    public Gledalac() {
    }

    public Mesto getMesto() {
        return mesto;
    }

    public void setMesto(Mesto mesto) {
        this.mesto = mesto;
    }

    public Long getIdGledalac() {
        return idGledalac;
    }

    public void setIdGledalac(Long idGledalac) {
        this.idGledalac = idGledalac;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefon() {
        return telefon;
    }

    public void setTelefon(String telefon) {
        this.telefon = telefon;
    }

    @Override
    public String toString() {
        return naziv;
    }
    
    

    @Override
    public String nazivTabele() {
         return "Gledalac";
    }

    @Override
    public String alijas() {
        return "g";
    }

    @Override
    public String join() {
        return " JOIN Mesto m ON (g.idMesto = m.idMesto)";
    }

    @Override
    public ArrayList<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws SQLException {
         ArrayList<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
           while (rs.next()) {
               Mesto mesto = new Mesto(rs.getLong(5), rs.getString(7), rs.getString(8));
               Gledalac g = new Gledalac(
                       rs.getLong("idGledalac"),
                       rs.getString(2),
                       rs.getString(3),
                       rs.getString(4),
                       mesto      
               );
               lista.add(g);
           }
           return lista;
    }
    
       @Override
       public String koloneZaInsert() {
           return "(naziv, email, telefon, idMesto)";
       }
       
       @Override
       public String vrednostiZaInsert() {
           return "'" + naziv + "','" + email + "','" + telefon + "'," + mesto.getIdMesto();
       }

       @Override
       public String vrednostiZaUpdate() {
           return "naziv = '" + naziv + "', email = '" + email + "', telefon = '" + telefon + "', idMesto = " + mesto.getIdMesto();
       }

       @Override
       public String uslov() {
           return " idGledalac = " + idGledalac;
       }

       @Override
       public String dodatniUslov() {
           StringBuilder uslov = new StringBuilder(" WHERE 1=1");
           if (naziv != null && !naziv.trim().isEmpty()) uslov.append(" AND g.naziv LIKE '%").append(naziv.trim()).append("%'");
           if (email != null && !email.trim().isEmpty()) uslov.append(" AND g.email LIKE '%").append(email.trim()).append("%'");
           if (telefon != null && !telefon.trim().isEmpty()) uslov.append(" AND g.telefon LIKE '%").append(telefon.trim()).append("%'");
           if (mesto != null && mesto.getNaziv() != null && !mesto.getNaziv().trim().isEmpty()) uslov.append(" AND m.naziv LIKE '%").append(mesto.getNaziv().trim()).append("%'");
           return uslov.toString();
       }

    
}
