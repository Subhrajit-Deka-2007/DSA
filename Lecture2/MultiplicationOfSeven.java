package Lecture2;

import java.util.Scanner;

public class MultiplicationOfSeven {
    public static void main(String[] args) {
        int n =7;
        System.out.println("Enter the terms ");
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int i =0;i<t;i++){
            System.out.println(n);
                 n+=7;

        }
    }
}
