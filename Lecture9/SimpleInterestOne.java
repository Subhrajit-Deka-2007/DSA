package Lecture9;

import java.util.Scanner;

public class SimpleInterestOne {
    public static void si(int p, int r, int t){
        System.out.println((p*r*t)/100);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the amount ");
        int p = sc.nextInt();
        System.out.println("Enter the rate of interest ");
        int r = sc.nextInt();
        System.out.println(" Enter the time ");
        int t= sc.nextInt();
        si(p,r,t);
    }
}
