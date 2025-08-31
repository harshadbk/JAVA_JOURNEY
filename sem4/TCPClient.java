package sem4;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class TCPClient {

    public static void main(String[] args) {

        String serverAddress = "localhost";
        int serverPort = 12345;

        try (

                Socket socket = new Socket(serverAddress, serverPort);

                BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                PrintWriter output = new PrintWriter(socket.getOutputStream(), true);

                BufferedReader consoleInput = new BufferedReader(new InputStreamReader(System.in))) {
            System.out.println("Connected to the server.");

            while (true) {
                System.out.print("Enter a message (or 'exit' to quit): ");
                String userInput = consoleInput.readLine();

                output.println(userInput);

                if ("exit".equalsIgnoreCase(userInput)) {
                    break;
                }

                String serverResponse = input.readLine();
                System.out.println("Server says: " + serverResponse);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        System.out.println("Client closed.");
    }
}
