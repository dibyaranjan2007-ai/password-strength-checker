/*
QUESTION 10: Combined Increment and Assignment
Problem Statement
Write a Java program that:
1.	Reads an integer value.
2.	Executes a += ++a.
3.	Prints the final value.
Input
10
Output
Final Value: 21
 */
import java.util.Scanner;

public class Q10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        a += ++a;
        System.out.println("Final Value: " + a);
    }
}
