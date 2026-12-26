package thread;

import controller.ServerController;
import domen.Blagajnik;
import domen.Blagajnik_Smena;
import domen.Gledalac;
import domen.Mesto;
import domen.Racun;
import domen.Smena;
import domen.VrstaKarte;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import transfer.Operacija;
import static transfer.Operacija.PRIJAVI_BLAGAJNIKA;
import transfer.Receiver;
import transfer.Request;
import transfer.Response;
import transfer.ResponseStatus;
import transfer.Sender;


public class ThreadClient extends Thread {

    private Socket socket;

    ThreadClient(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
       try {

        Sender sender = new Sender(socket);
        Receiver receiver = new Receiver(socket);

        while (!socket.isClosed()) {

            Request request = (Request) receiver.receive();
            if (request == null) {
                break;
            }
            
            Response response = handleRequest(request);
            sender.send(response);
        }
        } catch (Exception e) {
            e.printStackTrace();
       }
    }

    private Response handleRequest(Request request) {
        Response response = new Response(null, null, ResponseStatus.Success);
        try {
            switch (request.getOperation()) {

                case PRIJAVI_BLAGAJNIKA:
                    response.setData(ServerController.getInstance().prijaviBlagajnika((Blagajnik) request.getData()));
                    break;
                case DODAJ_BLAGAJNIKA:
                    ServerController.getInstance().kreirajBlagajnika((Blagajnik) request.getData());
                    break;
                case PROMENI_BLAGAJNIKA:
                    ServerController.getInstance().promeniBlagajnika((Blagajnik) request.getData());
                    break;
                case OBRISI_BLAGAJNIKA:
                    ServerController.getInstance().obrisiBlagajnika((Blagajnik) request.getData());
                    break;
                case PRETRAZI_BLAGAJNIKA:
                    response.setData(ServerController.getInstance().pretraziBlagajnika((Blagajnik) request.getData()));
                    break;
                case ODJAVA:
                     ServerController.getInstance().odjaviBlagajnika((Blagajnik) request.getData());
                     break;
                     
                case DODAJ_GLEDAOCA:
                    ServerController.getInstance().kreirajGledaoca((Gledalac) request.getData());
                    break;
                case PROMENI_GLEDAOCA:
                    ServerController.getInstance().promeniGledaoca((Gledalac) request.getData());
                    break;
                case OBRISI_GLEDAOCA:
                    ServerController.getInstance().obrisiGledaoca((Gledalac) request.getData());
                    break;
                case PRETRAZI_GLEDAOCA:
                    response.setData(ServerController.getInstance().pretraziGledaoca((Gledalac) request.getData()));
                    break;

                case DODAJ_MESTO:
                    ServerController.getInstance().kreirajMesto((Mesto) request.getData());
                    break;
                case PROMENI_MESTO:
                    ServerController.getInstance().promeniMesto((Mesto) request.getData());
                    break;
                case OBRISI_MESTO:
                    ServerController.getInstance().obrisiMesto((Mesto) request.getData());
                    break;
                case PRETRAZI_MESTO:
                    response.setData(ServerController.getInstance().pretraziMesto((Mesto) request.getData()));
                    break;

                case DODAJ_VRSTU_KARTE:
                    ServerController.getInstance().kreirajVrstuKarte((VrstaKarte) request.getData());
                    break;
                case PROMENI_VRSTU_KARTE:
                    ServerController.getInstance().promeniVrstuKarte((VrstaKarte) request.getData());
                    break;
                case OBRISI_VRSTU_KARTE:
                    ServerController.getInstance().obrisiVrstuKarte((VrstaKarte) request.getData());
                    break;
                case PRETRAZI_VRSTU_KARTE:
                    response.setData(ServerController.getInstance().pretraziVrstuKarte((VrstaKarte) request.getData()));
                    break;

                case UBACI_SMENU:
                    ServerController.getInstance().ubaciSmenu((Smena) request.getData());
                    break;
                case PROMENI_SMENU:
                    ServerController.getInstance().promeniSmenu((Smena) request.getData());
                    break;
                case OBRISI_SMENU:
                    ServerController.getInstance().obrisiSmenu((Smena) request.getData());
                    break;
                case PRETRAZI_SMENU:
                    response.setData(ServerController.getInstance().pretraziSmenu((Smena) request.getData()));
                    break;

                case DODAJ_RACUN:
                    response.setData(ServerController.getInstance().kreirajRacun((Racun) request.getData()));
                    break;
                case PROMENI_RACUN:
                    ServerController.getInstance().promeniRacun((Racun) request.getData());
                    break;
                case PRETRAZI_RACUN:
                    response.setData(ServerController.getInstance().pretraziRacun((Racun) request.getData()));
                    break;
                case UCITAJ_STAVKE_ZA_RACUN:
                    response.setData(ServerController.getInstance().getStavkeRacuna((Racun) request.getData()));
                    break;
                case DODELI_SMENU_BLAGAJNIKU:
                    ServerController.getInstance().ubaciBlagajnikSmenu((Blagajnik_Smena) request.getData());
                    break;

                default:
                    return null;
            }
        } catch (Exception ex) {
            response.setResponseStatus(ResponseStatus.Error);
            response.setException(ex);
        }
        return response;
    }

    public Socket getSocket() {
        return socket;
    }

    public void setSocket(Socket socket) {
        this.socket = socket;
    }
    
    

}
