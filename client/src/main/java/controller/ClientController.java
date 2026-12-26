package controller;

import domen.Blagajnik;
import domen.Blagajnik_Smena;
import domen.Gledalac;
import domen.Mesto;
import domen.Racun;
import domen.Smena;
import domen.StavkaRacuna;
import domen.VrstaKarte;
import java.util.ArrayList;
import transfer.Operacija;
import transfer.Receiver;
import transfer.Request;
import transfer.Response;
import transfer.ResponseStatus;
import transfer.Sender;


public class ClientController {

    private static ClientController instance;
    
    private Sender sender;
    private Receiver receiver;
   

    private ClientController() {
        try {
          Communication.getInstanca().poveziSe();
          this.sender = Communication.getInstanca().getSender();
          this.receiver = Communication.getInstanca().getReceiver();
        } 
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static ClientController getInstance() {
        if (instance == null) {
            instance = new ClientController();
        }
        return instance;
    }

    public Blagajnik prijaviBlagajnika(Blagajnik b) throws Exception {
        return (Blagajnik) sendRequest(Operacija.PRIJAVI_BLAGAJNIKA, b);
    }

    public void kreirajBlagajnika(Blagajnik b) throws Exception {
        sendRequest(Operacija.DODAJ_BLAGAJNIKA, b);
    }

    public void promeniBlagajnika(Blagajnik b) throws Exception {
        sendRequest(Operacija.PROMENI_BLAGAJNIKA, b);
    }

    public void obrisiBlagajnika(Blagajnik b) throws Exception {
        sendRequest(Operacija.OBRISI_BLAGAJNIKA, b);
    }

    public ArrayList<Blagajnik> pretraziBlagajnika(Blagajnik kriterijum) throws Exception {
        return (ArrayList<Blagajnik>) sendRequest(Operacija.PRETRAZI_BLAGAJNIKA, kriterijum);
    }

    public void kreirajGledaoca(Gledalac g) throws Exception {
        sendRequest(Operacija.DODAJ_GLEDAOCA, g);
    }

    public void promeniGledaoca(Gledalac g) throws Exception {
        sendRequest(Operacija.PROMENI_GLEDAOCA, g);
    }

    public void obrisiGledaoca(Gledalac g) throws Exception {
        sendRequest(Operacija.OBRISI_GLEDAOCA, g);
    }

    public ArrayList<Gledalac> pretraziGledaoca(Gledalac kriterijum) throws Exception {
        return (ArrayList<Gledalac>) sendRequest(Operacija.PRETRAZI_GLEDAOCA, kriterijum);
    }

    public void kreirajMesto(Mesto m) throws Exception {
        sendRequest(Operacija.DODAJ_MESTO, m);
    }

    public void promeniMesto(Mesto m) throws Exception {
        sendRequest(Operacija.PROMENI_MESTO, m);
    }

    public void obrisiMesto(Mesto m) throws Exception {
        sendRequest(Operacija.OBRISI_MESTO, m);
    }

    public ArrayList<Mesto> pretraziMesto(Mesto kriterijum) throws Exception {
        return (ArrayList<Mesto>) sendRequest(Operacija.PRETRAZI_MESTO, kriterijum);
    }

    public void kreirajVrstuKarte(VrstaKarte vk) throws Exception {
        sendRequest(Operacija.DODAJ_VRSTU_KARTE, vk);
    }

    public void promeniVrstuKarte(VrstaKarte vk) throws Exception {
        sendRequest(Operacija.PROMENI_VRSTU_KARTE, vk);
    }

    public void obrisiVrstuKarte(VrstaKarte vk) throws Exception {
        sendRequest(Operacija.OBRISI_VRSTU_KARTE, vk);
    }

    public ArrayList<VrstaKarte> pretraziVrstuKarte(VrstaKarte kriterijum) throws Exception {
        return (ArrayList<VrstaKarte>) sendRequest(Operacija.PRETRAZI_VRSTU_KARTE, kriterijum);
    }

    public void ubaciSmenu(Smena s) throws Exception {
        sendRequest(Operacija.UBACI_SMENU, s);
    }

    public void promeniSmenu(Smena s) throws Exception {
        sendRequest(Operacija.PROMENI_SMENU, s);
    }

    public void obrisiSmenu(Smena s) throws Exception {
        sendRequest(Operacija.OBRISI_SMENU, s);
    }

    public ArrayList<Smena> pretraziSmenu(Smena kriterijum) throws Exception {
        return (ArrayList<Smena>) sendRequest(Operacija.PRETRAZI_SMENU, kriterijum);
    }

    public Racun kreirajRacun(Racun r) throws Exception {
        return (Racun) sendRequest(Operacija.DODAJ_RACUN, r);
    }

    public void promeniRacun(Racun r) throws Exception {
        sendRequest(Operacija.PROMENI_RACUN, r);
    }

    public ArrayList<Racun> pretraziRacun(Racun kriterijum) throws Exception {
        return (ArrayList<Racun>) sendRequest(Operacija.PRETRAZI_RACUN, kriterijum);
    }
    
    public ArrayList<StavkaRacuna> getStavkeRacuna(Racun r) throws Exception {
        return (ArrayList<StavkaRacuna>) sendRequest(Operacija.UCITAJ_STAVKE_ZA_RACUN, r);
    }

    public void ubaciBlagajnikSmenu(Blagajnik_Smena bs) throws Exception {
        sendRequest(Operacija.DODELI_SMENU_BLAGAJNIKU, bs);
    }

    private synchronized Object sendRequest(Operacija operation, Object data) throws Exception {
        Request request = new Request(operation, data);
        sender.send(request);
        Response response = (Response) receiver.receive();

        if (response.getResponseStatus().equals(ResponseStatus.Error)) {
            throw response.getException();
        }
        return response.getData();
    }

    public void odjava(Blagajnik ulogovaniBlagajnik) throws Exception {
        sendRequest(Operacija.ODJAVA, ulogovaniBlagajnik);
        Communication.getInstanca().zatvoriKonekciju();
        instance = null;
    }

}
