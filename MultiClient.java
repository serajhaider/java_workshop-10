import java.rmi.Naming;
import java.util.Scanner;

public class MultiClient {
    public static void main(String[] args) {
        try {
            MultiService service =
                (MultiService) Naming.lookup("rmi://localhost/MultiService");

            System.out.println("1) Server Time: " + service.getCurrentDateTime());

            Scanner sc = new Scanner(System.in);

            System.out.print("\nEnter your name for greeting: ");
            String name = sc.nextLine();
            System.out.println("2) Greeting: " + service.greet(name));

            System.out.print("\nEnter first number: ");
            double a = Double.parseDouble(sc.nextLine().trim());
            System.out.print("Enter second number: ");
            double b = Double.parseDouble(sc.nextLine().trim());

            double[] r = service.calculate(a, b);
            System.out.println("3) Sum: " + r[0]);
            System.out.println("   Difference: " + r[1]);
            System.out.println("   Product: " + r[2]);
            System.out.println("   Division: " + r[3]);

            System.out.print("\nEnter Student ID: ");
            String id = sc.nextLine().trim();

            String info = service.getStudentInfo(id);
            if ("NOT_FOUND".equals(info)) {
                System.out.println("4) Student not found.");
            } else {
                String[] parts = info.split(",", 2);
                System.out.println("4) Student Name: " + parts[0]);
                System.out.println("   Marks: " + parts[1]);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
