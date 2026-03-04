import java.util.Scanner;

public class invertpattern {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = scanner.nextInt();
        
        for (int i = 1; i <= n; i++) {
            
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            
            for (int j = 1; j <= i; j++) {
                if (i <= 2) {
                    System.out.print("*");
                } else if (i <= 5) {
                    System.out.print("#");
                } else {
                    System.out.print("&");
                }
            }
            System.out.println();
        }
        
        scanner.close();
    }
}
    