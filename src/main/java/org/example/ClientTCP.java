package org.example;

import java.net.Socket;
import java.io.*;
import java.net.*;

public class ClientTCP {
    public static void main(String[] args) throws IOException {
        Socket socket=new Socket("localhost",5001);
        BufferedReader serverIn = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
        );

        PrintWriter serverOut = new PrintWriter(
                socket.getOutputStream(), true
        );

        BufferedReader userInput = new BufferedReader(
                new InputStreamReader(System.in)
        );

        String usermes;
        while (true){
            System.out.println(serverIn.readLine());
            System.out.println("You: ");
            usermes=userInput.readLine();
            if (usermes.equalsIgnoreCase("exit")) {
                break;
            }
            serverOut.println(usermes);

        }
        socket.close();

    }
}
