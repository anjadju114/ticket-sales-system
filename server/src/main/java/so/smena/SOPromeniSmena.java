package so.smena;

import db.DBBroker;
import domen.ApstraktniDomenskiObjekat;
import domen.Smena;
import so.AbstractSO;

public class SOPromeniSmena extends AbstractSO {

    @Override
    protected void validate(ApstraktniDomenskiObjekat ado) throws Exception {
        if (!(ado instanceof Smena)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Smena!");
        }
        Smena s = (Smena) ado;
        if (s.getTipSmene() == null || s.getTipSmene().isEmpty()) {
            throw new Exception("Tip smene je obavezan!");
        }
        if (s.getTrajanjeSmene() <= 0) {
            throw new Exception("Trajanje smene mora biti vece od 0!");
        }
    }

    @Override
    protected void execute(ApstraktniDomenskiObjekat ado) throws Exception {
        broker.update(ado);
    }

}
