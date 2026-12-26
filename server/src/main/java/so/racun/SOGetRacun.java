/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package so.racun;
import domen.ApstraktniDomenskiObjekat;
import domen.Racun;
import domen.StavkaRacuna;
import java.util.ArrayList;
import so.AbstractSO;

public class SOGetRacun extends AbstractSO {

    private ArrayList<StavkaRacuna> lista;

    @Override
    protected void validate(ApstraktniDomenskiObjekat ado) throws Exception {
        if (!(ado instanceof Racun)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Racun!");
        }
        if (((Racun) ado).getIdRacun() == 0) {
            throw new Exception("Racun mora imati validan ID!");
        }
    }

    @Override
    protected void execute(ApstraktniDomenskiObjekat ado) throws Exception {
        Racun r = (Racun) ado;

        StavkaRacuna kriterijum = new StavkaRacuna();
        kriterijum.setRacun(r);

        ArrayList<ApstraktniDomenskiObjekat> rezultat = broker.select(kriterijum);
        lista = (ArrayList<StavkaRacuna>) (ArrayList<?>) rezultat;
    }

    public ArrayList<StavkaRacuna> getLista() {
        return lista;
    }

}