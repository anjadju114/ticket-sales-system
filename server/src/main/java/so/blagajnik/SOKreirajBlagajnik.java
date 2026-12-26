package so.blagajnik;

import db.DBBroker;
import domen.ApstraktniDomenskiObjekat;
import domen.Blagajnik;
import java.util.ArrayList;
import so.AbstractSO;

public class SOKreirajBlagajnik extends AbstractSO {

    @Override
    protected void validate(ApstraktniDomenskiObjekat ado) throws Exception {
        if (!(ado instanceof Blagajnik)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Blagajnik!");
        }
        Blagajnik b = (Blagajnik) ado;
        if (b.getIme() == null || b.getIme().isEmpty()) {
            throw new Exception("Ime je obavezno!");
        }
        if (b.getPrezime() == null || b.getPrezime().isEmpty()) {
            throw new Exception("Prezime je obavezno!");
        }
        if (b.getUsername() == null || b.getUsername().isEmpty()) {
            throw new Exception("Korisnicko ime je obavezno!");
        }
        if (b.getPassword() == null || b.getPassword().length() < 8) {
            throw new Exception("Sifra mora imati bar 8 karaktera!");
        }

        Blagajnik kriterijum = new Blagajnik();
        kriterijum.setUsername(b.getUsername());
        ArrayList<Blagajnik> blagajnici = (ArrayList<Blagajnik>) (ArrayList<?>) broker.select(kriterijum);
        for (Blagajnik postojeci : blagajnici) {
            if (postojeci.getUsername().equals(b.getUsername())) {
                throw new Exception("Blagajnik sa tim korisnickim imenom vec postoji!");
            }
        }
    }

    @Override
    protected void execute(ApstraktniDomenskiObjekat ado) throws Exception {
       broker.insert(ado);
    }

}
