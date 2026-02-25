package Lecture2;

import java.util.Scanner;

public class Result {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of subjects ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        int sum =0;
        for (int i = 0; i < arr.length; i++) {
            System.out.println("Enter the marks for the " + i + " ith subject ");
            arr[i] = sc.nextInt();
            sum+=arr[i];
        }
        sum/=n;

        if(sum>=90&&sum<100) System.out.println("GRADE A ");
        else if(sum<90 && sum>=80) System.out.println("GRADE B");
        else if(sum<80 && sum>=75)System.out.println("GRADE C");
        else if(sum<75 && sum >=60) System.out.println("GRADE D ");
        else if(sum<60 && sum>=33) System.out.println("GRADE E ");
        else System.out.println("FAIL");
    }
}
