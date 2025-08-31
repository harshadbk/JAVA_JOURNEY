package sem4;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;

public class urlconnection {
    public static void main(String[] args) throws Exception {
        URL url = new URL("https://gpmumbai.ac.in/");
        URLConnection con = url.openConnection();
        BufferedReader reader = new BufferedReader(new InputStreamReader(con.getInputStream()));

        String data;

        while ((data = reader.readLine()) != null) {
            System.out.println(data);
        }

        reader.close();

    }
}
