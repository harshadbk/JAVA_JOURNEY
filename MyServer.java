
import java.rmi.*;
import java.rmi.registry.*;

public class MyServer {
    public static void main(String[] args) {
        try {

            Adder skeleton = new AdderRemote();
            Registry registry = LocateRegistry.createRegistry(4848);
            registry.rebind("ss", skeleton);
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
