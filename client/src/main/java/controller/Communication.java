/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.io.IOException;
import java.net.Socket;
import java.util.logging.Level;
import java.util.logging.Logger;
import transfer.Receiver;
import transfer.Sender;

/**
 *
 * @author Administrator
 */
public class Communication {
    private static Communication instanca;
    private Socket soket;
    private Sender sender;
    private Receiver receiver;

    private Communication() {
    }
    

    public static Communication getInstanca() {
        if (instanca == null) {
            instanca = new Communication();
        }
        return instanca;
    }

    public void poveziSe() {
        try {
            soket = new Socket("localhost", 9000);
            sender = new Sender(soket);
            receiver = new Receiver(soket);
        } catch (IOException greska) {
            Logger.getLogger(Communication.class.getName()).log(Level.SEVERE, null, greska);
        }
    }

    public Sender getSender() {
        return sender;
    }

    public Receiver getReceiver() {
        return receiver;
    }

    public Socket getSoket() {
        return soket;
    }

    public void setSoket(Socket soket) {
        this.soket = soket;
    }
    
     public void zatvoriKonekciju() {
        try {
            if (soket != null && !soket.isClosed()) {
                soket.close();
            }
        } catch (IOException greska) {
            Logger.getLogger(Communication.class.getName()).log(Level.SEVERE, null, greska);
        }
        instanca = null;
    }
    
    
}
