package sem4;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class TCPServer {
    public static void main(String[] args) {
        int serverport = 12345;

        try (ServerSocket ss = new ServerSocket(serverport);) {
            System.out.println("Server is listening on port " + serverport);

            while (true) {
                Socket clientSocket = ss.accept();
                System.out.println("Accepted connection from: " + clientSocket.getInetAddress());

                BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);

                String clientMessage = in.readLine();
                System.out.println("Client says: " + clientMessage);

                out.println("Server received: " + clientMessage);

                if ("exit".equalsIgnoreCase(clientMessage)) {
                    break;
                }
                clientSocket.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println("Connection closed ");
    }
}
