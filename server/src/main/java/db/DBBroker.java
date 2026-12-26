package db;

import domen.ApstraktniDomenskiObjekat;
import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public class DBBroker implements DBConnectionInterface<ApstraktniDomenskiObjekat>{

    public ArrayList<ApstraktniDomenskiObjekat> select(ApstraktniDomenskiObjekat ado) throws SQLException {
        String upit = "SELECT * FROM " + ado.nazivTabele() + " " + ado.alijas() + " " + ado.join() + " " + ado.dodatniUslov();
        System.out.println(upit + "\n");

        Statement s = DBConnection.getInstance().getConnection().createStatement();
        ResultSet rs = s.executeQuery(upit);
        return ado.vratiListu(rs);
    }

    public Statement insert(ApstraktniDomenskiObjekat ado) throws SQLException {
        String naredba = "INSERT INTO " + ado.nazivTabele() + " " + ado.koloneZaInsert() + " VALUES(" + ado.vrednostiZaInsert() + ")";
        System.out.println(naredba + "\n");
        Statement ps = DBConnection.getInstance().getConnection().createStatement();
        ps.executeUpdate(naredba, Statement.RETURN_GENERATED_KEYS);
        return ps;
       
    }

    public void update(ApstraktniDomenskiObjekat ado) throws SQLException {
 
        String naredba = "UPDATE " + ado.nazivTabele() + " SET "+ ado.vrednostiZaUpdate() + " WHERE " + ado.uslov();
        System.out.println(naredba + "\n");
        Statement s = DBConnection.getInstance().getConnection().createStatement();
        s.executeUpdate(naredba);
    }

    public void delete(ApstraktniDomenskiObjekat ado) throws SQLException {
        String naredba = "DELETE FROM " + ado.nazivTabele() + " WHERE " + ado.uslov();
        System.out.println(naredba + "\n");
        Statement s = DBConnection.getInstance().getConnection().createStatement();
        s.executeUpdate(naredba);
    }
    
}
