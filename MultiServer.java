import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

public class MultiServer extends UnicastRemoteObject implements MultiService {

    private final Map<String, StudentRecord> db = new HashMap<>();

    private static class StudentRecord {
        String name;
        int marks;
        StudentRecord(String name, int marks) {
            this.name = name;
            this.marks = marks;
        }
    }

    public MultiServer() throws RemoteException {
        super();
        // sample student data
        db.put("101", new StudentRecord("Suraj Kumar Sah", 88));
        db.put("102", new StudentRecord("Asha Thapa", 92));
        db.put("103", new StudentRecord("Ramesh Yadav", 76));
    }

    @Override
    public String getCurrentDateTime() throws RemoteException {
        return LocalDateTime.now().toString();
    }

    @Override
    public double[] calculate(double a, double b) throws RemoteException {
        double sum = a + b;
        double diff = a - b;
        double prod = a * b;
        double div = (b != 0) ? a / b : Double.NaN;
        return new double[]{sum, diff, prod, div};
    }

    @Override
    public String greet(String name) throws RemoteException {
        if (name == null || name.trim().isEmpty()) return "Hello!";
        return "Hello, " + name.trim() + "!";
    }

    @Override
    public String getStudentInfo(String studentId) throws RemoteException {
        if (studentId == null) return "NOT_FOUND";
        StudentRecord r = db.get(studentId.trim());
        if (r == null) return "NOT_FOUND";
        return r.name + "," + r.marks;
    }

    public static void main(String[] args) {
        try {
            MultiServer server = new MultiServer();
            Naming.rebind("rmi://localhost/MultiService", server);
            System.out.println("MultiServer is running...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
