package sem4;

import java.net.URL;

public class urldemo {
    public static void main(String[] args) throws Exception {
        URL url = new URL("https://www.youtube.com");
        System.out.println("protocol is:" + url.getProtocol());
        System.out.println("port is:" + url.getPort());
        System.out.println(url.getHost());
        System.out.println(url.getPath());
        System.out.println(url.getQuery());
        System.out.println(url.getClass());
    }
}