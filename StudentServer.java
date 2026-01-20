import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.HashMap;
import java.util.Map;

public class StudentServer extends UnicastRemoteObject implements StudentService {

    private final Map<String, StudentRecord> db = new HashMap<>();

    // Simple record holder
    private static class StudentRecord {
        String name;
        int marks;
        StudentRecord(String name, int marks) {
            this.name = name;
            this.marks = marks;
        }
    }

    public StudentServer() throws RemoteException {
        super();
        // Sample data (edit as you like)
        db.put("101", new StudentRecord("Suraj Kumar Sah", 88));
        db.put("102", new StudentRecord("Seraj Haidar Rain", 92));
        db.put("103", new StudentRecord("Haidar Ali", 76));
    }

    @Override
    public String getStudentInfo(String studentId) throws RemoteException {
        StudentRecord r = db.get(studentId);
        if (r == null) return "NOT_FOUND";
        return r.name + "," + r.marks; // simple return format
    }

    public static void main(String[] args) {
        try {
            StudentServer server = new StudentServer();
            Naming.rebind("rmi://localhost/StudentService", server);
            System.out.println("Student Server is running...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
