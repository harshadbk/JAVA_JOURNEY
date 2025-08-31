package sem4;

import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.DatagramPacket;

public class udpClient {
    public static void main(String[] args) throws Exception {
        DatagramSocket clientsocket = new DatagramSocket();
        String message = "i love you aakruti";
        byte[] senddata = message.getBytes();
        InetAddress ad = InetAddress.getByName("localhost");
        int serverport = 1234;
        DatagramPacket sp = new DatagramPacket(senddata, senddata.length, ad,
                serverport);
        clientsocket.send(sp);
        clientsocket.close();
    }
}
