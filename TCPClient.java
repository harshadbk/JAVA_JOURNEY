import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.net.Socket;

public class TCPClient {
    public static void main(String[] args) {
        System.out.println("Client running ");
        try {
            Socket soc = new Socket("localhost", 9000);
            PrintStream ps = new PrintStream(soc.getOutputStream());
            System.out.println("enter something ");
            InputStreamReader rd = new InputStreamReader(System.in);
            BufferedReader br = new BufferedReader(rd);
            String tem = br.readLine();
            ps.println(tem);
            BufferedReader br2 = new BufferedReader(new InputStreamReader(soc.getInputStream()));
            String tm = br2.readLine();
            System.out.println(tm);
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
