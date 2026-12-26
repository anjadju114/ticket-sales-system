package so.blagajniksmena;

import db.DBBroker;
import domen.ApstraktniDomenskiObjekat;
import domen.Blagajnik_Smena;
import java.util.ArrayList;
import so.AbstractSO;

public class SOGetSmeneBlagajnika extends AbstractSO {

    private ArrayList<Blagajnik_Smena> lista;

    @Override
    protected void validate(ApstraktniDomenskiObjekat ado) throws Exception {
        if (!(ado instanceof Blagajnik_Smena)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Blagajnik_Smena!");
        }
    }

    @Override
    protected void execute(ApstraktniDomenskiObjekat ado) throws Exception {
        ArrayList<ApstraktniDomenskiObjekat> rezultat = broker.select(ado);
        lista = (ArrayList<Blagajnik_Smena>) (ArrayList<?>) rezultat;
    }

    public ArrayList<Blagajnik_Smena> getLista() {
        return lista;
    }

}
