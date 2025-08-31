package sem4;

import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class httpurl {
    public static void main(String[] args) {
        try {
            URL url = new URL("https://gpmumbai.ac.in/");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            String line;
            StringBuilder res = new StringBuilder();
            while ((line = reader.readLine()) != null) {
                res.append(line);
            }
            reader.close();
            System.out.println("response is:" + res);
            conn.disconnect();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
