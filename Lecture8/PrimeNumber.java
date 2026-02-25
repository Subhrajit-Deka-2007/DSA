package Lecture8;

import java.util.Scanner;

public class PrimeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number ");
        int n = sc.nextInt();
        for(int i =2;i<=Math.sqrt(n);i++){
            if(n%i==0){
                System.out.println("Not a prime number ");
                return;
            }
        }
        System.out.println(" Prime ");
    }
}
