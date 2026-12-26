package so.gledalac;

import db.DBBroker;
import domen.ApstraktniDomenskiObjekat;
import domen.Gledalac;
import java.sql.SQLException;
import so.AbstractSO;

public class SOObrisiGledalac extends AbstractSO {

    @Override
    protected void validate(ApstraktniDomenskiObjekat ado) throws Exception {
        if (!(ado instanceof Gledalac)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Gledalac!");
        }
    }

    @Override
    protected void execute(ApstraktniDomenskiObjekat ado) throws Exception {
        try {
            broker.delete(ado);
        } catch (SQLException e) {
            throw new SQLException("Gledalac ne moze biti obrisan jer za njega postoje racuni!");
        }
    }

}
