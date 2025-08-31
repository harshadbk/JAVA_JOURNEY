// import java.rmi.*;
// import java.rmi.server.*;

// public class HelloServiceImpl extends UnicastRemoteObject implements Hello_service {
//     public HelloServiceImpl() throws RemoteException {
// super();
//     }

//     @Override
//     public void sayHello() {
//         System.out.println("hellow buttler ");
//     }

// }

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class HelloServiceImpl extends UnicastRemoteObject implements Hello_service {
    protected HelloServiceImpl() throws RemoteException {
        super();

    }

    @Override
    public void sayHello() {
        System.out.println("hellow buttler ");
    }

}