package so.racun;

import db.DBBroker;
import db.DBConnection;
import domen.ApstraktniDomenskiObjekat;
import domen.Racun;
import domen.StavkaRacuna;
import domen.VrstaKarte;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import so.AbstractSO;

public class SOKreirajRacun extends AbstractSO {

    private Racun kreirani;

    @Override
    protected void validate(ApstraktniDomenskiObjekat ado) throws Exception {
        if (!(ado instanceof Racun)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Racun!");
        }
        Racun r = (Racun) ado;
        if (r.getNaziv() == null || r.getNaziv().isEmpty()) {
            throw new Exception("Naziv racuna je obavezan!");
        }
        if (r.getBlagajnik() == null || r.getBlagajnik().getIdBlagajnik() == 0) {
            throw new Exception("Blagajnik je obavezan!");
        }
        if (r.getGledalac() == null || r.getGledalac().getIdGledalac() == 0) {
            throw new Exception("Gledalac je obavezan!");
        }
        if (r.getStavkeRacuna() == null || r.getStavkeRacuna().isEmpty()) {
            throw new Exception("Racun mora imati bar jednu stavku (vrstu karte)!");
        }
        for (StavkaRacuna sr : r.getStavkeRacuna()) {
            if (sr.getKolicina() <= 0) {
                throw new Exception("Kolicina karata mora biti veca od 0!");
            }
            if (sr.getVrstaKarte() == null || sr.getVrstaKarte().getIdVrstaKarte() == 0) {
                throw new Exception("Vrsta karte je obavezna za svaku stavku racuna!");
            }
        }
    }

    @Override
    protected void execute(ApstraktniDomenskiObjekat ado) throws Exception {
  
        Racun r = (Racun) ado;
        r.setDatum(new java.util.Date());

        ResultSet rs = broker.insert(r).getGeneratedKeys();
        if (!rs.next()) {
            throw new Exception("Nije moguce dobiti ID novog racuna!");
        }
        r.setIdRacun(rs.getLong(1));

        for (StavkaRacuna sr : r.getStavkeRacuna()) {
            sr.setRacun(r);
            broker.insert(sr);
        }
        kreirani = r;
             
    }

    public Racun getKreirani() {
        return kreirani;
    }

}
