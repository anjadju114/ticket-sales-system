package so.mesto;

import db.DBBroker;
import domen.ApstraktniDomenskiObjekat;
import domen.Mesto;
import java.util.ArrayList;
import so.AbstractSO;

public class SOPretraziMesto extends AbstractSO {

    private ArrayList<Mesto> lista;

    @Override
    protected void validate(ApstraktniDomenskiObjekat ado) throws Exception {
        if (!(ado instanceof Mesto)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Mesto!");
        }
    }

    @Override
    protected void execute(ApstraktniDomenskiObjekat ado) throws Exception {
        ArrayList<ApstraktniDomenskiObjekat> rezultat = broker.select(ado);
        lista = (ArrayList<Mesto>) (ArrayList<?>) rezultat;
    }

    public ArrayList<Mesto> getLista() {
        return lista;
    }

}
