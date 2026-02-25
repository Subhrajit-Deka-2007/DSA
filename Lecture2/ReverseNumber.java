package Lecture2;

import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number ");
        int x = sc.nextInt();
        int rev =0;
        int y ;
        while(x>0){
            y=x;
            while(y>y%10)y%=10;
            rev = y+rev*10;

            x/=10;

        }
        System.out.println(rev);
    }
}
/**
 * Homework
 * 1)Sum of digits of an integer
 * 2)Calculate the volume of the sphere
 * Cone , Cylinder , Hemisphere, Sphere
 * 3) Calculate the factorial of n
 */