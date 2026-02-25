package Lecutre3;

import java.util.Scanner;

public class Pattern3UsingForLoop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of the rows ");
        int r = sc.nextInt();
        for(int i =0;i++<r;){
            for(int j =0; j++<r-i;) System.out.print(".");
            for(int k =0;k++<i;) System.out.print("*");
            System.out.println();
        }
    }
}
