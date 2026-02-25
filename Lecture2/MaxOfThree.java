package Lecture2;
import java.util.Scanner;
public class MaxOfThree {
    public static void main(String[] args) {
        System.out.println("Enter the first number ");
        Scanner sc = new Scanner(System.in);
        int num1 = sc.nextInt();
        System.out.println("Enter the second number ");
        int num2 = sc.nextInt();
        System.out.println("Enter the second number ");
        int num3 = sc.nextInt();
        System.out.println("The largest among the three number is ");

        System.out.println(num1>num2?(num1>num3?num1:num3):(num2>num3)?num2:num3);
    }
}
