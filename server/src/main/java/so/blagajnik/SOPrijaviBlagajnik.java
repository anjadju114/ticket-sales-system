package so.blagajnik;

import controller.ServerController;
import db.DBBroker;
import domen.ApstraktniDomenskiObjekat;
import domen.Blagajnik;
import java.util.ArrayList;
import so.AbstractSO;

public class SOPrijaviBlagajnik extends AbstractSO {

    private Blagajnik ulogovani;

    @Override
    protected void validate(ApstraktniDomenskiObjekat ado) throws Exception {
        if (!(ado instanceof Blagajnik)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Blagajnik!");
        }
        Blagajnik b = (Blagajnik) ado;
        if (b.getUsername() == null || b.getUsername().isEmpty()) {
            throw new Exception("Korisnicko ime je obavezno!");
        }
        if (b.getPassword() == null || b.getPassword().isEmpty()) {
            throw new Exception("Sifra je obavezna!");
        }
        for (Blagajnik prijavljen : ServerController.getInstance().getPrijavljeniBlagajnici()) {
            if (prijavljen.getUsername().equals(b.getUsername())) {
                throw new Exception("Ovaj blagajnik je vec prijavljen na sistem!");
            }
        }
    }

    @Override
    protected void execute(ApstraktniDomenskiObjekat ado) throws Exception {
        Blagajnik prosledjen = (Blagajnik) ado;

        Blagajnik kriterijum = new Blagajnik();
        kriterijum.setUsername(prosledjen.getUsername());
        ArrayList<Blagajnik> blagajnici = (ArrayList<Blagajnik>) (ArrayList<?>) broker.select(kriterijum);

        for (Blagajnik b : blagajnici) {
            if (b.getUsername().equals(prosledjen.getUsername())
                    && b.getPassword().equals(prosledjen.getPassword())) {
                ulogovani = b;
                
                ServerController.getInstance().getPrijavljeniBlagajnici().add(b);
                return;
            }
        }

        throw new Exception("Korisnicko ime i sifra nisu ispravni.");
    }

    public Blagajnik getUlogovani() {
        return ulogovani;
    }

    public void setUlogovani(Blagajnik ulogovani) {
        this.ulogovani = ulogovani;
    }
    

}
