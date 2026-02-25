package Lecture9;

import java.util.Scanner;

public class SimpleInterestTwo {
    public static int si(int p, int r, int t){
        return(p*r*t)/100;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the amount ");
        int p = sc.nextInt();
        System.out.println("Enter the rate of interest ");
        int r = sc.nextInt();
        System.out.println(" Enter the time ");
        int t = sc.nextInt();
        System.out.println(si(p,r,t));
    }
}
