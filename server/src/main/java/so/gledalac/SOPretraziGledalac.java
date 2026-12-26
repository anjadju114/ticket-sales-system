package so.gledalac;

import db.DBBroker;
import domen.ApstraktniDomenskiObjekat;
import domen.Gledalac;
import java.util.ArrayList;
import so.AbstractSO;

public class SOPretraziGledalac extends AbstractSO {

    private ArrayList<Gledalac> lista;

    @Override
    protected void validate(ApstraktniDomenskiObjekat ado) throws Exception {
        if (!(ado instanceof Gledalac)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Gledalac!");
        }
    }

    @Override
    protected void execute(ApstraktniDomenskiObjekat ado) throws Exception {
        ArrayList<ApstraktniDomenskiObjekat> rezultat = broker.select(ado);
        lista = (ArrayList<Gledalac>) (ArrayList<?>) rezultat;
    }

    public ArrayList<Gledalac> getLista() {
        return lista;
    }

}
