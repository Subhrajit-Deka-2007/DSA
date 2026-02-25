package Lecture9;

import java.util.Scanner;

public class SumOfEvenOne {
    public static void add(int n){
        n = (n%2==0)?n:n-1;
        for(int i =n;i>0;i=i-2){
            n+=i-2;
        }
        System.out.println(n);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(" Enter the number ");
        int n = sc.nextInt();
        add(n);
    }
}
