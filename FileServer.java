import java.rmi.Remote;
import java.rmi.RemoteException;

public interface FileServer extends Remote {
    byte[] dFile(String Message) throws RemoteException;
}