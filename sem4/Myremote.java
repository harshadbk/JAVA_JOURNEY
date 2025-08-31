package sem4;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface Myremote extends Remote {
    public String domath() throws RemoteException;
}