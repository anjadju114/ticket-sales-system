package so.vrstakarte;

import db.DBBroker;
import domen.ApstraktniDomenskiObjekat;
import domen.VrstaKarte;
import so.AbstractSO;

public class SOKreirajVrstaKarte extends AbstractSO {

    @Override
    protected void validate(ApstraktniDomenskiObjekat ado) throws Exception {
        if (!(ado instanceof VrstaKarte)) {
            throw new Exception("Prosledjeni objekat nije instanca klase VrstaKarte!");
        }
        VrstaKarte vk = (VrstaKarte) ado;
        if (vk.getTip() == null || vk.getTip().isEmpty()) {
            throw new Exception("Tip karte je obavezan!");
        }
        if (vk.getCena() < 0) {
            throw new Exception("Cena mora biti veca ili jednaka 0!");
        }
    }

    @Override
    protected void execute(ApstraktniDomenskiObjekat ado) throws Exception {
        broker.insert(ado);
    }

}
