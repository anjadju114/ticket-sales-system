package so.smena;

import db.DBBroker;
import domen.ApstraktniDomenskiObjekat;
import domen.Smena;
import java.util.ArrayList;
import so.AbstractSO;

public class SOPretraziSmena extends AbstractSO {

    private ArrayList<Smena> lista;

    @Override
    protected void validate(ApstraktniDomenskiObjekat ado) throws Exception {
        if (!(ado instanceof Smena)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Smena!");
        }
    }

    @Override
    protected void execute(ApstraktniDomenskiObjekat ado) throws Exception {
        ArrayList<ApstraktniDomenskiObjekat> rezultat = broker.select(ado);
        lista = (ArrayList<Smena>) (ArrayList<?>) rezultat;
    }

    public ArrayList<Smena> getLista() {
        return lista;
    }

}
