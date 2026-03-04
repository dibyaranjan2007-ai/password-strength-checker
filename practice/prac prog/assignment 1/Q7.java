import java.util.Scanner;

/*QUESTION 7: Average and Result using Ternary Operator
Problem Statement
Write a Java program that:
1.	Reads three integer marks.
2.	Calculates the average.
3.	Prints "Pass" if average ≥ 40, otherwise "Fail".
Input
35 45 40
Output
Average: 40
Result: Pass
 */
public class Q7 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int mark1 = scanner.nextInt();
        int mark2 = scanner.nextInt();
        int mark3 = scanner.nextInt();
        double average = (mark1 + mark2 + mark3) / 3.0;
        System.out.println("Average: " + (int)average);
        String result = (average >= 40) ? "Pass" : "Fail";
        System.out.println("Result: " + result);
    }

}
