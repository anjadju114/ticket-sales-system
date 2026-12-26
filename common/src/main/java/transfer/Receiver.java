/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package transfer;

import java.io.EOFException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.net.Socket;
import java.net.SocketException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Administrator
 */
public class Receiver implements Serializable {
    private final Socket socket;
    private final ObjectInputStream ois;

    public Receiver(Socket socket) throws IOException {
        this.socket = socket;
        this.ois = new ObjectInputStream(socket.getInputStream());
    }

    public Object receive() throws IOException, ClassNotFoundException {
        try {
            return ois.readObject();
        } catch (SocketException e) {
            Logger.getLogger(Receiver.class.getName()).log(Level.SEVERE, null, e);
        } catch (EOFException e) {
            return null;
        }
        return null;
    }
    
}
