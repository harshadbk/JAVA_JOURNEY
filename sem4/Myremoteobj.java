package sem4;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class Myremoteobj extends UnicastRemoteObject implements Myremote {
    Myremoteobj() throws RemoteException {

    }

    public String domath() {
        return "I Love You Aakruti";
    }

}
