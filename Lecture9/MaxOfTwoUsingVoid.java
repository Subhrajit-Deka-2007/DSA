package Lecture9;

import java.util.Scanner;

public class MaxOfTwoUsingVoid {
    public static void maxOfTwo(int num1, int num2){
        int c =num1>num2?num1:num2;
        System.out.println(c);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(" Enter the first number ");
        int num1 = sc.nextInt();
        System.out.println("Enter the second number ");
        int num2 = sc.nextInt();
        maxOfTwo(num1,num2);
    }
}
