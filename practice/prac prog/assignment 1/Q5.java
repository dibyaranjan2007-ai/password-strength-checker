import java.util.Scanner;

public class Q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int used = a++;
        System.out.println("Used Value: " + used);
        System.out.println("Final Value: " + a);
    }
}
