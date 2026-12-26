package controller;

import domen.Blagajnik;
import domen.Blagajnik_Smena;
import domen.Gledalac;
import domen.Mesto;
import domen.Racun;
import domen.Smena;
import domen.VrstaKarte;
import java.util.ArrayList;
import so.blagajnik.SOKreirajBlagajnik;
import so.blagajnik.SOObrisiBlagajnik;
import so.blagajnik.SOPretraziBlagajnik;
import so.blagajnik.SOPrijaviBlagajnik;
import so.blagajnik.SOPromeniBlagajnik;
import so.blagajniksmena.SOGetSmeneBlagajnika;
import so.blagajniksmena.SOUbaciBlagajnikSmena;
import so.gledalac.SOKreirajGledalac;
import so.gledalac.SOObrisiGledalac;
import so.gledalac.SOPretraziGledalac;
import so.gledalac.SOPromeniGledalac;
import so.mesto.SOKreirajMesto;
import so.mesto.SOObrisiMesto;
import so.mesto.SOPretraziMesto;
import so.mesto.SOPromeniMesto;
import so.racun.SOKreirajRacun;
import so.racun.SOPretraziRacun;
import so.racun.SOPromeniRacun;
import so.smena.SOObrisiSmena;
import so.smena.SOPretraziSmena;
import so.smena.SOPromeniSmena;
import so.smena.SOUbaciSmena;
import so.vrstakarte.SOKreirajVrstaKarte;
import so.vrstakarte.SOObrisiVrstaKarte;
import so.vrstakarte.SOPretraziVrstaKarte;
import so.vrstakarte.SOPromeniVrstaKarte;
import domen.StavkaRacuna;
import so.racun.SOGetRacun;
import thread.ThreadClient;

public class ServerController {

    private static ServerController instance;
    private ArrayList<Blagajnik> prijavljeniBlagajnici = new ArrayList<>();

    private ServerController() {
    }

    public static ServerController getInstance() {
        if (instance == null) {
            instance = new ServerController();
        }
        return instance;
    }

    public ArrayList<Blagajnik> getPrijavljeniBlagajnici() {
        return prijavljeniBlagajnici;
    }

    public Blagajnik prijaviBlagajnika(Blagajnik b) throws Exception {
        SOPrijaviBlagajnik so = new SOPrijaviBlagajnik();
        so.templateExecute(b);
        return so.getUlogovani();
    }
    
    public void odjavi(Blagajnik zaOdjavu) {
        prijavljeniBlagajnici.remove(zaOdjavu);
    }

    public void kreirajBlagajnika(Blagajnik b) throws Exception {
        new SOKreirajBlagajnik().templateExecute(b);
    }

    public void promeniBlagajnika(Blagajnik b) throws Exception {
        new SOPromeniBlagajnik().templateExecute(b);
    }

    public void obrisiBlagajnika(Blagajnik b) throws Exception {
        new SOObrisiBlagajnik().templateExecute(b);
    }

    public ArrayList<Blagajnik> pretraziBlagajnika(Blagajnik kriterijum) throws Exception {
        SOPretraziBlagajnik so = new SOPretraziBlagajnik();
        so.templateExecute(kriterijum);
        return so.getLista();
    }

    public void kreirajGledaoca(Gledalac g) throws Exception {
        new SOKreirajGledalac().templateExecute(g);
    }

    public void promeniGledaoca(Gledalac g) throws Exception {
        new SOPromeniGledalac().templateExecute(g);
    }

    public void obrisiGledaoca(Gledalac g) throws Exception {
        new SOObrisiGledalac().templateExecute(g);
    }

    public ArrayList<Gledalac> pretraziGledaoca(Gledalac kriterijum) throws Exception {
        SOPretraziGledalac so = new SOPretraziGledalac();
        so.templateExecute(kriterijum);
        return so.getLista();
    }

    public void kreirajMesto(Mesto m) throws Exception {
        new SOKreirajMesto().templateExecute(m);
    }

    public void promeniMesto(Mesto m) throws Exception {
        new SOPromeniMesto().templateExecute(m);
    }

    public void obrisiMesto(Mesto m) throws Exception {
        new SOObrisiMesto().templateExecute(m);
    }

    public ArrayList<Mesto> pretraziMesto(Mesto kriterijum) throws Exception {
        SOPretraziMesto so = new SOPretraziMesto();
        so.templateExecute(kriterijum);
        return so.getLista();
    }

    public void kreirajVrstuKarte(VrstaKarte vk) throws Exception {
        new SOKreirajVrstaKarte().templateExecute(vk);
    }

    public void promeniVrstuKarte(VrstaKarte vk) throws Exception {
        new SOPromeniVrstaKarte().templateExecute(vk);
    }

    public void obrisiVrstuKarte(VrstaKarte vk) throws Exception {
        new SOObrisiVrstaKarte().templateExecute(vk);
    }

    public ArrayList<VrstaKarte> pretraziVrstuKarte(VrstaKarte kriterijum) throws Exception {
        SOPretraziVrstaKarte so = new SOPretraziVrstaKarte();
        so.templateExecute(kriterijum);
        return so.getLista();
    }

    public void ubaciSmenu(Smena s) throws Exception {
        new SOUbaciSmena().templateExecute(s);
    }

    public void promeniSmenu(Smena s) throws Exception {
        new SOPromeniSmena().templateExecute(s);
    }

    public void obrisiSmenu(Smena s) throws Exception {
        new SOObrisiSmena().templateExecute(s);
    }

    public ArrayList<Smena> pretraziSmenu(Smena kriterijum) throws Exception {
        SOPretraziSmena so = new SOPretraziSmena();
        so.templateExecute(kriterijum);
        return so.getLista();
    }

    public Racun kreirajRacun(Racun r) throws Exception {
        SOKreirajRacun so = new SOKreirajRacun();
        so.templateExecute(r);
        return so.getKreirani();
    }

    public void promeniRacun(Racun r) throws Exception {
        new SOPromeniRacun().templateExecute(r);
    }

    public ArrayList<Racun> pretraziRacun(Racun kriterijum) throws Exception {
        SOPretraziRacun so = new SOPretraziRacun();
        so.templateExecute(kriterijum);
        return so.getLista();
    }

    public ArrayList<StavkaRacuna> getStavkeRacuna(Racun r) throws Exception {
        SOGetRacun so = new SOGetRacun();
        so.templateExecute(r);
        return so.getLista();
    }

    public void ubaciBlagajnikSmenu(Blagajnik_Smena bs) throws Exception {
        new SOUbaciBlagajnikSmena().templateExecute(bs);
    }

    public ArrayList<Blagajnik_Smena> getSmeneBlagajnika(Blagajnik_Smena kriterijum) throws Exception {
        SOGetSmeneBlagajnika so = new SOGetSmeneBlagajnika();
        so.templateExecute(kriterijum);
        return so.getLista();
    }

    public void odjaviBlagajnika(Blagajnik b) {
        prijavljeniBlagajnici.remove(b);
    }

}
