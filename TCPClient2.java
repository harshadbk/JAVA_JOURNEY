import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class TCPClient2 {
    public static void main(String[] args) {
        try {

            Socket socket = new Socket("localhost", 1278);

            PrintWriter writer = new PrintWriter(socket.getOutputStream(), true);
            String clientMessage = "Hello, TCP Server! This is the client.";
            System.out.println("Sending message to server: " + clientMessage);
            writer.println(clientMessage);

            BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            String serverMessage = reader.readLine();
            System.out.println("Received message from server: " + serverMessage);

            writer.close();
            reader.close();
            socket.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
