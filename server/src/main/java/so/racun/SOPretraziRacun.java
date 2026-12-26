package so.racun;

import db.DBBroker;
import domen.ApstraktniDomenskiObjekat;
import domen.Racun;
import java.util.ArrayList;
import so.AbstractSO;

public class SOPretraziRacun extends AbstractSO {

    private ArrayList<Racun> lista;

    @Override
    protected void validate(ApstraktniDomenskiObjekat ado) throws Exception {
        if (!(ado instanceof Racun)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Racun!");
        }
    }

    @Override
    protected void execute(ApstraktniDomenskiObjekat ado) throws Exception {
        ArrayList<ApstraktniDomenskiObjekat> rezultat = broker.select(ado);
        lista = (ArrayList<Racun>) (ArrayList<?>) rezultat;
    }

    public ArrayList<Racun> getLista() {
        return lista;
    }

}
