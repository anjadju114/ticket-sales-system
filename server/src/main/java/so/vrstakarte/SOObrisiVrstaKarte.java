package so.vrstakarte;

import db.DBBroker;
import domen.ApstraktniDomenskiObjekat;
import domen.VrstaKarte;
import java.sql.SQLException;
import so.AbstractSO;

public class SOObrisiVrstaKarte extends AbstractSO {

    @Override
    protected void validate(ApstraktniDomenskiObjekat ado) throws Exception {
        if (!(ado instanceof VrstaKarte)) {
            throw new Exception("Prosledjeni objekat nije instanca klase VrstaKarte!");
        }
    }

    @Override
    protected void execute(ApstraktniDomenskiObjekat ado) throws Exception {
        try {
            broker.delete(ado);
        } catch (SQLException e) {
            throw new SQLException("Vrsta karte ne moze biti obrisana jer se koristi na racunima!");
        }
    }

}
