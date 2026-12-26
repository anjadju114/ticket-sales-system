package so.blagajniksmena;

import db.DBBroker;
import domen.ApstraktniDomenskiObjekat;
import domen.Blagajnik_Smena;
import so.AbstractSO;

public class SOUbaciBlagajnikSmena extends AbstractSO {

    @Override
    protected void validate(ApstraktniDomenskiObjekat ado) throws Exception {
        if (!(ado instanceof Blagajnik_Smena)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Blagajnik_Smena!");
        }
        Blagajnik_Smena bs = (Blagajnik_Smena) ado;
        if (bs.getBlagajnik() == null || bs.getBlagajnik().getIdBlagajnik() == 0) {
            throw new Exception("Blagajnik je obavezan!");
        }
        if (bs.getSmena() == null || bs.getSmena().getIdSmena() == 0) {
            throw new Exception("Smena je obavezna!");
        }
        if (bs.getDatum() == null) {
            throw new Exception("Datum je obavezan!");
        }
    }

    @Override
    protected void execute(ApstraktniDomenskiObjekat ado) throws Exception {
        broker.insert(ado);
    }

}
