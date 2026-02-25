package Lecture8;

import java.util.Scanner;

public class HCF {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a : ");
        int a = sc.nextInt();
        System.out.println("Enter b : ");
        int b = sc.nextInt();
        int hcf = 1;
        for(int i =1;i<=a&&i<=b;i++) if(a%i==0&&b%i==0)hcf=i;
        System.out.println(hcf);
        System.out.println();
        // While Loop
        System.out.println(" Using while Loop ");
        while(a%b!=0){
            int rem = a%b;
            a=b;
            b = rem;
        }
        System.out.println(b +" is the hcf ");
    }
}
