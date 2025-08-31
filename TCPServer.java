import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.net.ServerSocket;
import java.net.Socket;

public class TCPServer {
    public static void main(String[] args) {
        System.out.println("waiting for client request ");
        try {
            ServerSocket s = new ServerSocket(9000);
            Socket sos = s.accept();
            System.out.println("connection done ");
            BufferedReader br = new BufferedReader(new InputStreamReader(sos.getInputStream()));
            String tem = br.readLine();
            System.out.println("received data : " + tem);
            PrintStream pr = new PrintStream(sos.getOutputStream());

            String s2 = "yes i got this data ";
            pr.println(s2 + tem);

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
