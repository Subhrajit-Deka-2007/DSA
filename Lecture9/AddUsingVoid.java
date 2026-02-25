package Lecture9;

import java.util.Scanner;

public class AddUsingVoid {
    static void add(int a , int b ){
        System.out.println(a+b);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first number ");
        int num1 = sc.nextInt();
        System.out.println("Enter the second Number ");
        int num2 = sc.nextInt();
        add(num1, num2);
    }
}
