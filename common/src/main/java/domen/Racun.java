/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;
/**
 *
 * @author Administrator
 */
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Objects;
public class Racun implements ApstraktniDomenskiObjekat{
    private long idRacun;
    private Date datum;
    private String naziv;
    private double ukupanIznos;
    private Gledalac gledalac;
    private Blagajnik blagajnik;
    private ArrayList<StavkaRacuna> stavkeRacuna;

    public Racun(long idRacun, Date datum, String naziv, double ukupanIznos) {
        this.idRacun = idRacun;
        this.datum = datum;
        this.naziv = naziv;
        this.ukupanIznos = ukupanIznos;
    }

    public Racun() {
    }

    public Racun(long idRacun, Date datum, String naziv, double ukupanIznos, Gledalac gledalac, Blagajnik blagajnik, ArrayList<StavkaRacuna> stavkeRacuna) {
        this.idRacun = idRacun;
        this.datum = datum;
        this.naziv = naziv;
        this.ukupanIznos = ukupanIznos;
        this.gledalac = gledalac;
        this.blagajnik = blagajnik;
        this.stavkeRacuna = stavkeRacuna;
    }

    public Gledalac getGledalac() {
        return gledalac;
    }

    public void setGledalac(Gledalac gledalac) {
        this.gledalac = gledalac;
    }

    public Blagajnik getBlagajnik() {
        return blagajnik;
    }

    public void setBlagajnik(Blagajnik blagajnik) {
        this.blagajnik = blagajnik;
    }

    public ArrayList<StavkaRacuna> getStavkeRacuna() {
        return stavkeRacuna;
    }

    public void setStavkeRacuna(ArrayList<StavkaRacuna> stavkeRacuna) {
        this.stavkeRacuna = stavkeRacuna;
    }

    public long getIdRacun() {
        return idRacun;
    }

    public void setIdRacun(long idRacun) {
        this.idRacun = idRacun;
    }

    public Date getDatum() {
        return datum;
    }

    public void setDatum(Date datum) {
        this.datum = datum;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public double getUkupanIznos() {
        return ukupanIznos;
    }

    public void setUkupanIznos(double ukupanIznos) {
        this.ukupanIznos = ukupanIznos;
    }

    @Override
    public String nazivTabele() {
         return "Racun";
    }

    @Override
    public String alijas() {
        return "r";
    }

    @Override
    public String join() {
         return " JOIN Gledalac g ON (r.idGledalac = g.idGledalac)"
                 + " JOIN Mesto m ON (g.idMesto = m.idMesto)"
                 + " JOIN Blagajnik b ON (r.idBlagajnik = b.idBlagajnik)";
                
    }

    @Override
    public ArrayList<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws SQLException {
        ArrayList<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        while (rs.next()) {
            Blagajnik b = new Blagajnik(rs.getLong("idBlagajnik"), rs.getString("ime"),
                rs.getString("prezime"), rs.getString("username"), rs.getString("password"));
            Gledalac g = new Gledalac();
            g.setIdGledalac(rs.getLong("idGledalac"));
            g.setNaziv(rs.getString("g.naziv"));
            g.setEmail(rs.getString("email"));
            g.setTelefon(rs.getString("telefon"));

            Racun r = new Racun();
            r.setIdRacun(rs.getInt("idRacun"));
            r.setDatum(rs.getTimestamp("datumVreme"));
            r.setNaziv(rs.getString("r.naziv"));
            r.setUkupanIznos(rs.getDouble("ukupanIznos"));
            r.setBlagajnik(b);
            r.setGledalac(g);
            lista.add(r);
        }
        return lista;
    }

    @Override
    public String koloneZaInsert() {
         return "(datumVreme, naziv, ukupanIznos, idBlagajnik, idGledalac)";
    }

    @Override
    public String vrednostiZaInsert() {
        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String datumVreme = datum == null ? sdf.format(new java.util.Date()) : sdf.format(datum);
        return "'" + datumVreme + "','" + naziv + "'," + ukupanIznos + ","
                + blagajnik.getIdBlagajnik() + "," + gledalac.getIdGledalac();
    }

    @Override
    public String vrednostiZaUpdate() {
        return "datumVreme = '" + new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(datum)
                + "', naziv = '" + naziv + "', ukupanIznos = " + ukupanIznos + ", idBlagajnik = " + blagajnik.getIdBlagajnik()
                + ", idGledalac = " + gledalac.getIdGledalac();
    }

    @Override
    public String uslov() {
        return "idRacun = " + idRacun;
    }

    @Override
    public String dodatniUslov() {
         StringBuilder uslov = new StringBuilder(" WHERE 1=1");
         if (naziv != null && !naziv.trim().isEmpty()) 
             uslov.append(" AND r.naziv LIKE '%").append(naziv.trim()).append("%'");
         if (gledalac != null && !gledalac.getNaziv().trim().isEmpty()) 
             uslov.append(" AND g.naziv LIKE '%").append(gledalac.getNaziv().trim()).append("%'");
         if (blagajnik != null && !blagajnik.getUsername().trim().isEmpty()) 
             uslov.append(" AND b.username LIKE '%").append(blagajnik.getUsername().trim()).append("%'");
         if (stavkeRacuna != null && stavkeRacuna.get(0) != null &&  
                stavkeRacuna.get(0).getVrstaKarte() != null && !stavkeRacuna.get(0).getVrstaKarte().getTip().trim().isEmpty()) { 
            uslov.append(" AND EXISTS (SELECT 1 FROM StavkaRacuna sr")
                 .append(" JOIN VrstaKarte vk ON sr.idVrstaKarte = vk.idVrstaKarte")
                 .append(" WHERE sr.idRacun = r.idRacun")
                 .append(" AND vk.tip LIKE '%")
                 .append(stavkeRacuna.get(0).getVrstaKarte().getTip().trim())
                 .append("%')");
        }  
         return uslov.toString();
    }

    @Override
    public String toString() {
        return "Racun{" + "idRacun=" + idRacun + ", datum=" + datum + ", naziv=" + naziv + ", ukupanIznos=" + ukupanIznos + ", gledalac=" + gledalac + ", blagajnik=" + blagajnik + ", stavkeRacuna=" + stavkeRacuna + '}';
    }
    
    @Override
    public int hashCode() {
        return Long.hashCode(idRacun);
    }
 
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        final Racun other = (Racun) obj;
        return this.idRacun == other.idRacun;
    }
 
    
}
