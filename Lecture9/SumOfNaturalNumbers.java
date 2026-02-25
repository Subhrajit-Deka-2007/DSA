package Lecture9;

import java.util.Scanner;

public class SumOfNaturalNumbers {
    public static void sum(int n){
        System.out.println((n*(n+1))/2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the n ");
        int n = sc.nextInt();
        sum(n);
    }
}
