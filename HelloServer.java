// import java.rmi.*;
// import java.rmi.registry.*;

// public class HelloServer {
//     public static void main(String[] args) {
//         try {
//             Hello_service skeleton = new HelloServiceImpl();
//             Registry registry = LocateRegistry.createRegistry(4890);
//             registry.rebind("kk", skeleton);
//         } catch (Exception e) {
//             System.out.println(e);
//         }
//     }
// }

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class HelloServer {
    public static void main(String[] args) {
        try {
            // Create an instance of the implementation class
            Hello_service skeleton = new HelloServiceImpl();

            // Create a registry on port 1234
            Registry registry = LocateRegistry.createRegistry(1234);

            // Bind the implementation instance to the name "jb" in the registry
            registry.rebind("jb", skeleton);

            // Print a message indicating successful setup
            System.out.println("Server is running...");
        } catch (Exception e) {
            // Print any exceptions that occur during setup
            System.out.println("Error: " + e);
        }
    }
}
