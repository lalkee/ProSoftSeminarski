/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package threads;

import constants.Constants;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

/**
 *
 * @author Milan
 */
public class ServerThread extends Thread {
    private ServerSocket serverSocket;
    private final List<ClientHandler> clients = new ArrayList<>();
    private volatile boolean running = true;

    public ServerThread() throws IOException {
        Properties parameters = new Properties();
        parameters.load(new FileInputStream(Constants.SERVER_PARAMS_LOCATION));
        this.serverSocket = new ServerSocket(Integer.parseInt(parameters.getProperty(Constants.PORT_KEY)));
    }

    @Override
    public void run() {
        System.out.println("Server started...");

        while (running) {
            try {
                Socket socket = serverSocket.accept();
                System.out.println("Client connected: " + socket.getInetAddress());

                ClientHandler client = new ClientHandler(socket, clients);
                synchronized (clients) {
                    clients.add(client);
                }
                client.start();

                removeClosedClients();

            } catch (IOException ex) {
                if (running) {
                    System.getLogger(ServerThread.class.getName())
                        .log(System.Logger.Level.ERROR, (String) null, ex);
                }
            }
        }

        closeAllClients();
        System.out.println("Server stopped.");
    }

    private void removeClosedClients() {
        synchronized (clients) {
            for (ClientHandler client : clients) {
                if(!client.isAlive() || client.isInterrupted())
                    clients.remove(client);
            }
        }
    }

    private void closeAllClients() {
        synchronized (clients) {
            for (ClientHandler client : clients) {
                try {
                    client.interrupt();
                    client.getSocket().close();
                } catch (IOException ignored) {}
            }
            clients.clear();
        }
    }

    public void stopServer() {
        running = false;
        try {
            serverSocket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
