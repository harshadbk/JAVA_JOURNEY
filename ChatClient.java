import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ChatClient {
    public static void main(String[] args) {
        try {
            Socket socket = new Socket("localhost", 8080);
            System.out.println("Connected to server: " + socket);

            BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter writer = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader consoleReader = new BufferedReader(new InputStreamReader(System.in));
            Thread receiveThread = new Thread(() -> {
                try {
                    String receivedMessage;
                    while ((receivedMessage = reader.readLine()) != null) {
                        System.out.println("Server: " + receivedMessage);
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            });
            receiveThread.start();
            String sendMessage;
            while (true) {
                System.out.print("Client (Type 'bye' to exit): ");
                sendMessage = consoleReader.readLine();
                writer.println(sendMessage);

                if ("bye".equalsIgnoreCase(sendMessage)) {
                    break;
                }
            }
            socket.close();
            System.out.println("Client closed.");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
