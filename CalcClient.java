import java.rmi.Naming;
import java.util.Scanner;

public class CalcClient {
    public static void main(String[] args) {
        try {
            CalcService service =
                (CalcService) Naming.lookup("rmi://localhost/CalcService");

            Scanner sc = new Scanner(System.in);
            System.out.print("Enter first number: ");
            double a = sc.nextDouble();
            System.out.print("Enter second number: ");
            double b = sc.nextDouble();

            double[] r = service.calculate(a, b);

            System.out.println("Sum: " + r[0]);
            System.out.println("Difference: " + r[1]);
            System.out.println("Product: " + r[2]);
            System.out.println("Division: " + r[3]);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
