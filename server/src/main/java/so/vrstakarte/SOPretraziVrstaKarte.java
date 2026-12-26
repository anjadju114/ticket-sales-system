package so.vrstakarte;

import db.DBBroker;
import domen.ApstraktniDomenskiObjekat;
import domen.VrstaKarte;
import java.util.ArrayList;
import so.AbstractSO;

public class SOPretraziVrstaKarte extends AbstractSO {

    private ArrayList<VrstaKarte> lista;

    @Override
    protected void validate(ApstraktniDomenskiObjekat ado) throws Exception {
        if (!(ado instanceof VrstaKarte)) {
            throw new Exception("Prosledjeni objekat nije instanca klase VrstaKarte!");
        }
    }

    @Override
    protected void execute(ApstraktniDomenskiObjekat ado) throws Exception {
        ArrayList<ApstraktniDomenskiObjekat> rezultat = broker.select(ado);
        lista = (ArrayList<VrstaKarte>) (ArrayList<?>) rezultat;
    }

    public ArrayList<VrstaKarte> getLista() {
        return lista;
    }

}
