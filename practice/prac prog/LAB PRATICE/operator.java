import java.util.Scanner;

public class operator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a: ");
        int a = sc.nextInt(); // Sample: 10 [cite: 8]
        System.out.print("Enter b: ");
        int b = sc.nextInt(); // Sample: 3 [cite: 9]


        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + (a * b));
        System.out.println("Division: " + (a / b));
        System.out.println("Modulus: " + (a % b));


        System.out.println("a > b: " + (a > b));
        System.out.println("a < b: " + (a < b));
        System.out.println("a == b: " + (a == b));
        System.out.println("a != b: " + (a != b));


        System.out.println("Logical AND result: " + (a > b && b > 0));
        System.out.println("Logical OR result: " + (a > b || b < 0));
        System.out.println("Logical NOT result: " + !(a < b));


        a += b;
        System.out.println("After a += b a=" + a);
        System.out.println("Incremented value of a: " + (++a));
        System.out.println("Decremented value of a: " + (--a));
    }
}