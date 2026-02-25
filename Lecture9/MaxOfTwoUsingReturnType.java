package Lecture9;

import java.util.Scanner;

public class MaxOfTwoUsingReturnType {
    public static int maxOfTwo(int num1, int num2){
        return num1>num2?num1:num2;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter  the first number ");
        int num1 = sc.nextInt();
        System.out.println("Enter the second number");
        int num2 = sc.nextInt();
        System.out.println(maxOfTwo(num1,num2));
    }
}
