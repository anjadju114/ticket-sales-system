package so.blagajnik;

import db.DBBroker;
import domen.ApstraktniDomenskiObjekat;
import domen.Blagajnik;
import java.sql.SQLException;
import so.AbstractSO;

public class SOObrisiBlagajnik extends AbstractSO {

    @Override
    protected void validate(ApstraktniDomenskiObjekat ado) throws Exception {
        if (!(ado instanceof Blagajnik)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Blagajnik!");
        }
    }

    @Override
    protected void execute(ApstraktniDomenskiObjekat ado) throws Exception {
        try {
            broker.delete(ado);
        } catch (SQLException e) {
            throw new SQLException("Blagajnik ne moze biti obrisan jer za njega postoje racuni ili smene!");
        }
    }

}
