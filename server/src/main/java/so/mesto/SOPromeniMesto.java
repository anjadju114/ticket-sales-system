package so.mesto;

import db.DBBroker;
import domen.ApstraktniDomenskiObjekat;
import domen.Mesto;
import so.AbstractSO;

public class SOPromeniMesto extends AbstractSO {

    @Override
    protected void validate(ApstraktniDomenskiObjekat ado) throws Exception {
        if (!(ado instanceof Mesto)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Mesto!");
        }
        Mesto m = (Mesto) ado;
        if (m.getNaziv() == null || m.getNaziv().isEmpty()) {
            throw new Exception("Naziv mesta je obavezan!");
        }
        if (m.getPostanskiBroj() == null || m.getPostanskiBroj().isEmpty()) {
            throw new Exception("Postanski broj je obavezan!");
        }
    }

    @Override
    protected void execute(ApstraktniDomenskiObjekat ado) throws Exception {
        broker.update(ado);
    }

}
