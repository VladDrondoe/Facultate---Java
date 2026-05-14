package org.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ListeningClient {

    public static void main(String[] args) throws IOException {
        Socket socket = new Socket("localhost", 5001);



        while (true){
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream())
            );

            PrintWriter out = new PrintWriter(
                    socket.getOutputStream(), true
            );

            String message;
            while ((message = in.readLine()) != null) {
                System.out.println(message);
            }
            break;

        }
        socket.close();
    }
}
