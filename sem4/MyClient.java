package sem4;

import java.rmi.registry.Registry;
import java.rmi.registry.LocateRegistry;

public class MyClient {
    public static void main(String[] args) {
        try {
            Registry rg = LocateRegistry.getRegistry("localhost", 2000);
            Myremote mr = (Myremote) rg.lookup("mymath");
            String result = mr.domath();
            System.out.println(result);
        } catch (Exception e) {
            System.out.println(e);
        }

    }
}
