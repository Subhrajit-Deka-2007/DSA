package Lecture9;

import java.util.Scanner;

public class EvenOrOddTwo {
    public static  String odd_even(int num){
        return num%2==0?"Even":"Odd";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(" Enter a number ");
        int n = sc.nextInt();
        System.out.println("The given number "+n+" is "+odd_even(n));
    }
}
