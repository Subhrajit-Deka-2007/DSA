package Lecture5;

import java.util.Scanner;

public class Pattern8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(" Enter the number of rows ");
        int r = sc.nextInt();
        int x=r;
        for(int i =0;i++<r;){
            for(int j=0;j++<i-1;) System.out.print("-");
           // for(int k=2*x-1;k-->0;) System.out.print("*");
            for(int k=2*x;k-->1;) System.out.print("*");
            x--;
            System.out.println();
        }
    }
}
