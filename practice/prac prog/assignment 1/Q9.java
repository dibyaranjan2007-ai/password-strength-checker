/*
QUESTION 9: Integer and Full Line Input (Buffer Trap)
Problem Statement
Write a Java program that:
1.	Reads an integer ID.
2.	Reads a full line description.
3.	Prints both.
Input
101
Order Processing System
Output
ID: 101
Description: Order Processing System
 */
import java.util.Scanner;

public class Q9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int id = sc.nextInt();
        sc.nextLine(); 
        String description = sc.nextLine();
        System.out.println("ID: " + id);
        System.out.println("Description: " + description);
    }
}
