package Lecutre3;

import java.util.Scanner;

public class Pattern4UsingForLoop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of the rows ");
        int r = sc.nextInt();
        for(int i =0;i++<r;){
            for(int k =0;k++<i-1;) System.out.print("__");
            for(int j =r-i+1; j-->0;) System.out.print("*");

            System.out.println();
        }
    }
}
