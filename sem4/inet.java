package sem4;

import java.net.InetAddress;

public class inet {
    public static void main(String[] args) {
        try {
            InetAddress ip = InetAddress.getByName("gpmumbai.ac.in");
            System.out.println(ip);
            System.out.println(ip.getHostAddress());
            System.out.println(ip.getHostName());
            System.out.println(ip.isAnyLocalAddress());
            System.out.println(ip.getAllByName("localhost"));
            System.out.println(ip.getClass());

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
