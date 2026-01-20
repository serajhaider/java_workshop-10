import java.rmi.Remote;
import java.rmi.RemoteException;

public interface MultiService extends Remote {
    String getCurrentDateTime() throws RemoteException;

    double[] calculate(double a, double b) throws RemoteException; // sum,diff,prod,div

    String greet(String name) throws RemoteException;

    String getStudentInfo(String studentId) throws RemoteException; // "name,marks" or "NOT_FOUND"
}
