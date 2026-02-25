package Lecture8;

import java.util.Scanner;

public class SumOfDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the digit ");
        int n = sc.nextInt();
        int sum =0;
        while(n>0){
            System.out.println(n%10);
            sum+=n%10;
            n/=10;
        }
        System.out.println(sum);
    }
}
