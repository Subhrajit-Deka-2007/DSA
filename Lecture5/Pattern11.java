package Lecture5;

import java.util.Scanner;

public class Pattern11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(" Enter the number of rows ");
        int r = sc.nextInt();
        for(int i =0;i++<r;){
            for(int j =0;j++<i;) System.out.print("*");
            for(int k=0;k++<2*r-1-2*i;) System.out.print(" ");
            for(int l=0;l++<i;){
                if(i==r&&l==i)break;
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
