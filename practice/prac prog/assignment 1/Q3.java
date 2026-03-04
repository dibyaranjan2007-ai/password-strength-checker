import java.util.Scanner;

public class Q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean b = sc.nextBoolean();
        String msg = b ? "Access Enabled" : "Access Disabled";
        System.out.println(msg);
    }
}
