/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package communication;

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.net.Socket;

/**
 *
 * @author Milan
 */
public class Sender {
    private Socket socket;
    private ObjectOutputStream out;

    public Sender(Socket socket) throws IOException {
        this.socket= socket;
        this.out = new ObjectOutputStream(socket.getOutputStream());
    }
    
    public synchronized void send(Object object) throws Exception{
        out.writeObject(object);
        out.flush();
    }
}
