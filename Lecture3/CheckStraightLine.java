package Lecture2;

import java.util.Scanner;

public class CheckStraightLine {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the x-y coordinates for the first point ");
        int x1 = sc.nextInt();
        int y1 = sc.nextInt();
        System.out.println("Enter the x-y coordinates for the second point ");
        int x2 = sc.nextInt();
        int y2 = sc.nextInt();
        System.out.println("Enter the x-y coordinates for the third point ");
        int x3 = sc.nextInt();
        int y3 = sc.nextInt();
        double m1 =(y2-y1)/(x2-x1);
        double m2 =(y3-y2)/(x3-x1);

        if(m1==m2) System.out.println("It is a straight line ");
        else System.out.println(" Not a straight line ");
    }
}
