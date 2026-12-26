package so.gledalac;

import db.DBBroker;
import domen.ApstraktniDomenskiObjekat;
import domen.Gledalac;
import java.util.regex.Pattern;
import so.AbstractSO;

public class SOPromeniGledalac extends AbstractSO {

    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
    private static final Pattern TELEFON_PATTERN = Pattern.compile("^\\+381[0-9]{6,10}$");

    @Override
    protected void validate(ApstraktniDomenskiObjekat ado) throws Exception {
        if (!(ado instanceof Gledalac)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Gledalac!");
        }
        Gledalac g = (Gledalac) ado;
        if (g.getNaziv() == null || g.getNaziv().isEmpty()) {
            throw new Exception("Naziv gledaoca je obavezan!");
        }
        if (g.getEmail() == null || !EMAIL_PATTERN.matcher(g.getEmail()).matches()) {
            throw new Exception("Email nije u ispravnom formatu!");
        }
        if (g.getTelefon() == null || !TELEFON_PATTERN.matcher(g.getTelefon()).matches()) {
            throw new Exception("Telefon mora biti u formatu +381XXXXXXXXX!");
        }
        if (g.getMesto() == null) {
            throw new Exception("Mesto je obavezno!");
        }
    }

    @Override
    protected void execute(ApstraktniDomenskiObjekat ado) throws Exception {
        broker.update(ado);
    }

}
