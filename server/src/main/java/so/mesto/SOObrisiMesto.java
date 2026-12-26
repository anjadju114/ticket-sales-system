package so.mesto;

import db.DBBroker;
import domen.ApstraktniDomenskiObjekat;
import domen.Mesto;
import java.sql.SQLException;
import so.AbstractSO;

public class SOObrisiMesto extends AbstractSO {

    @Override
    protected void validate(ApstraktniDomenskiObjekat ado) throws Exception {
        if (!(ado instanceof Mesto)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Mesto!");
        }
    }

    @Override
    protected void execute(ApstraktniDomenskiObjekat ado) throws Exception {
        try {
            broker.delete(ado);
        } catch (SQLException e) {
            throw new SQLException("Mesto ne moze biti obrisano jer za njega postoje gledaoci!");
        }
    }

}
