package so.blagajnik;

import db.DBBroker;
import domen.ApstraktniDomenskiObjekat;
import domen.Blagajnik;
import java.util.ArrayList;
import so.AbstractSO;

public class SOPretraziBlagajnik extends AbstractSO {

    private ArrayList<Blagajnik> lista;

    @Override
    protected void validate(ApstraktniDomenskiObjekat ado) throws Exception {
        if (!(ado instanceof Blagajnik)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Blagajnik!");
        }
    }

    @Override
    protected void execute(ApstraktniDomenskiObjekat ado) throws Exception {
        ArrayList<ApstraktniDomenskiObjekat> rezultat = broker.select(ado);
        lista = (ArrayList<Blagajnik>) (ArrayList<?>) rezultat;
    }

    public ArrayList<Blagajnik> getLista() {
        return lista;
    }

}
