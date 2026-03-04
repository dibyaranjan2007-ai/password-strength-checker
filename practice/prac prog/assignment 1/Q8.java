/*QUESTION 8: Character Input (char using next)
Problem Statement
Write a Java program that:
1.	Reads a single character.
2.	Prints whether it is uppercase or lowercase.
Input
k
Output
Lowercase Letter
 */

import java.util.Scanner;

public class Q8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char ch = sc.next().charAt(0);
        if (Character.isUpperCase(ch)) {
            System.out.println("Uppercase Letter");
        } else if (Character.isLowerCase(ch)) {
            System.out.println("Lowercase Letter");
        }
    }
}
