import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class TCPser {
    public static void main(String[] args) {
        try {
            ServerSocket serverSocket = new ServerSocket(1235);
            System.out.println("Server is listening on port 125...");

            Socket clientSocket = serverSocket.accept();
            System.out.println("Client connected.");

            BufferedReader reader = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            String message = reader.readLine();
            System.out.println("Message received from client: " + message);

            reader.close();
            clientSocket.close();
            serverSocket.close();

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}
