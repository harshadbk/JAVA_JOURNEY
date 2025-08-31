package sem4;

import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class udpServer {
    public static void main(String[] args) throws Exception {
        DatagramSocket ss = new DatagramSocket(1234);
        byte[] receiveddata = new byte[1024];
        while (true) {
            DatagramPacket dp = new DatagramPacket(receiveddata, receiveddata.length);
            ss.receive(dp);
            String message = new String(dp.getData(), 0, dp.getLength());
            System.out.println(message);
        }
    }
}