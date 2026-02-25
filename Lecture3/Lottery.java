package Lecture2;

import java.util.Scanner;

public class Lottery {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your number ");
        int num = sc.nextInt();
        System.out.println(" You won ");
        if(num>=300 && num<=460) System.out.println(" Mac Book ");
        else if(num>=200 && num<=280) System.out.println( " Kurkure ");
        else if(num>=100 && num<=1500) System.out.println(" Cycle ");
        else if(num >50 && num<=80) System.out.println(" Bike ");
        else System.out.println("Better Luck Next Time ");
    }
}
