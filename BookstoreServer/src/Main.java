
import java.io.IOException;
import threads.ServerThread;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Milan
 */
public class Main {
    public static void main(String[] args) throws IOException {
        ServerThread serverThread = new ServerThread();
        serverThread.start();
    }
}
