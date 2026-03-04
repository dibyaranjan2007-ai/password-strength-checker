import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int age = sc.nextInt();
        sc.nextLine(); 

        String desc = sc.nextLine();

        System.out.println("Age: " + age);
        System.out.println("Description: " + desc);
    }
}
