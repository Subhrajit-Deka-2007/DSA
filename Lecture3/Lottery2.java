package Lecture2;

import java.util.Scanner;

public class Lottery2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your number ");
        int num = sc.nextInt();
        if(num>=300 && num<=460){
            System.out.println(" You won a MacBook ");
            if(num>=300&&num<=380) System.out.println(" Model : M1 Mac ");
            else System.out.println("Model: M2 Mac");
        }
        else if(num>=200 && num<=280){
            System.out.println( " You won a pack of Kurkure ");
            if(num>=200&&num<=240) System.out.println("Flavor : Chilli Kurkure ");
            else System.out.println(" Flavor : Onion Kurkure ");
        }
        else if(num>=100 && num<=1500) {
            System.out.println(" You won a Cycle ");
            if(num>=100&&num<=1300) System.out.println(" Brand : Avon Cycle ");
            else System.out.println("Brand : Hero Cycle ");
        }
        else if(num >50 && num<=80) {
            System.out.println(" You won a Bike ");
            if(num>50&&num<=65) System.out.println(" Model: Bullet ");
            else System.out.println("Model : Rajdoot ");
        }
        else System.out.println("Better Luck Next Time ");
    }
}
