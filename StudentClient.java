import java.rmi.Naming;
import java.util.Scanner;

public class StudentClient {
    public static void main(String[] args) {
        try {
            StudentService service =
                (StudentService) Naming.lookup("rmi://localhost/StudentService");

            Scanner sc = new Scanner(System.in);
            System.out.print("Enter Student ID: ");
            String id = sc.nextLine().trim();

            String result = service.getStudentInfo(id);

            if ("NOT_FOUND".equals(result)) {
                System.out.println("Student not found for ID: " + id);
            } else {
                String[] parts = result.split(",", 2);
                String name = parts[0];
                String marks = parts[1];
                System.out.println("Name: " + name);
                System.out.println("Marks: " + marks);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
