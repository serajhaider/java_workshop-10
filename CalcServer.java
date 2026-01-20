import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class CalcServer extends UnicastRemoteObject implements CalcService {

    public CalcServer() throws RemoteException {
        super();
    }

    @Override
    public double[] calculate(double a, double b) throws RemoteException {
        double sum = a + b;
        double diff = a - b;
        double prod = a * b;
        double div = (b != 0) ? a / b : Double.NaN;
        return new double[]{sum, diff, prod, div};
    }

    public static void main(String[] args) {
        try {
            CalcServer server = new CalcServer();
            Naming.rebind("rmi://localhost/CalcService", server);
            System.out.println("Calculation Server is running...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
