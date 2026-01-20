import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.time.LocalDateTime;

public class TimeServer extends UnicastRemoteObject implements TimeService {

    protected TimeServer() throws RemoteException {
        super();
    }

    @Override
    public String getCurrentDateTime() throws RemoteException {
        return LocalDateTime.now().toString();
    }

    public static void main(String[] args) {
        try {
            TimeServer server = new TimeServer();
            Naming.rebind("rmi://localhost/TimeService", server);
            System.out.println("Time Server is running...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
