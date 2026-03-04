import java.util.Scanner;

public class Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String role = sc.next();
        sc.nextLine(); 

        String message = sc.nextLine();

        System.out.println("Role: " + role);
        System.out.println("Message: " + message);
    }
}
