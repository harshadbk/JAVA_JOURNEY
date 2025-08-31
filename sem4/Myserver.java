package sem4;

import java.rmi.registry.Registry;
import java.rmi.registry.LocateRegistry;

public class Myserver {
    public static void main(String[] args) {
        try {
            Myremote mr = new Myremoteobj();
            Registry r = LocateRegistry.createRegistry(2000);
            r.rebind("mymath", mr);
            System.out.println("Server Ready");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
