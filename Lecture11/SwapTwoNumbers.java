package Lecture11;

import java.util.Scanner;

public class SwapTwoNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(" Enter the first number ");
        int a1 = sc.nextInt();
        System.out.println(" Enter the second number ");
        int b1 = sc.nextInt();
        // first method of swapping
        int temp = a1;
        a1=b1;
        b1= temp;
        // Second method
        a1 = a1+b1;
        b1 = a1-b1;
        a1 = a1-b1;
        // Third Method
        a1 = a1^b1;
        b1 = a1^b1;
        a1 = a1^b1;

    }
}
