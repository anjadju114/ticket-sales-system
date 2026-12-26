package so.racun;

import db.DBBroker;
import db.DBConnection;
import domen.ApstraktniDomenskiObjekat;
import domen.Racun;
import domen.StavkaRacuna;
import domen.VrstaKarte;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.ArrayList;
import so.AbstractSO;

public class SOPromeniRacun extends AbstractSO {

    @Override
    protected void validate(ApstraktniDomenskiObjekat ado) throws Exception {
        if (!(ado instanceof Racun)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Racun!");
        }
        Racun r = (Racun) ado;
        if (r.getIdRacun() == 0) {
            throw new Exception("Racun koji se menja mora imati validan ID!");
        }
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
        Racun racun = (Racun) ado;
        broker.update(racun);
        StavkaRacuna stavkaRacuna = new StavkaRacuna();
        stavkaRacuna.setRacun(racun);
        ArrayList<StavkaRacuna> stavke = (ArrayList<StavkaRacuna>) (ArrayList<?>) broker.select(stavkaRacuna);
        for (StavkaRacuna stavka : racun.getStavkeRacuna()) {
            stavka.setRacun(racun);
            if (stavka.getRb() != null) {
                broker.update(stavka);
            } else {
                broker.insert(stavka);
            }
        }
        for (ApstraktniDomenskiObjekat s : stavke) {
            if (!racun.getStavkeRacuna().contains(s)) {
                broker.delete(s);
            }
        }
    }

}
