// import java.io.OutputStreamWriter;
// import java.io.PrintWriter;
// import java.net.Socket;

// public class TCPdemo {
//     public static void main(String[] args) {
//         try {

//             Socket s = new Socket("localhost", 12345);
//             PrintWriter pr = new PrintWriter(new OutputStreamWriter(s.getOutputStream()), true);
//             String mess = "i love you";
//             System.out.println("Messae send to server :" + mess);
//             pr.write(mess);
//             s.close();
//             pr.close();

//         } catch (Exception e) {
//             System.out.println(e);
//         }
//     }
// }

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.Socket;

public class TCPdemo {
    public static void main(String[] args) {
        try {
            Socket s = new Socket("localhost", 1235);
            String mess = "ipl 2024";
            PrintWriter pr = new PrintWriter(new OutputStreamWriter(s.getOutputStream()), true);
            System.out.println("Message sent to server: " + mess);
            pr.println(mess);
            BufferedReader br = new BufferedReader(new InputStreamReader(s.getInputStream()));
            String mess2 = br.readLine();
            System.out.println("Response from server: " + mess2);
            pr.close();
            br.close();
            s.close();
        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}
