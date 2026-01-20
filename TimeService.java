import java.rmi.Remote;
import java.rmi.RemoteException;

public interface TimeService extends Remote {
    String getCurrentDateTime() throws RemoteException;
}
