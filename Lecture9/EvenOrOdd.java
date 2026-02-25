package Lecture9;

import java.util.Scanner;

public class EvenOrOdd {
    public static void odd_even(int num){
        System.out.println(num%2==0?"Even":"Odd");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(" Enter a number ");
        int n = sc.nextInt();
        odd_even(n);
    }
}
