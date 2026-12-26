package so;

import db.DBBroker;
import db.DBConnection;
import db.DBConnectionInterface;
import domen.ApstraktniDomenskiObjekat;
import java.sql.SQLException;

public abstract class AbstractSO {
    protected DBConnectionInterface broker;

    public AbstractSO() {
        broker = new DBBroker();
    }

    protected abstract void validate(ApstraktniDomenskiObjekat ado) throws Exception;
    protected abstract void execute(ApstraktniDomenskiObjekat ado) throws Exception;

    public void templateExecute(ApstraktniDomenskiObjekat ado) throws Exception {
        try {
            openConnection();
            validate(ado);
            execute(ado);
            commit();
        } catch (Exception e) {
            rollback();
            throw e;
        }
        finally{
            closeConnection();
        }
    }
    
     protected void commit() throws Exception {
        broker.commit();
    }

    protected void rollback() throws Exception {
        broker.rollback();
    }

    private void openConnection() throws SQLException {
       broker.connect();
    }

    private void closeConnection() throws SQLException {
        broker.disconnect();
    }

}
