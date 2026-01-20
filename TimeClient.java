import java.rmi.Naming;

public class TimeClient {
    public static void main(String[] args) {
        try {
            TimeService service =
                (TimeService) Naming.lookup("rmi://localhost/TimeService");

            String time = service.getCurrentDateTime();
            System.out.println("Current Date & Time from Server: " + time);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
