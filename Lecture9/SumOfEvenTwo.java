package Lecture9;

import java.util.Scanner;

public class SumOfEvenTwo {
    public static int add(int n){
        n = (n%2==0)?n:n-1;
        for(int i =n;i>0;i=i-2){
            n+=i-2;
        }
       return n;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number ");
        int n = sc.nextInt();
        System.out.println(add(n));
    }
}
