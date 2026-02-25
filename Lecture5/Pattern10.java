package Lecture5;

import java.util.Scanner;

public class Pattern10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows ");
        int r = sc.nextInt();
        for(int i =0;i++<r;){
            for(int j = r-i;j-->0;) System.out.print(" ");
            for(int k =0;k++<2*i-1;){
                if(k%2==0) System.out.print("!");
                else System.out.print("*");
            }

            System.out.println();
        }
    }
}
