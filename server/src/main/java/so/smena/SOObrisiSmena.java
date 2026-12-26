package so.smena;

import db.DBBroker;
import db.DBConnection;
import domen.ApstraktniDomenskiObjekat;
import domen.Smena;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import so.AbstractSO;

public class SOObrisiSmena extends AbstractSO {

    @Override
    protected void validate(ApstraktniDomenskiObjekat ado) throws Exception {
        if (!(ado instanceof Smena)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Smena!");
        }
    }

    @Override
    protected void execute(ApstraktniDomenskiObjekat ado) throws Exception {
        try {
            broker.delete(ado);
        } catch (SQLException e) {
            throw new SQLException("Smena ne moze biti obrisana jer je koristi blagajnik!");
        }
    }

}
