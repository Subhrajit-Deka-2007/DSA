package Lecture9;

import java.util.Scanner;

public class AddUsingReturnType {
    public static int add(int a , int b){
        return a+b;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first number ");
        int num1 = sc.nextInt();
        System.out.println("Enter the second number");
        int num2 = sc.nextInt();
        System.out.println(add(num1,num2));
    }
}
